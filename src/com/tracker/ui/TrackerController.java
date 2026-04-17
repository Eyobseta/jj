package com.tracker.ui;

import com.tracker.model.Activity;
import com.tracker.util.FileHandler;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.time.LocalDate;

public class TrackerController extends VBox {
    private TextField nameField = new TextField();
    private TextField durationField = new TextField();
    private DatePicker datePicker = new DatePicker(LocalDate.now());
    private TableView<Activity> table = new TableView<>();
    private TextArea summaryArea = new TextArea();
    private ObservableList<Activity> data = FXCollections.observableArrayList();

    public TrackerController() {
        setSpacing(20);
        getStyleClass().add("main-container");

        Label title = new Label("PERSONAL ACTIVITY TRACKER");
        title.getStyleClass().add("header-label");

        // Input Layout
        nameField.setPromptText("Activity (e.g., Reading)");
        durationField.setPromptText("Mins");
        durationField.setPrefWidth(80);
        
        Button addButton = new Button("ADD");
        addButton.setOnAction(e -> addActivity());

        HBox inputBar = new HBox(15, nameField, durationField, datePicker, addButton);
        inputBar.setAlignment(Pos.CENTER);

        // Table Configuration 
        TableColumn<Activity, String> nameCol = new TableColumn<>("ACTIVITY");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameCol.setPrefWidth(250);
        
        TableColumn<Activity, Integer> durCol = new TableColumn<>("DURATION (MIN)");
        durCol.setCellValueFactory(new PropertyValueFactory<>("duration"));

        TableColumn<Activity, LocalDate> dateCol = new TableColumn<>("DATE");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));

        table.getColumns().addAll(nameCol, durCol, dateCol);
        table.setItems(data);

        // Action Buttons 
        Button saveButton = new Button("SAVE TO FILE");
        saveButton.setOnAction(e -> {
            data.forEach(FileHandler::saveActivity);
            summaryArea.setText("Data successfully appended to file.");
        });

        Button loadButton = new Button("LOAD ALL");
        loadButton.setOnAction(e -> data.setAll(FileHandler.loadActivities()));

        Button analyzeButton = new Button("ANALYZE");
        analyzeButton.setOnAction(e -> summaryArea.setText(FileHandler.getAnalytics(data)));

        HBox actionBar = new HBox(20, loadButton, saveButton, analyzeButton);
        actionBar.setAlignment(Pos.CENTER);

        // Analytics Display
        summaryArea.setPromptText("Analytics will appear here...");
        summaryArea.setEditable(false);
        summaryArea.setPrefHeight(150);

        getChildren().addAll(title, inputBar, table, actionBar, summaryArea);
    }

    private void addActivity() {
        try {
            if (!nameField.getText().isEmpty()) {
                data.add(new Activity(nameField.getText(), 
                         Integer.parseInt(durationField.getText()), 
                         datePicker.getValue()));
                nameField.clear();
                durationField.clear();
            }
        } catch (Exception e) {
            summaryArea.setText("Error: Please enter a valid duration.");
        }
    }
}