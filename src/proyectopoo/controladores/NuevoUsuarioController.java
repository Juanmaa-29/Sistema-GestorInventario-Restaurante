
package proyectopoo.controladores;

import java.awt.Component;
import javax.swing.JOptionPane;
import proyectopoo.modelos.NuevoUsuarioDAO;

public class NuevoUsuarioController {
    
    NuevoUsuarioDAO model;
    
    public NuevoUsuarioController(){
        this.model = new NuevoUsuarioDAO();
    }
    
    
    public void registrarNuevoUsuario(String nombre, String telefono, int nivel, String usuario, String contrasena, Component vista) {
        boolean resultado = model.agregarUsuario(nombre, telefono, nivel, usuario, contrasena, vista);
        if (resultado) {
            JOptionPane.showMessageDialog(vista, "Usuario Agregado con exito");
        }
    }
}
