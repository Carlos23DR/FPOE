package org.example.quicktype.controller;

import javafx.fxml.FXML; 
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import javafx.stage.Stage;
import org.example.quicktype.model.player.Player;
import org.example.quicktype.model.alert.AlertBox; 
import org.example.quicktype.view.GameStage;

import java.io.IOException;

/**
 * @author IA Developer
 * @version 1.0
 * Controlador para la pantalla de bienvenida.
 */
public class WelcomeController {

    @FXML // Conexión con el elemento fx:id="nicknameTextField"
    private TextField nicknameTextField; 
    
    @FXML
    // Función que se llama al presionar el botón "Jugar" [33, 34]
    public void onHandleButtonPlay(ActionEvent event) throws IOException { 
        String nickname = nicknameTextField.getText();

        if (nickname == null || nickname.trim().isEmpty()) {
            // Mostrar alerta si el campo está vacío
            new AlertBox().showAlert("Error", "Falta Nickname", "Por favor, ingresa tu nickname para empezar.");
            return;
        }

        // 1. Crear el objeto Player (Modelo)
        Player player = new Player(1, nickname); 

        // 2. Mostrar Alerta usando el Modelo de Alerta [35, 36]
        new AlertBox().showAlert(
            "Juego de Escritura Rápida", 
            "Bienvenido(a)", 
            "Hola " + player.getNickname() + ", el juego de Escritura Rápida está listo para empezar."
        );
        
        // 3. Obtener el Stage del Juego (GameStage)
        GameStage gameStage = GameStage.getInstance();
        
        // 4. Pasar los datos del jugador al controlador del GameStage
        GameController gameController = gameStage.getGameController();
        gameController.setPlayer(player);
        
        // 5. Mostrar la ventana del juego
        gameStage.show();

        // 6. Cerrar la ventana actual
        ((Stage) nicknameTextField.getScene().getWindow()).close(); 
    }
}