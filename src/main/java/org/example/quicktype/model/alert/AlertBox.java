package org.example.quicktype.model.alert;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType; // Importar el tipo de alerta

/**
 * @author IA Developer
 * @version 1.0
 * Implementa la lógica para mostrar una alerta en la GUI [21-24].
 */
public class AlertBox implements IAlertBox {

    @Override
    public void showAlert(String title, String header, String content) {
        // Uso de javafx.scene.control.Alert
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle(title); 
        alert.setHeaderText(header); 
        alert.setContentText(content); 
        alert.showAndWait(); // Espera a que el usuario cierre la alerta.
    }
}