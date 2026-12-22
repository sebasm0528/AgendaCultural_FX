module ec.edu.esfot.cultura {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    exports ec.edu.esfot.cultura;
    opens ec.edu.esfot.cultura.controladores to javafx.fxml;
    opens ec.edu.esfot.cultura.modelos to javafx.base;
}
