module edu.ijse {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;
    requires javafx.graphics;


    opens edu.ijse to javafx.fxml;
    exports edu.ijse;
    exports edu.ijse.controller;

}