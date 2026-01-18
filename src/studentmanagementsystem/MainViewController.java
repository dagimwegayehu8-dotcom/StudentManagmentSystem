package studentmanagementsystem;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

import studentmanagementsystem.database.DBConnection;

public class MainViewController implements Initializable {

    // ===== TEXT FIELDS =====
    @FXML
    private TextField txtStudentId, txtFullName, txtDepartment, txtEmail, txtSearch;

    @FXML
    private Label lblMessage;

    // ===== BUTTON =====
    @FXML
    public Button btnDelete;

    // ===== TABLE =====
    @FXML
    private TableView<Student> tableStudents;

    @FXML
    private TableColumn<Student, String> colId;

    @FXML
    private TableColumn<Student, String> colName;

    @FXML
    private TableColumn<Student, String> colDept;

    @FXML
    private TableColumn<Student, String> colEmail;

    private ObservableList<Student> studentList = FXCollections.observableArrayList();

    // ================= INITIALIZE =================
    @Override
    public void initialize(URL url, ResourceBundle rb) {

        // Bind table columns
        colId.setCellValueFactory(data -> data.getValue().studentIdProperty());
        colName.setCellValueFactory(data -> data.getValue().fullNameProperty());
        colDept.setCellValueFactory(data -> data.getValue().departmentProperty());
        colEmail.setCellValueFactory(data -> data.getValue().emailProperty());

        // Load all students at start
        loadAllStudents();
    }

    // ================= LOAD ALL =================
    private void loadAllStudents() {
        studentList.clear();

        String sql = "SELECT * FROM students";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                studentList.add(new Student(
                        rs.getString("student_id"),
                        rs.getString("full_name"),
                        rs.getString("department"),
                        rs.getString("email")
                ));
            }

            tableStudents.setItems(studentList);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= SAVE =================
    @FXML
    private void saveStudent(ActionEvent event) {

        String sql = "INSERT INTO students(student_id, full_name, department, email) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, txtStudentId.getText());
            pst.setString(2, txtFullName.getText());
            pst.setString(3, txtDepartment.getText());
            pst.setString(4, txtEmail.getText());

            pst.executeUpdate();
            lblMessage.setText("Student saved successfully");

            clearFields();
            loadAllStudents();

        } catch (Exception e) {
            lblMessage.setText("Error saving student");
            e.printStackTrace();
        }
    }

    // ================= LOAD BY ID =================
    @FXML
    private void loadStudent(ActionEvent event) {

        String sql = "SELECT * FROM students WHERE student_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, txtStudentId.getText());
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                txtFullName.setText(rs.getString("full_name"));
                txtDepartment.setText(rs.getString("department"));
                txtEmail.setText(rs.getString("email"));
                lblMessage.setText("Student loaded");
            } else {
                lblMessage.setText("Student not found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= UPDATE =================
    @FXML
    private void updateStudent(ActionEvent event) {

        String sql = "UPDATE students SET full_name=?, department=?, email=? WHERE student_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, txtFullName.getText());
            pst.setString(2, txtDepartment.getText());
            pst.setString(3, txtEmail.getText());
            pst.setString(4, txtStudentId.getText());

            int rows = pst.executeUpdate();
            lblMessage.setText(rows > 0 ? "Student updated" : "Student not found");

            clearFields();
            loadAllStudents();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= DELETE =================
    @FXML
    private void deleteStudent(ActionEvent event) {

        String sql = "DELETE FROM students WHERE student_id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, txtStudentId.getText());

            int rows = pst.executeUpdate();
            lblMessage.setText(rows > 0 ? "Student deleted" : "Student not found");

            clearFields();
            loadAllStudents();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= SEARCH =================
    @FXML
    private void searchStudent(ActionEvent event) {

        studentList.clear();
        String key = txtSearch.getText().trim();

        String sql = "SELECT * FROM students WHERE student_id ILIKE ? OR full_name ILIKE ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, "%" + key + "%");
            pst.setString(2, "%" + key + "%");

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                studentList.add(new Student(
                        rs.getString("student_id"),
                        rs.getString("full_name"),
                        rs.getString("department"),
                        rs.getString("email")
                ));
            }

            tableStudents.setItems(studentList);
            lblMessage.setText("Search completed");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= CLEAR =================
    private void clearFields() {
        txtStudentId.clear();
        txtFullName.clear();
        txtDepartment.clear();
        txtEmail.clear();
        txtSearch.clear();
    }
}
