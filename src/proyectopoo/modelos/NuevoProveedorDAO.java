package proyectopoo.modelos;

import java.awt.Component;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class NuevoProveedorDAO {
    
    public boolean agregarProveedor(String nombre, String telefono, String correo, String direccion, String rfc, Component Pane) {
        String sql = "{CALL NuevoProveedor(?, ?, ?, ?, ?)}";

        try (Connection con = Conexion.conectar();
                CallableStatement stmt = con.prepareCall(sql)) {
            stmt.setString(1, nombre);
            stmt.setString(2, telefono);
            stmt.setString(3, correo);
            stmt.setString(4, direccion);
            stmt.setString(5, rfc);

            stmt.execute();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(Pane, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
}
