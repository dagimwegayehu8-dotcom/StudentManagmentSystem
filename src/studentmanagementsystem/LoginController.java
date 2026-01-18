package studentmanagementsystem;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import studentmanagementsystem.database.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginController {

    @FXML
    private TextField txtUsername;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private Label lblMessage;

    @FXML
    private void loginUser(ActionEvent event) {

        String username = txtUsername.getText().trim();
        String password = txtPassword.getText().trim();

        if (username.isEmpty() || password.isEmpty()) {
            lblMessage.setText("Please enter username and password");
            return;
        }

        String sql = "SELECT role FROM users WHERE username=? AND password=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, username);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                FXMLLoader loader = new FXMLLoader(
                        getClass().getResource("/studentmanagementsystem/MainView.fxml")
                );
                Parent root = loader.load();

                MainViewController controller = loader.getController();

                if ("teacher".equalsIgnoreCase(rs.getString("role"))) {
                    controller.btnDelete.setDisable(true);
                }

                Stage stage = (Stage) txtUsername.getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.setTitle("Student Management System");
                stage.show();

            } else {
                lblMessage.setText("Invalid username or password");
            }

        } catch (Exception e) {
            lblMessage.setText("Login error");
            e.printStackTrace();
        }
    }
}
