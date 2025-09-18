module cashking.persistance { 

    requires com.fasterxml.jackson.databind;
    requires transitive cashking.core;

    exports cashking.persistance;
    opens cashking.persistance;
    
}
