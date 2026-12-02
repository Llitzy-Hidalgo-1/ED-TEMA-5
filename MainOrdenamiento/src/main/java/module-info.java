
module com.litzysystems.mainordenamiento {

    requires javafx.controls;
    requires javafx.fxml;

    opens com.litzysystems.mainordenamiento to javafx.fxml;
    opens com.litzysystems.mainordenamiento.controller to javafx.fxml;

    exports com.litzysystems.mainordenamiento;
    exports com.litzysystems.mainordenamiento.controller;
    exports com.litzysystems.mainordenamiento.clase;
}
