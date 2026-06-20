package proyectopoo.controladores;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import proyectopoo.modelos.PagosDAO;
import proyectopoo.vistas.PagosPane;


public final class PagosController {
    
    private final PagosPane view; 
    private final PagosDAO model;
    
     public PagosController(PagosPane view) {
        this.view = view;
        this.model = new PagosDAO(); 
        cargarTicketsEnTabla(); 
    }
     
    public void cargarTicketsEnTabla() {
        DefaultTableModel tableModel = view.getTablaTicketsModel();
        
        tableModel.setRowCount(0);
        tableModel.setColumnCount(0);

        try {
            
            List<Object[]> datos = model.getTicketsData();
            List<String> columnas = model.getNombreColumnas();

            
            for (String colName : columnas) {
                tableModel.addColumn(colName);
            }

            for (Object[] row : datos) {
                tableModel.addRow(row);
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(view, "Error al cargar datos de los tickets: " + ex.getMessage(), "Error de Base de Datos", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void recargarDatos(){
        cargarTicketsEnTabla();
    }
    
    
    public void filtrarInventario(String proveedor, String estado) {
        List<RowFilter<Object, Object>> filters = new ArrayList<>();

        if (!estado.isEmpty() && !"Todo".equals(estado)) {
            filters.add(RowFilter.regexFilter("(?i)" + estado, 4)); // Columna 0 para producto
        }

        if (!proveedor.isEmpty()) {
            filters.add(RowFilter.regexFilter("(?i)" + proveedor, 2)); // Columna 3 para proveedor
        }

        if (filters.isEmpty()) {
            view.getRowSorter().setRowFilter(null);
        } else {
            view.getRowSorter().setRowFilter(RowFilter.andFilter(filters));
        }
    }
    
    public void cerrarSesion() {
        int opcion = JOptionPane.showConfirmDialog(view, "¿Estás seguro de que quieres cerrar sesión?", "Cerrar Sesión", JOptionPane.YES_NO_OPTION);
        if (opcion == JOptionPane.YES_OPTION) {
            view.mostrarLoginPane();
        }
    }

    public void salirAplicacion() {
        int opcion = JOptionPane.showConfirmDialog(view, "¿Estás seguro de que quieres salir de la aplicación?", "Salir", JOptionPane.YES_NO_OPTION);
        if (opcion == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}
