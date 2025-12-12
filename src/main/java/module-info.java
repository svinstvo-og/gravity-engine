module svinstvo.gravity {
    requires javafx.controls;
    requires javafx.fxml;


    opens svinstvo.gravity to javafx.fxml;
    exports svinstvo.gravity;
}