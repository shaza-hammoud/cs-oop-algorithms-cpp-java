#include <algorithm>
#include <cassert>
#include <cctype>
#include <iomanip>
#include <iostream>
#include <optional>
#include <sstream>
#include <stdexcept>
#include <string>
#include <vector>

namespace {

std::string trimWhitespace(const std::string& text) {
    const auto first = std::find_if_not(text.begin(), text.end(), [](unsigned char ch) {
        return std::isspace(ch) != 0;
    });
    if (first == text.end()) {
        return "";
    }
    const auto last = std::find_if_not(text.rbegin(), text.rend(), [](unsigned char ch) {
        return std::isspace(ch) != 0;
    }).base();
    return std::string(first, last);
}

std::string escapeCsvField(const std::string& field) {
    bool needsQuoting = field.find_first_of(",\"\r\n") != std::string::npos;
    if (!needsQuoting) {
        return field;
    }
    std::string escaped = "\"";
    for (char ch : field) {
        if (ch == '"') {
            escaped += "\"\"";
        } else {
            escaped += ch;
        }
    }
    escaped += "\"";
    return escaped;
}

}  // namespace

class Student {
private:
    int id_;
    std::string fullName_;
    std::string major_;
    double gpa_;

public:
    Student(int id, std::string fullName, std::string major, double gpa)
        : id_(id),
          fullName_(trimWhitespace(fullName)),
          major_(trimWhitespace(major)),
          gpa_(gpa) {
        if (id_ <= 0) {
            throw std::invalid_argument("Student ID must be positive.");
        }
        if (fullName_.empty()) {
            throw std::invalid_argument("Student full name cannot be empty.");
        }
        if (major_.empty()) {
            throw std::invalid_argument("Student major cannot be empty.");
        }
        if (!(gpa_ >= 0.0 && gpa_ <= 4.0)) {
            throw std::invalid_argument("GPA must fall between 0.0 and 4.0.");
        }
    }

    int getId() const { return id_; }
    const std::string& getFullName() const { return fullName_; }
    const std::string& getMajor() const { return major_; }
    double getGpa() const { return gpa_; }

    void updateGpa(double newGpa) {
        if (!(newGpa >= 0.0 && newGpa <= 4.0)) {
            throw std::invalid_argument("GPA must fall between 0.0 and 4.0.");
        }
        gpa_ = newGpa;
    }

    std::string toCsvRow() const {
        std::ostringstream oss;
        oss << id_ << ","
            << escapeCsvField(fullName_) << ","
            << escapeCsvField(major_) << ","
            << std::fixed << std::setprecision(2) << gpa_;
        return oss.str();
    }
};

class StudentRegistry {
private:
    std::vector<Student> students_;

public:
    void addStudent(const Student& student) {
        if (findById(student.getId()).has_value()) {
            throw std::runtime_error("Duplicate student ID detected.");
        }
        students_.push_back(student);
    }

    std::optional<Student> findById(int id) const {
        for (const auto& s : students_) {
            if (s.getId() == id) {
                return s;
            }
        }
        return std::nullopt;
    }

    std::vector<Student> sortedByGpaDescending() const {
        std::vector<Student> copy = students_;
        std::sort(copy.begin(), copy.end(), [](const Student& a, const Student& b) {
            if (a.getGpa() == b.getGpa()) {
                return a.getId() < b.getId();
            }
            return a.getGpa() > b.getGpa();
        });
        return copy;
    }

    std::optional<Student> topStudent() const {
        if (students_.empty()) {
            return std::nullopt;
        }
        return sortedByGpaDescending().front();
    }

    double averageGpa() const {
        if (students_.empty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (const auto& s : students_) {
            sum += s.getGpa();
        }
        return sum / static_cast<double>(students_.size());
    }

    std::size_t count() const { return students_.size(); }

    void printHonorTable(std::ostream& os) const {
        os << std::left << std::setw(8) << "ID"
           << std::setw(22) << "Name"
           << std::setw(26) << "Major"
           << "GPA\n";
        os << std::string(62, '-') << "\n";
        for (const auto& s : sortedByGpaDescending()) {
            os << std::left << std::setw(8) << s.getId()
               << std::setw(22) << s.getFullName()
               << std::setw(26) << s.getMajor()
               << std::fixed << std::setprecision(2) << s.getGpa() << "\n";
        }
    }
};

int main() {
    Student lina(101, "Lina Haddad", "Software Engineering", 3.40);
    lina.updateGpa(3.55);
    assert(lina.getGpa() == 3.55);

    Student commaStudent(104, "Rami, Khoury", "Systems \"Core\"", 3.20);
    assert(commaStudent.toCsvRow() == "104,\"Rami, Khoury\",\"Systems \"\"Core\"\"\",3.20");

    StudentRegistry registry;
    registry.addStudent(lina);
    registry.addStudent(Student(102, "Nida Sok", "Information Systems", 3.65));
    registry.addStudent(Student(103, "Kareem Mansour", "Computer Science", 2.95));

    assert(registry.count() == 3);
    auto found = registry.findById(101);
    assert(found.has_value() && found->getFullName() == "Lina Haddad");

    auto top = registry.topStudent();
    assert(top.has_value() && top->getId() == 102);

    registry.printHonorTable(std::cout);
    std::cout << "\nAverage GPA: " << std::fixed << std::setprecision(2) << registry.averageGpa() << "\n";
    return 0;
}
