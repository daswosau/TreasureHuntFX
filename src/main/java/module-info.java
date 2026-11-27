module org.example.thfx {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.thfx to javafx.fxml;
    exports org.example.thfx;
}