package com.attendance;

import java.io.IOException;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

// JavaFX screen: the user works with the system through this class.
public class Dashboard extends Application {
    private StudentManager studentManager;
    private AttendanceManager attendanceManager;
    private InputValidator validator = new InputValidator();
    private ReportGenerator reportGenerator =
            new ReportGenerator(new AttendanceCalculator());

    private TableView<Student> studentTable = new TableView<>();
    private TableView<Attendance> attendanceTable = new TableView<>();
    private TextField idField = new TextField();
    private TextField nameField = new TextField();
    private Label message = new Label("Add a student to get started.");

    @Override
    public void start(Stage stage) {
        FileHandler fileHandler = new FileHandler();
        studentManager = new StudentManager(fileHandler);
        attendanceManager = new AttendanceManager(fileHandler);

        TableColumn<Student, String> idColumn = new TableColumn<>("Student ID");
        idColumn.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getId()));
        TableColumn<Student, String> nameColumn = new TableColumn<>("Name");
        nameColumn.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getName()));
        studentTable.getColumns().addAll(idColumn, nameColumn);
        studentTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        TableColumn<Attendance, String> recordId = new TableColumn<>("Student ID");
        recordId.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getStudentId()));
        TableColumn<Attendance, String> dateColumn = new TableColumn<>("Date");
        dateColumn.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getDate()));
        TableColumn<Attendance, String> statusColumn = new TableColumn<>("Status");
        statusColumn.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue().getStatus()));
        attendanceTable.getColumns().addAll(recordId, dateColumn, statusColumn);
        attendanceTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        idField.setPromptText("Student ID");
        nameField.setPromptText("Student name");

        Button addButton = new Button("Add Student");
        addButton.setOnAction(event -> addStudent());

        Button presentButton = new Button("Mark Present");
        presentButton.setOnAction(event -> markAttendance("Present"));

        Button absentButton = new Button("Mark Absent");
        absentButton.setOnAction(event -> markAttendance("Absent"));

        Button reportButton = new Button("View Report");
        reportButton.setOnAction(event -> showReport());

        VBox addArea = new VBox(8, new Label("Add Student"), idField, nameField, addButton);
        VBox studentArea = new VBox(8, new Label("Students"), studentTable,
                new HBox(8, presentButton, absentButton), reportButton);
        VBox attendanceArea = new VBox(8, new Label("Attendance Records"), attendanceTable);
        VBox content = new VBox(14, addArea, studentArea, attendanceArea, message);
        content.setPadding(new Insets(15));

        refreshTables();
        stage.setTitle("Student Attendance Management System");
        stage.setScene(new Scene(new ScrollPane(content), 650, 750));
        stage.show();
    }

    private void addStudent() {
        String id = idField.getText().trim();
        String name = nameField.getText().trim();

        if (!validator.isValidStudent(id, name)) {
            message.setText("Enter a valid ID and name. Commas are not allowed.");
            return;
        }

        try {
            if (studentManager.addStudent(id, name)) {
                message.setText("Student added and saved.");
                idField.clear();
                nameField.clear();
                refreshTables();
            } else {
                message.setText("That student ID already exists.");
            }
        } catch (IOException e) {
            message.setText("Could not save student: " + e.getMessage());
        }
    }

    private void markAttendance(String status) {
        Student selected = studentTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            message.setText("Select a student first.");
            return;
        }

        try {
            attendanceManager.markAttendance(selected.getId(), status);
            message.setText(selected.getName() + " marked " + status + ".");
            refreshTables();
        } catch (IOException e) {
            message.setText("Could not save attendance: " + e.getMessage());
        }
    }

    private void showReport() {
        Student selected = studentTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            message.setText("Select a student first.");
            return;
        }
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Attendance Report");
        alert.setHeaderText("Student Summary");
        alert.setContentText(reportGenerator.createStudentReport(
                selected, attendanceManager.getRecords()));
        alert.showAndWait();
    }

    private void refreshTables() {
        studentTable.setItems(FXCollections.observableArrayList(studentManager.getStudents()));
        attendanceTable.setItems(FXCollections.observableArrayList(attendanceManager.getRecords()));
    }
}
