package proyectopoo.utilidades;

import java.awt.Image;
import javax.swing.ImageIcon;

public class Imagenes {
    
    public void escalaImagenEnLabel(javax.swing.JLabel label) {
        ImageIcon originalIcon = new ImageIcon(getClass().getResource("/resources/icon.png"));
        int width = label.getWidth();
        int height = label.getHeight();

        if (width > 0 && height > 0) {
            Image scaledImage = originalIcon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
            label.setIcon(new ImageIcon(scaledImage));
        }
    }
}
