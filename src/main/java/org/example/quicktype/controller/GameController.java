package org.example.quicktype.controller;

import javafx.fxml.FXML; 
import javafx.event.ActionEvent;
import org.example.quicktype.model.player.Player;
import org.example.quicktype.model.alert.AlertBox; 

/**
 * @author IA Developer
 * @version 1.0
 * Controlador para la lógica del juego.
 */
public class GameController {
    
    private Player player; // Campo privado para guardar el objeto Player

    // Método setter para que WelcomeController inyecte el objeto Player [37, 38]
    public void setPlayer(Player player) { 
        this.player = player;
        // Opcional: Mostrar el nickname en la consola o en un label inicial de la vista del juego.
        System.out.println("Jugador cargado: " + player.getNickname()); 
    }

    @FXML
    // Maneja la acción del botón "Jugar" o "Validar" en la vista del juego.
    public void onHandleButtonPlay(ActionEvent event) {
        if (player != null) {
            String title = "Comienzo del Juego";
            String header = "Nivel 1";
            // Usamos el dato del modelo (Player) para la lógica
            String content = "El jugador " + player.getNickname() + " ha iniciado el nivel."; 
            
            new AlertBox().showAlert(title, header, content); 
        }
    }
    
    // Aquí se agregarían funciones para manejo de teclado KeyEvents [39] y lógica del juego.
}