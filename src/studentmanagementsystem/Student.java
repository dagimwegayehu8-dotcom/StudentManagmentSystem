package studentmanagementsystem;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Student {

    private final StringProperty studentId;
    private final StringProperty fullName;
    private final StringProperty department;
    private final StringProperty email;

    public Student(String studentId, String fullName,
                   String department, String email) {
        this.studentId = new SimpleStringProperty(studentId);
        this.fullName = new SimpleStringProperty(fullName);
        this.department = new SimpleStringProperty(department);
        this.email = new SimpleStringProperty(email);
    }

    public StringProperty studentIdProperty() { return studentId; }
    public StringProperty fullNameProperty() { return fullName; }
    public StringProperty departmentProperty() { return department; }
    public StringProperty emailProperty() { return email; }
}
