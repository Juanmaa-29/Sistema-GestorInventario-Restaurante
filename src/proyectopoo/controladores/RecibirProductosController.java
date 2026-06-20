package proyectopoo.controladores;

import java.awt.Component;
import proyectopoo.modelos.DetalleRecepcion;
import proyectopoo.modelos.Producto;
import proyectopoo.modelos.Proveedor;
import proyectopoo.modelos.RecibirProductosDAO;
import java.sql.SQLException;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.DefaultComboBoxModel; 

public class RecibirProductosController {

    private RecibirProductosDAO dao;

    public RecibirProductosController() {
        this.dao = new RecibirProductosDAO();
    }

    public DefaultComboBoxModel<Producto> getProductosComboBoxModel(int proveedorId) {
        DefaultComboBoxModel<Producto> model = new DefaultComboBoxModel<>();
        try {
            List<Producto> productos = dao.obtenerProductos(proveedorId);
            for (Producto p : productos) {
                model.addElement(p);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al cargar productos: " + e.getMessage(), "Error de Base de Datos", JOptionPane.ERROR_MESSAGE);
        }
        return model;
    }

    public DefaultComboBoxModel<Proveedor> getProveedoresComboBoxModel() {
        DefaultComboBoxModel<Proveedor> model = new DefaultComboBoxModel<>();
        try {
            List<Proveedor> proveedores = dao.obtenerProveedores();
            for (Proveedor p : proveedores) {
                model.addElement(p);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al cargar proveedores: " + e.getMessage(), "Error de Base de Datos", JOptionPane.ERROR_MESSAGE);
        }
        return model;
    }
    
    public DefaultComboBoxModel<String> getTiposPagoComboBoxModel() {
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        model.addElement("contado");
        model.addElement("credito");
        return model;
    }

    public boolean anadirProductoARecepcion(DetalleRecepcion detalle, Component parentComp) {
        try {
            dao.prepararRecepcion(detalle.getProductoId(), detalle.getCantidad(), detalle.getPrecioUnitario());
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(parentComp, "Error al añadir producto a la recepción temporal: " + e.getMessage(), "Error de Base de Datos", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public boolean guardarRecepcionFinal(int usuarioId, int proveedorId, String tipoPago,Component parentComp) {
        try {
            dao.guardarRecepcionCompleta(usuarioId, proveedorId, tipoPago);
            
            dao.limpiarDetalleRecepcionTemp(); 
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(parentComp, "Error al guardar la recepción final: " + e.getMessage(), "Error de Base de Datos", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
    
    
    public void limpiarRecepcionTemporal(Component parentComp) {
        try {
            dao.limpiarDetalleRecepcionTemp();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(parentComp, "Error al limpiar tabla temporal de recepción: " + e.getMessage(), "Error de Base de Datos", JOptionPane.ERROR_MESSAGE);
            System.err.println("Error al limpiar detalle_recepcion temporal: " + e.getMessage());
        }
    }
    
    public boolean eliminarDetalleRecepcionPorId(int productoId) throws SQLException {
        RecibirProductosDAO dao = new RecibirProductosDAO();
        return dao.eliminarPorIdProducto(productoId);

    }   
}