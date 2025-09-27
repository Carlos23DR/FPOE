package org.example.quicktype.view;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.quicktype.controller.GameController;
import java.io.IOException;

/**
 * @author IA Developer
 * @version 1.0
 * Stage para la vista principal del juego (Game View) [31, 32].
 */
public class GameStage extends Stage {
    
    private GameController gameController;

    public GameStage() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/quicktype/game-view.fxml"));
        Parent root = loader.load(); 
        
        // Obtener el controlador inmediatamente después de la carga
        this.gameController = loader.getController();

        this.setTitle("Escritura Rápida - Game"); 
        Scene scene = new Scene(root); 
        this.setScene(scene);
        this.setResizable(false);
    }
    
    public GameController getGameController() {
        return gameController;
    }
    
    // Implementación Singleton Holder
    private static class GameStageHolder {
        private static GameStage INSTANCE;
        static {
            try {
                INSTANCE = new GameStage();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    
    public static GameStage getInstance() throws IOException {
        // Si no se ha instanciado, se construye, asegurando una única instancia [31, 32]
        return GameStageHolder.INSTANCE;
    }
}