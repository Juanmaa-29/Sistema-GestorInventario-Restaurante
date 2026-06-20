
package proyectopoo.controladores;

import java.sql.SQLException;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import proyectopoo.modelos.DetalleTicketsDAO;
import proyectopoo.vistas.PanelDetallesTickets;


public final class DetalleTicketsController {
    
    private final PanelDetallesTickets view; // Referencia a la vista
    private final DetalleTicketsDAO model;
    
     public DetalleTicketsController(PanelDetallesTickets view, int ticketId) throws SQLException {
        this.view = view;
        this.model = new DetalleTicketsDAO(); // Instancia el DAO
        cargarTicketsEnTabla(ticketId);
    }
    
    public void cargarTicketsEnTabla(int ticketId) {
        DefaultTableModel tableModel = view.getTablaTicketsModel();
        
        tableModel.setRowCount(0);
        tableModel.setColumnCount(0);

        try {
            // Obtener los datos del DAO
            
            List<Object[]> datos = model.getContenidoTickets(ticketId);
            List<String> columnas = model.getNombreColumnas(ticketId);

            // Añadir nombres de columnas al modelo de la tabla
            for (String colName : columnas) {
                tableModel.addColumn(colName);
            }

            // Añadir filas al modelo de la tabla
            for (Object[] row : datos) {
                tableModel.addRow(row);
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(view, "Error al cargar datos de los tickets: " + ex.getMessage(), "Error de Base de Datos", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void PagarTicket(int ticketId) throws SQLException{
        model.pagarTicket(ticketId);
    }
}
