module cashking.ui {
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.graphics;

    requires transitive cashking.core;        
    requires transitive cashking.persistance;
    requires java.net.http; 
    requires com.fasterxml.jackson.databind;

    opens cashking.ui;

    exports cashking.ui;
}
