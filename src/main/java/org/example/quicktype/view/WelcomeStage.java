package org.example.quicktype.view;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import java.io.IOException;

/**
 * @author IA Developer
 * @version 1.0
 * Stage para la ventana de bienvenida (pantalla de ingreso de nickname).
 */
public class WelcomeStage extends Stage {

    public WelcomeStage() throws IOException {
        // Cargar el FXML [25, 26]
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/org/example/quicktype/welcome-view.fxml"));
        Parent root = fxmlLoader.load();
        
        this.setTitle("Juego de Escritura Rápida"); // Título del Stage [26]
        Scene scene = new Scene(root);
        this.setScene(scene);
        
        // Configuración de la ventana [27, 28]
        this.setResizable(false); 
        
        // Si hay un ícono disponible (favicon.png en la ruta resources/images/) se carga [29, 30]
        // try {
        //    Image icon = new Image(getClass().getResourceAsStream("/org/example/quicktype/images/favicon.png"));
        //    this.getIcons().add(icon);
        // } catch (Exception e) {
        //     System.out.println("No se encontró el ícono.");
        // }
        
        this.show();
    }

    // Implementación del patrón Singleton Holder [9-12]
    private static class WelcomeStageHolder {
        private static WelcomeStage INSTANCE;
        static {
            try {
                INSTANCE = new WelcomeStage();
            } catch (IOException e) {
                // Manejar error de carga de FXML
                e.printStackTrace();
            }
        }
    }
    
    public static WelcomeStage getInstance() throws IOException {
        return WelcomeStageHolder.INSTANCE;
    }
}