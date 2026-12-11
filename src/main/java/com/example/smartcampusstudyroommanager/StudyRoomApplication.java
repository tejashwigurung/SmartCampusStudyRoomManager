package com.example.smartcampusstudyroommanager;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.layout.GridPane;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.animation.Timeline;
import javafx.animation.KeyFrame;
import javafx.util.Duration;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import java.util.ArrayList;

public class StudyRoomApplication extends Application {

    @Override
    public void start(Stage stage) {

        // Creating the study room manager
        StudyRoomManager manager = new StudyRoomManager();

        ArrayList<Label> statusLabels = new ArrayList<>();
        ArrayList<Label> timerLabels = new ArrayList<>();
        ArrayList<Label> nameLabels = new ArrayList<>();

        Label title = new Label("Smart Campus Study Room Manager");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #203650;");

        Label welcome = new Label("Find and reserve your study space");
        welcome.setStyle("-fx-font-size: 14px;");

        VBox root = new VBox(10);
        root.setStyle("-fx-background-color: #f2f4f6;");
        root.setPadding(new Insets(20));

        // Creating the grid layout
        GridPane grid = new GridPane();
        grid.setHgap(20);
        grid.setVgap(20);

        // Displaying all four study rooms
        for (int i = 0; i < manager.getRooms().size(); i++) {

            StudyRoom room = manager.getRooms().get(i);

            Label roomName = new Label(room.getRoomName());
            roomName.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

            Label capacity = new Label("Capacity: " + room.getCapacity());

            Label status = new Label("Available");
            status.setStyle("-fx-text-fill: green;");

            Label timer = new Label("Remaining time: 00:00");

            // Student name input
            Label reservedBy = new Label("Reserved by: None");

            Label nameLabel = new Label("Student name:");
            TextField nameField = new TextField();
            nameField.setPromptText("Enter your name");

            statusLabels.add(status);
            timerLabels.add(timer);
            nameLabels.add(reservedBy);

            // Selecting reservation duration
            Label durationLabel = new Label("Duration (minutes):");

            ComboBox<Integer> durationBox = new ComboBox<>();
            durationBox.getItems().addAll(15, 30, 45, 60);
            durationBox.setValue(30);

            Button reserveButton = new Button("Reserve Room");
            Button releaseButton = new Button("Release Room");

            // Reserving the room
            reserveButton.setOnAction(e -> {
                if (!room.isReserved()) {

                    String studentName = nameField.getText().trim();

                    // Checking if a name was entered
                    if (studentName.isEmpty()) {
                        showMessage("Please enter your name.");
                    } else {
                        room.reserveRoom(durationBox.getValue(), studentName);

                        status.setText("Reserved");
                        status.setStyle("-fx-text-fill: red;");

                        reservedBy.setText("Reserved by: " + room.getStudentName());

                        timer.setText("Remaining time: "
                                + formatTime(room.getRemainingTime()));

                        nameField.clear();
                    }
                }
            });

            // Releasing the room
            releaseButton.setOnAction(e -> {
                if (room.isReserved()) {
                    room.releaseRoom();

                    status.setText("Available");
                    status.setStyle("-fx-text-fill: green;");

                    reservedBy.setText("Reserved by: None");

                    timer.setText("Remaining time: 00:00");

                    showMessage(room.getRoomName()
                            + " is now available!");
                }
            });

            // Creating a box for each room
            VBox roomBox = new VBox(10);

            roomBox.getChildren().addAll(roomName, capacity, status,
                    reservedBy, timer, nameLabel, nameField,
                    durationLabel, durationBox,
                    reserveButton, releaseButton);

            roomBox.setPadding(new Insets(20));

            roomBox.prefWidthProperty().bind(
                    root.widthProperty().multiply(0.35));

            roomBox.setStyle("-fx-background-color: white;"
                    + "-fx-border-color: lightgray;"
                    + "-fx-border-radius: 8;"
                    + "-fx-background-radius: 8;");

            grid.add(roomBox, i % 2, i / 2);
        }

        // Countdown timer for all rooms
        Timeline timeline = new Timeline(
                new KeyFrame(Duration.seconds(1), e -> {

                    // Updating room timers using recursion
                    manager.updateAllRooms(0);

                    // Updating room status and timer labels
                    for (int i = 0; i < manager.getRooms().size(); i++) {

                        StudyRoom room = manager.getRooms().get(i);
                        Label status = statusLabels.get(i);
                        Label timer = timerLabels.get(i);
                        Label reservedBy = nameLabels.get(i);

                        timer.setText("Remaining time: "
                                + formatTime(room.getRemainingTime()));

                        if (!room.isReserved()) {

                            boolean wasReserved =
                                    status.getText().equals("Reserved");

                            status.setText("Available");
                            status.setStyle("-fx-text-fill: green;");

                            reservedBy.setText("Reserved by: None");

                            if (wasReserved) {
                                showMessage(room.getRoomName()
                                        + " is now available!");
                            }
                        }
                    }
                })
        );

        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        grid.setAlignment(Pos.CENTER);
        root.setAlignment(Pos.CENTER);

        root.getChildren().addAll(title, welcome, grid);

        Scene scene = new Scene(root, 800, 900);

        stage.setTitle("Campus Study Room Manager");
        stage.setScene(scene);
        stage.show();

        root.requestFocus();
    }

    // Formatting the remaining time
    private String formatTime(int totalSeconds) {
        int minutes = totalSeconds / 60;
        int seconds = totalSeconds % 60;

        return String.format("%02d:%02d", minutes, seconds);
    }

    // Displaying pop-up messages
    private void showMessage(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Study Room Manager");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}