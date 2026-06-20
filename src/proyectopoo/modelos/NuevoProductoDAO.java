package proyectopoo.modelos;

import java.awt.Component;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class NuevoProductoDAO {
    
     public List<Proveedor> obtenerProveedores() throws SQLException {
        List<Proveedor> proveedores = new ArrayList<>();
        try (Connection con = Conexion.conectar();
             CallableStatement stmt = con.prepareCall("{CALL ObtenerProveedores()}");
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                proveedores.add(new Proveedor(rs.getInt("Id"), rs.getString("Nom")));
            }
        } 
    
        return proveedores;
    }
     
    public boolean nuevoProducto(String nombre, String desc, String unidad, int id, Component Pane) {
        String sql = "{CALL NuevoProducto(?, ?, ?, ?)}";

        try (Connection con = Conexion.conectar();
                CallableStatement stmt = con.prepareCall(sql)) {
            stmt.setString(1, nombre);
            stmt.setString(2, desc);
            stmt.setString(3, unidad);
            stmt.setInt(4, id);
   
            stmt.execute();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(Pane, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
}
