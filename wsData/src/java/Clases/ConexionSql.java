package Clases;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class ConexionSql {
    Connection cn;
    //String url = "jdbc:sqlserver://DESKTOP-MDUMCDU:1433;databaseName=Controlganado";
    String url="jdbc:sqlserver://localhost\\MSSQL:1433;databaseName=Controlganado";
    String user = "SYSTEM";
    String password = "123";
    
    public Connection getConexionSql(){//Sql-Server
        try{
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            cn=DriverManager.getConnection(url, user, password);
        }
        catch (ClassNotFoundException | SQLException ex){
            return null;
        }
        return cn;
    }
    
}