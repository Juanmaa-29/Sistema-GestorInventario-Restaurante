package proyectopoo.controladores;

import java.awt.Component;
import java.sql.SQLException;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import proyectopoo.modelos.NuevoProductoDAO;
import proyectopoo.modelos.Proveedor;


public class NuevoProductoController {
    NuevoProductoDAO dao = new NuevoProductoDAO();
    
    public NuevoProductoController(){
        
    }
    
    public DefaultComboBoxModel<Proveedor> getProveedoresComboBoxModel() {
        DefaultComboBoxModel<Proveedor> model = new DefaultComboBoxModel<>();
        try {
            List<Proveedor> proveedores = dao.obtenerProveedores();
            for (Proveedor p : proveedores) {
                 model.addElement(p);
            }
        }catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al cargar proveedores: " + e.getMessage(), "Error de Base de Datos", JOptionPane.ERROR_MESSAGE);
        }
        return model;
    }
    
    public void registrarNuevoProducto(String nombre, String desc, String unidad, int id, Component vista) {
        boolean resultado = dao.nuevoProducto(nombre, desc, unidad, id, vista);
        if (resultado) {
            JOptionPane.showMessageDialog(vista, "Producto Agregado con exito");
        }
    }
}
