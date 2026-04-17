package com.tracker.ui;

import com.tracker.model.Activity;
import com.tracker.util.FileHandler;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.control.cell.PropertyValueFactory;
import java.time.LocalDate;

public class TrackerController extends VBox {
    private TextField nameField = new TextField();
    private TextField durationField = new TextField();
    private DatePicker datePicker = new DatePicker(LocalDate.now());
    private TableView<Activity> table = new TableView<>();
    private ObservableList<Activity> data = FXCollections.observableArrayList();

    public TrackerController() {
        setSpacing(15);
        setStyle("-fx-padding: 20;");

        // Input Fields 
        nameField.setPromptText("Activity Name (e.g. Studying)");
        durationField.setPromptText("Duration (minutes)");
        
        // Table Columns 
        TableColumn<Activity, String> nameCol = new TableColumn<>("Activity");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        
        TableColumn<Activity, Integer> durCol = new TableColumn<>("Duration");
        durCol.setCellValueFactory(new PropertyValueFactory<>("duration"));

        TableColumn<Activity, LocalDate> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));

        table.getColumns().addAll(nameCol, durCol, dateCol);
        table.setItems(data);

        // Buttons 
        Button addButton = new Button("Add Activity");
        addButton.setOnAction(e -> addActivity());

        Button saveButton = new Button("Save to File");
        saveButton.setOnAction(e -> saveToFile());

        Button loadButton = new Button("Load Data");
        loadButton.setOnAction(e -> loadFromFile());

        HBox controls = new HBox(10, nameField, durationField, datePicker, addButton);
        HBox actions = new HBox(10, saveButton, loadButton);
        
        getChildren().addAll(new Label("Personal Activity Tracker"), controls, table, actions);
    }

    private void addActivity() {
        try {
            String name = nameField.getText();
            int duration = Integer.parseInt(durationField.getText());
            LocalDate date = datePicker.getValue();
            data.add(new Activity(name, duration, date));
            nameField.clear();
            durationField.clear();
        } catch (NumberFormatException e) {
            System.out.println("Invalid duration!");
        }
    }

    private void saveToFile() {
        data.forEach(FileHandler::saveActivity); // [cite: 6, 7]
    }

    private void loadFromFile() {
        data.setAll(FileHandler.loadActivities()); // 
    }
}