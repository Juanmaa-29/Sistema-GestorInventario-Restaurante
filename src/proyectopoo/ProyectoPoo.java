package proyectopoo;


import proyectopoo.vistas.LoginPane;
import proyectopoo.temas.OrangeLight;
import javax.swing.*;



public class ProyectoPoo {

    public static void main(String[] args) {

            try {
                
                OrangeLight.setup();

                UIManager.put("TextComponent.arc", 25);
                UIManager.put("Button.arc", 25);
                UIManager.put("Component.arc", 25);
                
                LoginPane pane = new LoginPane();
                
                pane.setVisible(true);
               
            }catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error al abrir la aplicación: " + e.getMessage());
            }

            
  
    }
}
