module org.example.calculater {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens org.example.calculater to javafx.fxml;
    exports org.example.calculater;
}