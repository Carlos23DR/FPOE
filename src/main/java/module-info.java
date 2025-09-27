module org.example.quicktype {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics; // Se requiere para Stage y Scene

    // Abrir (opens) los paquetes al módulo javafx.fxml para que cargue las vistas
    opens org.example.quicktype to javafx.fxml, javafx.graphics;
    opens org.example.quicktype.controller to javafx.fxml;
    opens org.example.quicktype.view to javafx.fxml;
    
    // Exportar (exports) el paquete principal y los paquetes de controladores, modelos y vistas.
    exports org.example.quicktype;
    exports org.example.quicktype.model.player;
    exports org.example.quicktype.model.alert;
    exports org.example.quicktype.model.game;
    exports org.example.quicktype.controller;
    exports org.example.quicktype.view;
}