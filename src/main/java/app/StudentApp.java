package app;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.stage.Stage;

import model.Student;
import service.StudentService;

import java.sql.SQLException;
import java.util.List;

public class StudentApp extends Application {

    private StudentService studentService = new StudentService();

    private TableView<Student> studentTable = new TableView<>();

    @Override
    public void start(Stage stage) {

        // ==============================
        // HEADER
        // ==============================

        Label heading = new Label("EduManage");
        heading.getStyleClass().add("heading");

        Label subtitle = new Label("STUDENT MANAGEMENT SYSTEM");
        subtitle.getStyleClass().add("subtitle");

        VBox header = new VBox(5);
        header.getStyleClass().add("header");
        header.getChildren().addAll(heading, subtitle);


        // ==============================
        // FORM FIELDS
        // ==============================

        Label idLabel = new Label("Student ID:");
        TextField idField = new TextField();
        idField.setPromptText("Enter student ID");

        Label nameLabel = new Label("Student Name:");
        TextField nameField = new TextField();
        nameField.setPromptText("Enter student name");

        Label emailLabel = new Label("Student Email:");
        TextField emailField = new TextField();
        emailField.setPromptText("Enter student email");

        Label courseLabel = new Label("Student Course:");
        TextField courseField = new TextField();
        courseField.setPromptText("Enter student course");

        Label marksLabel = new Label("Student Marks:");
        TextField marksField = new TextField();
        marksField.setPromptText("Enter student marks");


        // Apply CSS classes to fields

        idLabel.getStyleClass().add("field-label");
        nameLabel.getStyleClass().add("field-label");
        emailLabel.getStyleClass().add("field-label");
        courseLabel.getStyleClass().add("field-label");
        marksLabel.getStyleClass().add("field-label");

        idField.getStyleClass().add("text-field");
        nameField.getStyleClass().add("text-field");
        emailField.getStyleClass().add("text-field");
        courseField.getStyleClass().add("text-field");
        marksField.getStyleClass().add("text-field");


        // ==============================
        // ADD BUTTON
        // ==============================

        Button addButton = new Button("Add Student");
        addButton.getStyleClass().add("primary-button");
        addButton.setMaxWidth(Double.MAX_VALUE);

        Button updateButton = new Button("Update Student");
        updateButton.getStyleClass().add("primary-button");
        updateButton.setMaxWidth(Double.MAX_VALUE);

        Button deleteButton = new Button("Delete Student");
        deleteButton.getStyleClass().add("delete-button");
        deleteButton.setMaxWidth(Double.MAX_VALUE);

        Button clearButton = new Button("Clear Form");
        clearButton.getStyleClass().add("clear-button");
        clearButton.setMaxWidth(Double.MAX_VALUE);

        addButton.setOnAction(event -> {

            int id;

            try {
                id = Integer.parseInt(idField.getText());

            } catch (NumberFormatException e) {

                showAlert(
                    Alert.AlertType.ERROR,
                    "Invalid Student ID",
                    "Please enter a valid numeric Student ID."
                );

                return;
            }

            double marks;

            try {
                marks = Double.parseDouble(marksField.getText());

            } catch (NumberFormatException e) {

                showAlert(
                    Alert.AlertType.ERROR,
                    "Invalid Marks",
                    "Please enter valid numeric marks."
                );

                return;
            }

            String name = nameField.getText();
            String email = emailField.getText();
            String course = courseField.getText();

            Student student = new Student(
                id,
                name,
                email,
                course,
                marks
            );

            try {

                boolean added = studentService.addStudent(student);

                if (added) {

                    showAlert(
                        Alert.AlertType.INFORMATION,
                        "Success",
                        "Student saved successfully!"
                    );

                    // Clear form fields
                    idField.clear();
                    nameField.clear();
                    emailField.clear();
                    courseField.clear();
                    marksField.clear();

                    // Refresh table
                    loadStudents();

                } else {

                    showAlert(
                        Alert.AlertType.ERROR,
                        "Unable to Add Student",
                        "Check the details or Student ID."
                    );
                }

            } catch (IllegalArgumentException e) {

                showAlert(
                    Alert.AlertType.ERROR,
                    "Invalid Student Details",
                    e.getMessage()
                );
            }

        });

        // SEARCH STUDENT
        TextField searchField = new TextField();
        searchField.setPromptText("Enter Student ID to search");
        searchField.getStyleClass().add("text-field");

        Button searchButton = new Button("Search");
        searchButton.getStyleClass().add("primary-button");

        Button showAllButton = new Button("Show All");
        showAllButton.getStyleClass().add("primary-button");

        HBox searchBox = new HBox(10);
        searchBox.getChildren().addAll(
            searchField,
            searchButton,
            showAllButton
        );

        searchButton.setOnAction(event -> {

            try {
                int id = Integer.parseInt(searchField.getText().trim());

                Student student = studentService.searchStudent(id);

                if (student != null) {

                    idField.setText(String.valueOf(student.getId()));
                    nameField.setText(student.getName());
                    emailField.setText(student.getEmail());
                    courseField.setText(student.getCourse());
                    marksField.setText(String.valueOf(student.getMarks()));

                    ObservableList<Student> result =
                        FXCollections.observableArrayList(student);

                    studentTable.setItems(result);

                } else {

                    showAlert(
                        Alert.AlertType.INFORMATION,
                        "Student Not Found",
                        "No student found with ID: " + id
                    );
                }

            } catch (NumberFormatException e) {

                showAlert(
                    Alert.AlertType.ERROR,
                    "Invalid ID",
                    "Please enter a valid numeric Student ID."
                );
            }
        });

        showAllButton.setOnAction(event -> {
            searchField.clear();
            loadStudents();
        });

        updateButton.setOnAction(event -> {

            try {
                int id = Integer.parseInt(idField.getText().trim());

                double marks = Double.parseDouble(marksField.getText().trim());

                boolean updated = studentService.updateStudent(
                    id,
                    nameField.getText(),
                    emailField.getText(),
                    courseField.getText(),
                    marks
                );

                if (updated) {

                    showAlert(
                        Alert.AlertType.INFORMATION,
                        "Success",
                        "Student updated successfully!"
                    );

                    loadStudents();

                } else {

                    showAlert(
                        Alert.AlertType.ERROR,
                        "Update Failed",
                        "Unable to update student. Please check the details."
                    );
                }

            } catch (NumberFormatException e) {

                showAlert(
                    Alert.AlertType.ERROR,
                    "Invalid Input",
                    "Please enter valid Student ID and Marks."
                );
            }
        });

        deleteButton.setOnAction(event -> {

            Student selectedStudent = studentTable.getSelectionModel().getSelectedItem();

            if (selectedStudent == null) {

                showAlert(
                    Alert.AlertType.WARNING,
                    "No Student Selected",
                    "Please select a student from the table first."
                );

                return;
            }

            Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);

            confirmation.setTitle("Confirm Delete");
            confirmation.setHeaderText("Delete Student");
            confirmation.setContentText(
                "Are you sure you want to delete "
                + selectedStudent.getName() + "?"
            );

            confirmation.showAndWait().ifPresent(response -> {

                if (response == javafx.scene.control.ButtonType.OK) {

                    try {

                        boolean deleted = studentService.deleteStudent(
                            selectedStudent.getId()
                        );

                        if (deleted) {

                            showAlert(
                                Alert.AlertType.INFORMATION,
                                "Success",
                                "Student deleted successfully!"
                            );

                            loadStudents();

                        } else {

                            showAlert(
                                Alert.AlertType.ERROR,
                                "Delete Failed",
                                "Unable to delete student."
                            );
                        }

                    } catch (Exception e) {

                        showAlert(
                            Alert.AlertType.ERROR,
                            "Database Error",
                            e.getMessage()
                        );
                    }
                }
            });
        });

        clearButton.setOnAction(event -> {

            idField.clear();
            nameField.clear();
            emailField.clear();
            courseField.clear();
            marksField.clear();

            studentTable.getSelectionModel().clearSelection();

        });

        // ==============================
        // STUDENT TABLE
        // ==============================

        TableColumn<Student, Integer> idColumn =
            new TableColumn<>("ID");

        idColumn.setCellValueFactory(
            new PropertyValueFactory<>("id")
        );

        TableColumn<Student, String> nameColumn =
            new TableColumn<>("Name");

        nameColumn.setCellValueFactory(
            new PropertyValueFactory<>("name")
        );

        TableColumn<Student, String> emailColumn =
            new TableColumn<>("Email");

        emailColumn.setCellValueFactory(
            new PropertyValueFactory<>("email")
        );

        TableColumn<Student, String> courseColumn =
            new TableColumn<>("Course");

        courseColumn.setCellValueFactory(
            new PropertyValueFactory<>("course")
        );

        TableColumn<Student, Double> marksColumn =
            new TableColumn<>("Marks");

        marksColumn.setCellValueFactory(
            new PropertyValueFactory<>("marks")
        );

        studentTable.getColumns().addAll(
            idColumn,
            nameColumn,
            emailColumn,
            courseColumn,
            marksColumn
        );

        studentTable.getSelectionModel()
        .selectedItemProperty()
        .addListener((observable, oldValue, newValue) -> {

            if (newValue != null) {

                idField.setText(String.valueOf(newValue.getId()));
                nameField.setText(newValue.getName());
                emailField.setText(newValue.getEmail());
                courseField.setText(newValue.getCourse());
                marksField.setText(String.valueOf(newValue.getMarks()));
            }
        });

        studentTable.setPrefHeight(450);
        studentTable.setColumnResizePolicy(
            TableView.CONSTRAINED_RESIZE_POLICY
        );


        // ==============================
        // LOAD DATABASE RECORDS
        // ==============================

        loadStudents();


        // ==============================
        // FORM CARD
        // ==============================

        VBox formCard = new VBox(10);
        formCard.getStyleClass().add("form-card");

        Label formTitle = new Label("Add New Student");
        formTitle.getStyleClass().add("section-title");

        formCard.getChildren().addAll(
            formTitle,
            idLabel, idField,
            nameLabel, nameField,
            emailLabel, emailField,
            courseLabel, courseField,
            marksLabel, marksField,
            addButton,  updateButton, deleteButton, clearButton
        );


        // ==============================
        // RECORDS CARD
        // ==============================

        VBox recordsCard = new VBox(15);
        recordsCard.getStyleClass().add("form-card");

        Label recordsTitle = new Label("Student Records");
        recordsTitle.getStyleClass().add("section-title");

        recordsCard.getChildren().addAll(
            recordsTitle,
            searchBox,
            studentTable
        );

        

        // ==============================
        // MAIN CONTENT
        // ==============================

        HBox mainContent = new HBox(20);

        mainContent.getChildren().addAll(
            formCard,
            recordsCard
        );

        formCard.setPrefWidth(350);
        recordsCard.setPrefWidth(650);

        HBox.setHgrow(recordsCard, Priority.ALWAYS);


        // ==============================
        // ROOT LAYOUT
        // ==============================

        VBox root = new VBox(20);

        root.setPadding(new javafx.geometry.Insets(25));
        root.setFillWidth(true);

        root.getChildren().addAll(
            header,
            mainContent
        );


        // ==============================
        // SCENE
        // ==============================

        Scene scene = new Scene(root, 1100, 750);

        scene.getStylesheets().add(
            getClass().getResource("/styles.css").toExternalForm()
        );

        stage.setTitle("EduManage - Student Management System");
        stage.setScene(scene);
        stage.show();

    }


    // ==============================
    // LOAD STUDENTS METHOD
    // ==============================

    private void loadStudents() {

        try {

            List<Student> students = studentService.getAllStudents();

            ObservableList<Student> studentList =
                FXCollections.observableArrayList(students);

            studentTable.setItems(studentList);

        } catch (SQLException e) {

            showAlert(
                Alert.AlertType.ERROR,
                "Database Error",
                "Unable to load students: " + e.getMessage()
            );
        }
    }


    // ==============================
    // ALERT METHOD
    // ==============================

    private void showAlert(
        Alert.AlertType type,
        String title,
        String message
    ) {

        Alert alert = new Alert(type);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }


    public static void main(String[] args) {
        launch(args);
    }
}
