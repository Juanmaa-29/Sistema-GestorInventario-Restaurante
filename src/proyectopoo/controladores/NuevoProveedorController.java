package proyectopoo.controladores;

import java.awt.Component;
import javax.swing.JOptionPane;
import proyectopoo.modelos.NuevoProveedorDAO;

public class NuevoProveedorController {
    NuevoProveedorDAO dao = new NuevoProveedorDAO();
  public void registrarNuevoUsuario(String nombre, String telefono, String correo, String direccion, String rfc, Component vista) {
        boolean resultado = dao.agregarProveedor(nombre, telefono, correo, direccion, rfc, vista);
        if (resultado) {
            JOptionPane.showMessageDialog(vista, "Proveedor Agregado con exito");
        }
    }  
}
