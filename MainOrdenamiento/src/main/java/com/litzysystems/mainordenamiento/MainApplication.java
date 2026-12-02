
package com.litzysystems.mainordenamiento;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;

public class MainApplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        URL fxmlLocation = MainApplication.class.getResource(
                "/com/litzysystems/mainordenamiento/main-view.fxml"
        );

        if (fxmlLocation == null) {
            throw new IllegalStateException(
                    "No se encontró main-view.fxml. Revisa la ubicación del archivo."
            );
        }

        FXMLLoader loader = new FXMLLoader(fxmlLocation);

        Scene scene = new Scene(loader.load(), 1250, 780);

        stage.setTitle("Métodos de Ordenamiento");
        stage.setMinWidth(1050);
        stage.setMinHeight(700);
        stage.setScene(scene);
        stage.centerOnScreen();
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
