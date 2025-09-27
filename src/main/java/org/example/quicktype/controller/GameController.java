package org.example.quicktype.controller;

import javafx.fxml.FXML; 
import javafx.event.ActionEvent;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.animation.Timeline;
import javafx.animation.KeyFrame;
import javafx.util.Duration;
import org.example.quicktype.model.player.Player;
import org.example.quicktype.model.alert.AlertBox;
import org.example.quicktype.model.game.GameModel;
import java.util.Arrays;
import java.util.List;
import java.util.Random; 

/**
 * @author IA Developer
 * @version 1.0
 * Controlador para la lógica del juego.
 */
public class GameController {
    
    // Campos FXML para conectar con los elementos de la interfaz
    @FXML
    private TextField inputTextField;
    
    @FXML
    private Label wordToTypeLabel;
    
    @FXML
    private Label timerLabel;
    
    @FXML
    private Label levelLabel;
    
    // Campos del modelo y estado del juego
    private Player player; // Campo privado para guardar el objeto Player
    private GameModel gameModel; // Modelo del juego para manejar niveles y tiempo
    private Timeline gameTimer; // Temporizador del juego
    private double remainingTime; // Tiempo restante en segundos
    private String currentWord; // Palabra actual a escribir
    private boolean gameActive; // Estado del juego
    
    // Lista de palabras para el juego
    private final List<String> WORDS_POOL = Arrays.asList(
        "rápido", "escritura", "palabra", "nivel", "juego", "teclado", "velocidad", "tiempo",
        "desafío", "progreso", "habilidad", "práctica", "concentración", "precisión", "typing",
        "challenge", "keyboard", "practice", "skill", "focus", "accuracy", "performance",
        "development", "improvement", "mastery", "technique", "training", "exercise"
    );
    
    private Random random = new Random();

    // Constructor para inicializar el modelo del juego
    public GameController() {
        this.gameModel = new GameModel();
        this.gameActive = false;
    }
    
    // Método setter para que WelcomeController inyecte el objeto Player
    public void setPlayer(Player player) { 
        this.player = player;
        System.out.println("Jugador cargado: " + player.getNickname()); 
        // Inicializar el juego cuando se carga un nuevo jugador
        initializeGame();
    }
    
    /**
     * Inicializa el juego: reinicia el modelo, genera nueva palabra, actualiza UI
     */
    private void initializeGame() {
        this.gameModel.reiniciarJuego();
        this.gameActive = false;
        
        // Generar nueva palabra y actualizar interfaz
        generateNewWord();
        updateUI();
        
        // Limpiar campo de entrada
        if (inputTextField != null) {
            inputTextField.clear();
            inputTextField.requestFocus();
        }
        
        // Iniciar el primer nivel
        startLevel();
    }

    @FXML
    // Maneja la validación de la palabra (Enter o botón Validar)
    public void onHandleButtonPlay(ActionEvent event) {
        if (!gameActive || inputTextField == null) {
            return;
        }
        
        String typedText = inputTextField.getText().trim();
        
        // Validar la palabra
        if (validateWord(typedText)) {
            // Palabra correcta: avanzar nivel
            onWordCorrect();
        } else {
            // Palabra incorrecta: mostrar feedback
            onWordIncorrect();
        }
    }
    
    /**
     * Valida si la palabra escrita coincide con la palabra objetivo
     */
    private boolean validateWord(String typedWord) {
        return currentWord != null && currentWord.equalsIgnoreCase(typedWord);
    }
    
    /**
     * Maneja cuando la palabra es correcta
     */
    private void onWordCorrect() {
        // Detener temporizador
        stopTimer();
        
        // Mostrar feedback positivo
        new AlertBox().showAlert(
            "¡Correcto!", 
            "Palabra correcta", 
            String.format("¡Excelente! Has completado el nivel %d.", gameModel.getNivelActual())
        );
        
        // Avanzar al siguiente nivel
        gameModel.avanzarNivel();
        
        // Generar nueva palabra y reiniciar nivel
        generateNewWord();
        updateUI();
        inputTextField.clear();
        
        // Iniciar el siguiente nivel
        startLevel();
    }
    
    /**
     * Maneja cuando la palabra es incorrecta
     */
    private void onWordIncorrect() {
        // Limpiar campo y dar otra oportunidad (sin penalizar tiempo)
        inputTextField.clear();
        inputTextField.setStyle("-fx-border-color: red; -fx-border-width: 2px;");
        
        // Remover el borde rojo después de un momento
        Timeline highlightTimer = new Timeline(new KeyFrame(
            Duration.millis(500),
            e -> inputTextField.setStyle("")
        ));
        highlightTimer.play();
    }
    
    /**
     * Genera una nueva palabra aleatoria para el nivel actual
     */
    private void generateNewWord() {
        // Seleccionar palabra aleatoria de la lista
        currentWord = WORDS_POOL.get(random.nextInt(WORDS_POOL.size()));
        
        if (wordToTypeLabel != null) {
            wordToTypeLabel.setText(currentWord);
        }
    }
    
    /**
     * Actualiza todos los elementos de la interfaz de usuario
     */
    private void updateUI() {
        if (levelLabel != null) {
            levelLabel.setText(String.valueOf(gameModel.getNivelActual()));
        }
        
        if (timerLabel != null) {
            timerLabel.setText(String.format("%.0f", remainingTime));
        }
    }
    
    /**
     * Inicia un nuevo nivel con su respectivo temporizador
     */
    private void startLevel() {
        // Obtener tiempo para este nivel
        remainingTime = gameModel.getTiempoLimiteActual();
        
        // Activar el juego
        gameActive = true;
        
        // Actualizar interfaz
        updateUI();
        
        // Iniciar temporizador
        startTimer();
    }
    
    /**
     * Inicia el temporizador del nivel
     */
    private void startTimer() {
        // Detener temporizador previo si existe
        stopTimer();
        
        // Crear nuevo temporizador que se actualiza cada 100ms
        gameTimer = new Timeline(new KeyFrame(
            Duration.millis(100),
            e -> updateTimer()
        ));
        gameTimer.setCycleCount(Timeline.INDEFINITE);
        gameTimer.play();
    }
    
    /**
     * Actualiza el temporizador y verifica si se agotó el tiempo
     */
    private void updateTimer() {
        remainingTime -= 0.1; // Reducir tiempo en 0.1 segundos
        
        if (remainingTime <= 0) {
            // Tiempo agotado
            onTimeUp();
        } else {
            // Actualizar interfaz
            updateUI();
        }
    }
    
    /**
     * Maneja cuando se agota el tiempo
     */
    private void onTimeUp() {
        // Detener juego y temporizador
        gameActive = false;
        stopTimer();
        
        remainingTime = 0;
        updateUI();
        
        // Mostrar mensaje de tiempo agotado
        new AlertBox().showAlert(
            "Tiempo Agotado", 
            "¡Se acabó el tiempo!", 
            String.format("No lograste escribir '%s' a tiempo.\n\n¿Quieres reintentar?", currentWord)
        );
        
        // Reiniciar el nivel actual (sin avanzar)
        generateNewWord();
        updateUI();
        inputTextField.clear();
        
        // Reiniciar el mismo nivel
        startLevel();
    }
    
    /**
     * Detiene el temporizador si está activo
     */
    private void stopTimer() {
        if (gameTimer != null) {
            gameTimer.stop();
            gameTimer = null;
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
            stopTimer();
            gameActive = false;
            initializeGame();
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