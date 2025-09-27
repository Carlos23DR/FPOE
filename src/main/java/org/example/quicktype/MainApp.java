package org.example.quicktype;

import javafx.application.Application;
import javafx.stage.Stage;
import org.example.quicktype.view.WelcomeStage;
import java.io.IOException;

/**
 * @author IA Developer
 * @version 1.0
 * Clase principal que inicializa la aplicación JavaFX y carga el Stage de bienvenida.
 */
public class MainApp extends Application {

    @Override
    public void start(Stage primaryStage) throws IOException {
        // Ignoramos el primaryStage y usamos nuestra clase WelcomeStage que ya contiene la lógica de carga.
        WelcomeStage.getInstance(); // Llamada al Singleton para mostrar la ventana de bienvenida [13, 14].
    }

    public static void main(String[] args) {
        launch(args);
    }
}