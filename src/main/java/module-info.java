module cl.duoc.hughtech {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens cl.duoc.hughtech to javafx.fxml;
    exports cl.duoc.hughtech;
}