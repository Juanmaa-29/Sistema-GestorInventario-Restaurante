
package proyectopoo.modelos;

import java.awt.Component;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.JOptionPane;


public class NuevoUsuarioDAO {
    
     public boolean agregarUsuario(String nombre, String telefono, int nivel, String usuario, String contrasena, Component Pane) {
        String sql = "{CALL NuevoUsuario(?, ?, ?, ?, ?)}";

        try (Connection con = Conexion.conectar();
                CallableStatement stmt = con.prepareCall(sql)) {
            stmt.setString(1, nombre);
            stmt.setString(2, telefono);
            stmt.setInt(3, nivel);
            stmt.setString(4, usuario);
            stmt.setString(5, contrasena);

            stmt.execute();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(Pane, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
     
}
