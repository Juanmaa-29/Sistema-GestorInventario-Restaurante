package proyectopoo.modelos;


import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class RecibirProductosDAO {

    private boolean primeraInsercionRecepcion = true; 
    
    
    public boolean eliminarPorIdProducto(int productoId) throws SQLException {
        try (Connection con = Conexion.conectar();
            CallableStatement stmt = con.prepareCall("{CALL BorrarProductoDR(?)}")) {
            stmt.setInt(1, productoId); 
            int filas = stmt.executeUpdate();
            return filas > 0;
        }catch(SQLException e){
            return false;
        }
  
    }
        
    
    public List<Producto> obtenerProductos(int proveedorId) throws SQLException {
        List<Producto> productos = new ArrayList<>();
  
        try (Connection con = Conexion.conectar();
             CallableStatement stmt = con.prepareCall("{CALL ObtenerProductos(?)}")) {

            stmt.setInt(1, proveedorId); 
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    productos.add(new Producto(rs.getInt("Id"), rs.getString("Nom")));
                }
            }
        }
        return productos;
    }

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

    public void prepararRecepcion(int productoId, int cantidad, double precioUnitario) throws SQLException {
        Connection conn = null;
        CallableStatement cstmt = null;
        try {
            conn = Conexion.conectar();
            cstmt = conn.prepareCall("{CALL PrepararRecepcion(?, ?, ?, ?)}");
            cstmt.setInt(1, productoId);
            cstmt.setInt(2, cantidad);
            cstmt.setDouble(3, precioUnitario);
            cstmt.setBoolean(4, primeraInsercionRecepcion);
            cstmt.execute();
           
            primeraInsercionRecepcion = false;
        } finally {
            Conexion.closeConnection(cstmt);
            Conexion.closeConnection(conn);
        }
    }

    public void guardarRecepcionCompleta(int usuarioId, int proveedorId, String tipoPago) throws SQLException {
        Connection conn = null;
        CallableStatement cstmt = null;
        try {
            conn = Conexion.conectar();
            
            cstmt = conn.prepareCall("{CALL RecibirProductosProveedor(?, ?, ?)}");
            cstmt.setInt(1, usuarioId);
            cstmt.setInt(2, proveedorId);
            cstmt.setString(3, tipoPago);
            cstmt.execute();
            
            primeraInsercionRecepcion = true;
        } finally {
            Conexion.closeConnection(cstmt);
            Conexion.closeConnection(conn);
        }
    }
    
    public void limpiarDetalleRecepcionTemp() throws SQLException {
        Connection conn = null;
        CallableStatement cstmt = null;
        try {
            conn = Conexion.conectar();
            cstmt = conn.prepareCall("TRUNCATE TABLE detalle_recepcion");
            cstmt.execute();
            primeraInsercionRecepcion = true; // 
        } finally { 
            Conexion.closeConnection(cstmt);
            Conexion.closeConnection(conn);
        }
    }
}