package proyectopoo.controladores;

import java.awt.Component;
import java.awt.HeadlessException;
import java.sql.SQLException;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import proyectopoo.modelos.TraspasoDAO;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import proyectopoo.vistas.PanelReporteMovimientos;
import proyectopoo.modelos.Producto;

public final class TraspasoController {

    private TraspasoDAO dao;
    private PanelReporteMovimientos view;

    public TraspasoController(PanelReporteMovimientos view) {
        dao = new TraspasoDAO();
        this.view = view;
        cargarMovEnTabla();
    }
    
    public TraspasoController(){
        dao = new TraspasoDAO();
    }

    public boolean procesarTraspaso(int productoId, int cantidad, int origenIndex, int destinoIndex,Component parentComp) {
        try {
            
            if (origenIndex == destinoIndex) {
                JOptionPane.showMessageDialog(parentComp, "El almacén de origen y destino no pueden ser iguales.");
                return false;
            }
            
            if (cantidad < 1 ){
                JOptionPane.showMessageDialog(parentComp, "La cantidad debe ser mayor a 0");
                return false;
            }
            
            boolean exito = dao.realizarTraspaso(productoId, origenIndex + 1, destinoIndex + 1, cantidad);
            if (exito) {
                JOptionPane.showMessageDialog(parentComp, "Traspaso realizado con éxito.");
                return true;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(parentComp, "ID de producto no válido.");
            return false;
        } catch (HeadlessException | SQLException e) {
            JOptionPane.showMessageDialog(parentComp, "Error al realizar traspaso: " + e.getMessage());
            return false;
        }
        return false;
    }
    
    
    public DefaultComboBoxModel<Producto> getProductosComboBoxModel(int proveedorId,Component parentComp) {
        DefaultComboBoxModel<Producto> model = new DefaultComboBoxModel<>();
        try {
            List<Producto> productos = dao.obtenerProductos(proveedorId);
            for (Producto p : productos) {
                model.addElement(p);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(parentComp, "Error al cargar productos: " + e.getMessage(), "Error de Base de Datos", JOptionPane.ERROR_MESSAGE);
        }
        return model;
    }
    
    public void cargarMovEnTabla() {
        
        DefaultTableModel tableModel = this.view.getTablaMovimientos();
        
        tableModel.setRowCount(0);
        tableModel.setColumnCount(0);

        try {
            
            List<Object[]> datos = dao.obtenerDatosMovTraspaso();
            List<String> columnas = dao.obtenerNombresColumnasMovTraspaso();

            
            for (String colName : columnas) {
                tableModel.addColumn(colName);
            }

            
            for (Object[] row : datos) {
                tableModel.addRow(row);
            }
            
            
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(view, "Error al cargar datos del inventario: " + ex.getMessage(), "Error de Base de Datos", JOptionPane.ERROR_MESSAGE);
        }
    }
   
}
