package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final  String driver = "com.mysql.cj.jdbc.Driver";
    private static final  String jdbc_url = "jdbc:mysql://localhost:3306/bankmanagement?allowedPublicKeyRetrieval=true";
    private static final String user = "root";
    private static final String password = "2003@manish";


    public  static Connection getConnection() throws SQLException
    {
        return DriverManager.getConnection(jdbc_url,user,password);
    }


}
