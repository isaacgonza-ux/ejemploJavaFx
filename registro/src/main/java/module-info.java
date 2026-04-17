module com.gestionusuarios.registro {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires java.sql;

    opens com.gestionusuarios.registro to javafx.fxml;
    opens com.gestionusuarios.registro.controller to javafx.fxml;
    opens com.gestionusuarios.registro.model to javafx.base;
    exports com.gestionusuarios.registro;
}