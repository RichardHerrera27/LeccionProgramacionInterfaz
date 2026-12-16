module com.mycompany.yasuniexplorer {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.yasuniexplorer to javafx.fxml;
    exports com.mycompany.yasuniexplorer;
}
