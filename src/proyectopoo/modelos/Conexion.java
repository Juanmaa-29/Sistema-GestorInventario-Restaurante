package proyectopoo.modelos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class Conexion {
    
    public static Connection conectar(){
        
        Connection conexion = null;
      
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String pass = "";
      
        try{
           
            conexion = DriverManager.getConnection(url, user, pass);
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, "Error al conectar con la base de datos");
        }
        
        return conexion;
    }
    
    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar la conexión: " + e.getMessage());
            }
        }
    }

    public static void closeConnection(Statement statement) {
        if (statement != null) {
            try {
                statement.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar el statement: " + e.getMessage());
            }
        }
    }

    public static void closeConnection(ResultSet resultSet) {
        if (resultSet != null) {
            try {
                resultSet.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar el resultSet: " + e.getMessage());
            }
        }
    }   
}

