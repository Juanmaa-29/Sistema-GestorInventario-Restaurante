package proyectopoo.controladores;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.RowFilter;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import proyectopoo.modelos.InventarioDAO; 
import proyectopoo.vistas.InventarioPane;



public class InventarioController {

    private InventarioPane view; // Referencia a la vista
    private InventarioDAO model; // Referencia al modelo de datos (DAO)

    public InventarioController(InventarioPane view) {
        this.view = view;
        this.model = new InventarioDAO(); // Instancia el DAO
        cargarInventarioEnTabla(); // Carga inicial de datos al iniciar el controlador
    }

    public void cargarInventarioEnTabla() {
        
        DefaultTableModel tableModel = view.getTablaInventarioModel();
        
        tableModel.setRowCount(0);
        tableModel.setColumnCount(0);

        try {
            // Obtener los datos del DAO
            
            List<Object[]> datos = model.obtenerDatosInventario();
            List<String> columnas = model.obtenerNombresColumnasInventario();

            // Añadir nombres de columnas al modelo de la tabla
            for (String colName : columnas) {
                tableModel.addColumn(colName);
            }

            // Añadir filas al modelo de la tabla
            for (Object[] row : datos) {
                tableModel.addRow(row);
            }
            
            
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(view, "Error al cargar datos del inventario: " + ex.getMessage(), "Error de Base de Datos", JOptionPane.ERROR_MESSAGE);
        }
    }
   

    

    public void recargarInventario() {
        cargarInventarioEnTabla();
    }

    public void filtrarInventario(String producto, String proveedor, String almacen) {
        List<RowFilter<Object, Object>> filters = new ArrayList<>();

        if (!producto.isEmpty()) {
            filters.add(RowFilter.regexFilter("(?i)" + producto, 0)); // Columna 0 para producto
        }

        if (!proveedor.isEmpty()) {
            filters.add(RowFilter.regexFilter("(?i)" + proveedor, 3)); // Columna 3 para proveedor
        }

        if (!almacen.isEmpty() && !"Todos".equals(almacen)) {
            filters.add(RowFilter.regexFilter("(?i)" + almacen, 2)); // Columna 2 para almacen
        }

        if (filters.isEmpty()) {
            view.getRowSorter().setRowFilter(null);
        } else {
            view.getRowSorter().setRowFilter(RowFilter.andFilter(filters));
        }
    }



    public void abrirRecibirProductos() {
        view.abrirPanelRecibirProductos();
    }

    public void abrirReporteMovimientos() {
        view.abrirPanelReporteMovimientos();
    }

    public void abrirTraspaso() {
        view.abrirPanelTraspaso();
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