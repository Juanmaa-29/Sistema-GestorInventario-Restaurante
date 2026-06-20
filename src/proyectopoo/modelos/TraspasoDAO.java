package proyectopoo.modelos;

import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TraspasoDAO {

    public boolean realizarTraspaso(int productoId, int origenId, int destinoId, int cantidad) throws SQLException {
        try (Connection con = Conexion.conectar();
             CallableStatement stmt = con.prepareCall("{CALL TraspasoProducto(?, ?, ?, ?)}")) {

            stmt.setInt(1, productoId);
            stmt.setInt(2, origenId);
            stmt.setInt(3, destinoId);
            stmt.setInt(4, cantidad);

            stmt.execute();
            return true;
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
    
    public List<Object[]> obtenerDatosMovTraspaso() throws SQLException {
        List<Object[]> datos = new ArrayList<>();
        try (Connection con = Conexion.conectar();
             CallableStatement stmt = con.prepareCall("{CALL MostrarMovTraspasos()}");
             ResultSet rs = stmt.executeQuery()) {

            ResultSetMetaData rsmd = rs.getMetaData();
            int columnCount = rsmd.getColumnCount();

            while (rs.next()) {
                Object[] row = new Object[columnCount];
                for (int i = 1; i <= columnCount; i++) {
                    row[i - 1] = rs.getObject(i);
                }
                datos.add(row);
            }
        }
        return datos;
    }

    public List<String> obtenerNombresColumnasMovTraspaso() throws SQLException {
        List<String> nombresColumnas = new ArrayList<>();
       
        try (Connection con = Conexion.conectar();
             CallableStatement stmt = con.prepareCall("{CALL MostrarMovTraspasos()}");
             ResultSet rs = stmt.executeQuery()) {

            ResultSetMetaData rsmd = rs.getMetaData();
            int columnCount = rsmd.getColumnCount();
            for (int i = 1; i <= columnCount; i++) {
                nombresColumnas.add(rsmd.getColumnLabel(i));
            }
        }
        return nombresColumnas;
    }
}

