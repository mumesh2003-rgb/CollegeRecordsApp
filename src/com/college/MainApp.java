package com.college;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {

        TextField nameField = new TextField();
        nameField.setPromptText("Full Name");

        TextField courseField = new TextField();
        courseField.setPromptText("Course");

        TextField emailField = new TextField();
        emailField.setPromptText("Email");

        TableView<Learner> table = new TableView<>();

        TableColumn<Learner, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(d ->
            new javafx.beans.property.SimpleStringProperty(d.getValue().getName()));

        TableColumn<Learner, String> courseCol = new TableColumn<>("Course");
        courseCol.setCellValueFactory(d ->
            new javafx.beans.property.SimpleStringProperty(d.getValue().getCourse()));

        TableColumn<Learner, String> emailCol = new TableColumn<>("Email");
        emailCol.setCellValueFactory(d ->
            new javafx.beans.property.SimpleStringProperty(d.getValue().getEmail()));

        table.getColumns().addAll(nameCol, courseCol, emailCol);

        LearnerController controller = new LearnerController(table);
        controller.loadLearners();

        Button addBtn = new Button("Add Learner");
        addBtn.setOnAction(e ->
            controller.addLearner(
                nameField.getText(),
                courseField.getText(),
                emailField.getText()
            )
        );

        Button deleteBtn = new Button("Delete Selected");
        deleteBtn.setOnAction(e -> {
            Learner selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                controller.deleteLearner(selected.getId());
            }
        });

        VBox root = new VBox(10,
                nameField, courseField, emailField,
                addBtn, deleteBtn, table);

        stage.setScene(new Scene(root, 650, 500));
        stage.setTitle("College Records System");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
