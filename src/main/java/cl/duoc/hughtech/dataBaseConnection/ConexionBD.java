package cl.duoc.hughtech.dataBaseConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {


    public static final String URL = "jdbc:mysql://localhost:3306/tickets";
    public static final String USER = "root";
    public static final String PASSWORD = "Mart18_MySQL";


    private ConexionBD(){

    }

    public static Connection getConnection() throws SQLException {

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

}
