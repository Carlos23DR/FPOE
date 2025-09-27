package org.example.quicktype.controller;

import javafx.fxml.FXML; 
import javafx.event.ActionEvent;
import org.example.quicktype.model.player.Player;
import org.example.quicktype.model.alert.AlertBox;
import org.example.quicktype.model.game.GameModel; 

/**
 * @author IA Developer
 * @version 1.0
 * Controlador para la lógica del juego.
 */
public class GameController {
    
    private Player player; // Campo privado para guardar el objeto Player
    private GameModel gameModel; // Modelo del juego para manejar niveles y tiempo

    // Constructor para inicializar el modelo del juego
    public GameController() {
        this.gameModel = new GameModel();
    }
    
    // Método setter para que WelcomeController inyecte el objeto Player [37, 38]
    public void setPlayer(Player player) { 
        this.player = player;
        // Opcional: Mostrar el nickname en la consola o en un label inicial de la vista del juego.
        System.out.println("Jugador cargado: " + player.getNickname()); 
        // Reiniciar el juego cuando se carga un nuevo jugador
        this.gameModel.reiniciarJuego();
    }

    @FXML
    // Maneja la acción del botón "Jugar" o "Validar" en la vista del juego.
    public void onHandleButtonPlay(ActionEvent event) {
        if (player != null && gameModel != null) {
            String title = "Información del Juego";
            String header = "Nivel " + gameModel.getNivelActual();
            // Usamos el dato del modelo (Player) y el GameModel para la lógica
            String content = String.format(
                "Jugador: %s%n%s%nPresiona OK para comenzar el nivel.", 
                player.getNickname(), 
                gameModel.getInfoNivel()
            ); 
            
            new AlertBox().showAlert(title, header, content); 
        }
    }
    
    // Métodos adicionales para manejar la progresión del juego
    
    /**
     * Avanza al siguiente nivel del juego
     */
    public void avanzarAlSiguienteNivel() {
        if (gameModel != null) {
            gameModel.avanzarNivel();
            System.out.println("Avanzado a: " + gameModel.getInfoNivel());
        }
    }
    
    /**
     * Reinicia el juego al nivel 1
     */
    public void reiniciarJuego() {
        if (gameModel != null) {
            gameModel.reiniciarJuego();
            System.out.println("Juego reiniciado: " + gameModel.getInfoNivel());
        }
    }
    
    /**
     * Obtiene el modelo del juego (para testing o acceso desde otras clases)
     */
    public GameModel getGameModel() {
        return gameModel;
    }
    
    /**
     * Obtiene información del nivel actual formateada
     */
    public String getInfoNivelActual() {
        if (gameModel != null) {
            return gameModel.getInfoNivel();
        }
        return "Información no disponible";
    }
    
    // Aquí se agregarían funciones para manejo de teclado KeyEvents [39] y lógica del juego.
}