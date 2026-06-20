package proyectopoo.modelos;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConfigDAO {
    
    
    public List<Object[]> getUsuariosDatos() throws SQLException{
        
        List<Object[]> datos = new ArrayList<>();
        try (Connection con = Conexion.conectar();
            CallableStatement stmt = con.prepareCall("{CALL MostrarUsuarios()}")){
            
            ResultSet rs = stmt.executeQuery();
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
    
     public List<String> getUsuariosColumnas() throws SQLException {
        List<String> nombresColumnas = new ArrayList<>();
       
        try (Connection con = Conexion.conectar();
             CallableStatement stmt = con.prepareCall("{CALL MostrarUsuarios()}");
             ResultSet rs = stmt.executeQuery()) {

            ResultSetMetaData rsmd = rs.getMetaData();
            int columnCount = rsmd.getColumnCount();
            for (int i = 1; i <= columnCount; i++) {
                nombresColumnas.add(rsmd.getColumnLabel(i));
            }
        }
        return nombresColumnas;
    }
     
  
    public List<Object[]> getProveedoresDatos() throws SQLException{
        
        List<Object[]> datos = new ArrayList<>();
        try (Connection con = Conexion.conectar();
            CallableStatement stmt = con.prepareCall("{CALL MostrarProveedores()}")){
            
            ResultSet rs = stmt.executeQuery();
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
    
     public List<String> getProveedoresColumnas() throws SQLException {
        List<String> nombresColumnas = new ArrayList<>();
       
        try (Connection con = Conexion.conectar();
             CallableStatement stmt = con.prepareCall("{CALL MostrarProveedores()}");
             ResultSet rs = stmt.executeQuery()) {

            ResultSetMetaData rsmd = rs.getMetaData();
            int columnCount = rsmd.getColumnCount();
            for (int i = 1; i <= columnCount; i++) {
                nombresColumnas.add(rsmd.getColumnLabel(i));
            }
        }
        return nombresColumnas;
    }
     
     
   
    public List<Object[]> getProductosDatos() throws SQLException{
        
        List<Object[]> datos = new ArrayList<>();
        try (Connection con = Conexion.conectar();
            CallableStatement stmt = con.prepareCall("{CALL MostrarProductos()}")){
            
            ResultSet rs = stmt.executeQuery();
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
    
    public List<String> getProductosColumnas() throws SQLException {
        List<String> nombresColumnas = new ArrayList<>();
       
        try (Connection con = Conexion.conectar();
             CallableStatement stmt = con.prepareCall("{CALL MostrarProductos()}");
             ResultSet rs = stmt.executeQuery()) {

            ResultSetMetaData rsmd = rs.getMetaData();
            int columnCount = rsmd.getColumnCount();
            for (int i = 1; i <= columnCount; i++) {
                nombresColumnas.add(rsmd.getColumnLabel(i));
            }
        }
        return nombresColumnas;
    }
    
   public void SuspenderProducto(String nombre){
       try{
           Connection con = Conexion.conectar();
           CallableStatement stmt = con.prepareCall("{CALL SuspenderProducto(?)}");
           stmt.setString(1, nombre);
           stmt.executeQuery();
       }catch(SQLException e){
           
       }
   }
   
   public void SuspenderProveedor(String nombre){
       try{
           Connection con = Conexion.conectar();
           CallableStatement stmt = con.prepareCall("{CALL SuspenderProveedor(?)}");
           stmt.setString(1, nombre);
           stmt.executeQuery();
       }catch(SQLException e){
           
       }
   }
   
   public void SuspenderUsuario(String nombre){
       try{
           Connection con = Conexion.conectar();
           CallableStatement stmt = con.prepareCall("{CALL SuspenderUsuario(?)}");
           stmt.setString(1, nombre);
           stmt.executeQuery();
       }catch(SQLException e){
           
       }
   }
}
