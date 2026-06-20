
package proyectopoo.modelos;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class DetalleTicketsDAO {
    
    
    
    public List<Object[]> getContenidoTickets(int ticketId) throws SQLException{
        
        List<Object[]> datos = new ArrayList<>();
        try (Connection con = Conexion.conectar();
            CallableStatement stmt = con.prepareCall("{CALL ContenidoTicket(?)}")){
            stmt.setInt(1, ticketId);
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
    
    public List<String> getNombreColumnas(int ticketId) throws SQLException {
        List<String> nombresColumnas = new ArrayList<>();
        
        try (Connection con = Conexion.conectar();
            CallableStatement stmt = con.prepareCall("{CALL ContenidoTicket(?)}")){
            stmt.setInt(1, ticketId);
            ResultSet rs = stmt.executeQuery();

            ResultSetMetaData rsmd = rs.getMetaData();
            int columnCount = rsmd.getColumnCount();
            for (int i = 1; i <= columnCount; i++) {
                nombresColumnas.add(rsmd.getColumnLabel(i));
            }
        }
        return nombresColumnas;
    }
    
    public void pagarTicket(int ticketId) throws SQLException {
        try (Connection con = Conexion.conectar();
            CallableStatement stmt = con.prepareCall("{CALL ActualizarEstado(?)}")){
                stmt.setInt(1, ticketId);
                stmt.execute();
                stmt.close();
                con.close();
            }
  
    }
}
    

