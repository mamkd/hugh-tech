module cl.duoc.hughtech {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;


    opens cl.duoc.hughtech to javafx.fxml;
    exports cl.duoc.hughtech;
    exports cl.duoc.hughtech.controller;
    opens cl.duoc.hughtech.controller to javafx.fxml;
}