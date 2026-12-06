module com.example.smartcampusstudyroommanager {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.smartcampusstudyroommanager to javafx.fxml;
    exports com.example.smartcampusstudyroommanager;
}