
package app;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import model.Student;
import service.StudentService;

public class StudentApp extends Application {

    @Override
    public void start(Stage stage) {

        StudentService studentService = new StudentService();

         // Create heading
        Label heading = new Label("Student Management System");
        heading.setStyle(
            "-fx-font-size: 26px;" +
            "-fx-font-weight: bold;"
        );

        Button addButton = new Button("Add Student");

        Label idLabel = new Label("Student ID:");
        TextField idField = new TextField();
        idField.setPromptText("Enter student ID");

        Label nameLabel = new Label("Student Name:");
        TextField nameField = new TextField();
        nameField.setPromptText("Enter student name");

        Label emailLabel = new Label("Student Email");
        TextField emailField = new TextField();
        emailField.setPromptText("Enter student email");

        Label courseLabel = new Label("Student Course");
        TextField courseField = new TextField();
        courseField.setPromptText("Enter student course");

        Label marksLabel = new Label("Student Marks");
        TextField marksField = new TextField();
        marksField.setPromptText("Enter student marks");


        addButton.setOnAction(event -> {

            int id;

            try {
                id = Integer.parseInt(idField.getText());

            } catch (NumberFormatException e) {

                Alert errorAlert = new Alert(Alert.AlertType.ERROR);
                errorAlert.setTitle("Invalid Student ID");
                errorAlert.setHeaderText("Invalid Input");
                errorAlert.setContentText("Please enter a valid numeric Student ID.");

                errorAlert.showAndWait();
                return;
            }

            String name = nameField.getText();
            String email = emailField.getText();
            String course = courseField.getText();
            
            double marks;

            try {
                marks = Double.parseDouble(marksField.getText());

            } catch (NumberFormatException e) {

                Alert errorAlert = new Alert(Alert.AlertType.ERROR);
                errorAlert.setTitle("Invalid Marks");
                errorAlert.setHeaderText("Invalid Input");
                errorAlert.setContentText("Please enter valid numeric marks.");

                errorAlert.showAndWait();
                return;
            }

            Student student = new Student(
                id,
                name,
                email,
                course,
                marks
            );

            boolean added = studentService.addStudent(student);

            if (added) {

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Success");
                alert.setHeaderText("Student Added");
                alert.setContentText("Student saved successfully!");
                alert.showAndWait();

                idField.clear();
                nameField.clear();
                emailField.clear();
                courseField.clear();
                marksField.clear();

            } else {

                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Unable to Add Student");
                alert.setContentText("Student could not be added. Check the details or Student ID.");
                alert.showAndWait();
            }       

            
        });
        

        // Create vertical layout
        VBox root = new VBox();
        root.getChildren().addAll(heading,  idLabel, idField, nameLabel, nameField, emailLabel, emailField, courseLabel, courseField, marksLabel, marksField, addButton);
        
        // Create scene
        Scene scene = new Scene(root, 800, 500);

        stage.setTitle("Student Management System");
        stage.setScene(scene);
        stage.show();

    }

    public static void main(String[] args) {
        launch(args);
    }
}
