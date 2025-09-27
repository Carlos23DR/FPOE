package org.example.quicktype.model.alert;

/**
 * @author IA Developer
 * @version 1.0
 * Interfaz que define un contrato para mostrar ventanas de alerta.
 */
public interface IAlertBox {
    // Firma del método para mostrar una alerta con título, cabecera y contenido.
    void showAlert(String title, String header, String content); 
}