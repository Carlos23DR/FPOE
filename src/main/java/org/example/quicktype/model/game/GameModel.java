package org.example.quicktype.model.game;

/**
 * @author IA Developer
 * @version 1.0
 * Modelo que maneja la lógica del juego, incluyendo niveles y tiempo límite.
 */
public class GameModel {
    
    // Variables de estado del juego
    private int nivelActual;
    private double tiempoLimiteActual;
    
    // Constantes para el cálculo de tiempo
    private static final int TIEMPO_INICIAL = 20;
    private static final int REDUCCION_POR_CICLO = 4;
    private static final int TIEMPO_MINIMO = 2;
    
    /**
     * Constructor que inicializa el juego en el nivel 1
     */
    public GameModel() {
        this.nivelActual = 1;
        this.tiempoLimiteActual = calcularTiempoLimite(this.nivelActual);
    }
    
    /**
     * Calcula el tiempo límite para un nivel específico siguiendo la regla:
     * - Nivel 1-2: 20 segundos
     * - Nivel 3-4: 16 segundos (reducción de 4s)
     * - Nivel 5-6: 12 segundos (reducción de 8s)
     * - Mínimo absoluto: 2 segundos
     * 
     * @param nivelActual el nivel para el cual calcular el tiempo
     * @return el tiempo límite en segundos
     */
    public double calcularTiempoLimite(int nivelActual) {
        // Calcular cuántos ciclos de 2 niveles se han completado.
        // El primer ciclo de reducción ocurre en el nivel 3 (tras completar 2 niveles).
        int ciclosCompletados = (nivelActual - 1) / 2;
        
        double nuevoTiempo = TIEMPO_INICIAL - (ciclosCompletados * REDUCCION_POR_CICLO);
        
        // Asegurar que el tiempo no sea menor al mínimo de 2 segundos.
        return Math.max(nuevoTiempo, TIEMPO_MINIMO);
    }
    
    /**
     * Avanza al siguiente nivel y actualiza el tiempo límite correspondiente
     */
    public void avanzarNivel() {
        this.nivelActual++;
        this.tiempoLimiteActual = calcularTiempoLimite(this.nivelActual);
    }
    
    /**
     * Reinicia el juego al nivel 1
     */
    public void reiniciarJuego() {
        this.nivelActual = 1;
        this.tiempoLimiteActual = calcularTiempoLimite(this.nivelActual);
    }
    
    // Getters
    public int getNivelActual() {
        return nivelActual;
    }
    
    public double getTiempoLimiteActual() {
        return tiempoLimiteActual;
    }
    
    // Setter para permitir establecer un nivel específico (útil para testing)
    public void setNivelActual(int nivel) {
        this.nivelActual = nivel;
        this.tiempoLimiteActual = calcularTiempoLimite(this.nivelActual);
    }
    
    /**
     * Obtiene información formateada del nivel actual
     * @return String con información del nivel y tiempo
     */
    public String getInfoNivel() {
        return String.format("Nivel %d - Tiempo: %.0f segundos", nivelActual, tiempoLimiteActual);
    }
}