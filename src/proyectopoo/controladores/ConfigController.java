
package proyectopoo.controladores;

import java.sql.SQLException;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import proyectopoo.modelos.ConfigDAO;

import proyectopoo.vistas.ConfigPane;


public final class ConfigController {
    private final ConfigPane view; // Referencia a la vista
    private final ConfigDAO model; // Referencia al modelo
    
    public ConfigController(ConfigPane view) {
        this.view = view;
        this.model = new ConfigDAO(); // Instancia el DAO
        cargarUsuariosEnTabla();
        cargarProveedoresEnTabla();// Carga inicial de datos al iniciar el controlador
        cargarProductosEnTabla();
    }
    
   
    public void cargarUsuariosEnTabla() {
        
        DefaultTableModel tableModel = view.getTablaUsuariosModel();
        
        tableModel.setRowCount(0);
        tableModel.setColumnCount(0);

        try {
            // Obtener los datos del DAO
            
            List<Object[]> datos = model.getUsuariosDatos();
            List<String> columnas = model.getUsuariosColumnas();
            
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
    
    public void cargarProveedoresEnTabla() {
        
        DefaultTableModel tableModel = view.getTablaProveedoresModel();
        
        tableModel.setRowCount(0);
        tableModel.setColumnCount(0);

        try {
            // Obtener los datos del DAO
            
            List<Object[]> datos = model.getProveedoresDatos();
            List<String> columnas = model.getProveedoresColumnas();
            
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
    
    public void cargarProductosEnTabla() {
        
        DefaultTableModel tableModel = view.getTablaProductosModel();
        
        tableModel.setRowCount(0);
        tableModel.setColumnCount(0);

        try {
            // Obtener los datos del DAO
            
            List<Object[]> datos = model.getProductosDatos();
            List<String> columnas = model.getProductosColumnas();
            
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
    
    public void actualizar(){
        cargarUsuariosEnTabla();
        cargarProveedoresEnTabla();// Carga inicial de datos al iniciar el controlador
        cargarProductosEnTabla();
    }
    
    public void SuspenderProducto(String Nombre){
        model.SuspenderProducto(Nombre);
    }
    
    public void SuspenderProveedor(String Nombre){
        model.SuspenderProveedor(Nombre);
    }
    
    public void SuspenderUsuario(String Nombre){
        model.SuspenderUsuario(Nombre);
    }
}
