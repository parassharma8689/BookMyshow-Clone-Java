package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataBaseConfig {

    static String url ="jdbc:mysql://localhost:3306/Bookshows";
    static String username = "root";
    static String password = "01-Jul-2001";

    public static Connection getConnection() {
        try{
            return DriverManager.getConnection(url,username,password);

        }
        catch (SQLException e){
        }

return null;

    }

}
