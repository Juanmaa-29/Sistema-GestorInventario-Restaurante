package proyectopoo.vistas;

import javax.swing.JOptionPane;
import proyectopoo.controladores.NuevoProveedorController;
import proyectopoo.utilidades.Imagenes;

public class PanelNuevoProveedor extends javax.swing.JFrame {
    
    Imagenes img = new Imagenes();
    NuevoProveedorController controller = new NuevoProveedorController();
    public PanelNuevoProveedor() {
        initComponents();
        img.escalaImagenEnLabel(Icon);
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        LabelTitulo = new javax.swing.JLabel();
        LabelNombre = new javax.swing.JLabel();
        LabelTel = new javax.swing.JLabel();
        LabelCorreo = new javax.swing.JLabel();
        LabelDir = new javax.swing.JLabel();
        ButtonCancelar = new javax.swing.JButton();
        ButtonGuardar = new javax.swing.JButton();
        BoxTelefono = new javax.swing.JTextField();
        BoxNombre = new javax.swing.JTextField();
        Icon = new javax.swing.JLabel();
        BoxCorreo = new javax.swing.JTextField();
        BoxDireccion = new javax.swing.JTextField();
        LabelRFC = new javax.swing.JLabel();
        BoxRFC = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);

        LabelTitulo.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        LabelTitulo.setText("NUEVO PROVEEDOR");

        LabelNombre.setText("Nombre");

        LabelTel.setText("Telefono");

        LabelCorreo.setText("Correo");

        LabelDir.setText("Direccion");

        ButtonCancelar.setText("Cancelar");
        ButtonCancelar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ButtonCancelarMouseClicked(evt);
            }
        });

        ButtonGuardar.setText("Guardar");
        ButtonGuardar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ButtonGuardarMouseClicked(evt);
            }
        });

        LabelRFC.setText("RFC");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(ButtonGuardar)
                        .addGap(45, 45, 45)
                        .addComponent(ButtonCancelar))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LabelNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(LabelTel)
                            .addComponent(LabelCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(LabelDir)
                            .addComponent(LabelRFC, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(35, 35, 35)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(BoxNombre, javax.swing.GroupLayout.DEFAULT_SIZE, 168, Short.MAX_VALUE)
                            .addComponent(BoxTelefono)
                            .addComponent(BoxCorreo, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(BoxDireccion)
                            .addComponent(BoxRFC))))
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 117, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(126, 126, 126))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(LabelTitulo)
                        .addGap(108, 108, 108))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LabelTitulo)
                .addGap(38, 38, 38)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelNombre)
                    .addComponent(BoxNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelTel)
                    .addComponent(BoxTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelCorreo)
                    .addComponent(BoxCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelDir)
                    .addComponent(BoxDireccion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelRFC)
                    .addComponent(BoxRFC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 42, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ButtonGuardar)
                    .addComponent(ButtonCancelar))
                .addGap(30, 30, 30))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void ButtonCancelarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ButtonCancelarMouseClicked
        dispose();
    }//GEN-LAST:event_ButtonCancelarMouseClicked

    private void ButtonGuardarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ButtonGuardarMouseClicked
        String nombre = BoxNombre.getText();
        String telefono = BoxTelefono.getText();
        String correo = BoxCorreo.getText();
        String direccion = BoxDireccion.getText();
        String rfc = BoxRFC.getText();
        
        if(nombre.isEmpty()||telefono.isEmpty()||correo.isEmpty()||direccion.isEmpty()||rfc.isEmpty()){
            JOptionPane.showMessageDialog(this, "Ningun campo puede quedar vacio");
        }else if(telefono.matches("^\\d+$")){
            if(correo.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")){
                if(rfc.matches("^[A-ZÑ&]{3,4}\\d{6}[A-Z0-9]{3}$")){
                    controller.registrarNuevoUsuario(nombre, telefono, correo, direccion, rfc, this);
                    dispose();
                }else{
                    JOptionPane.showMessageDialog(this, "RFC no válido.");
                }
            }else{
                JOptionPane.showMessageDialog(this, "Correo electronico no válido.");
            }
        }else{
            JOptionPane.showMessageDialog(this, "Número de teléfono no válido.");
        }
    }//GEN-LAST:event_ButtonGuardarMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField BoxCorreo;
    private javax.swing.JTextField BoxDireccion;
    private javax.swing.JTextField BoxNombre;
    private javax.swing.JTextField BoxRFC;
    private javax.swing.JTextField BoxTelefono;
    private javax.swing.JButton ButtonCancelar;
    private javax.swing.JButton ButtonGuardar;
    private javax.swing.JLabel Icon;
    private javax.swing.JLabel LabelCorreo;
    private javax.swing.JLabel LabelDir;
    private javax.swing.JLabel LabelNombre;
    private javax.swing.JLabel LabelRFC;
    private javax.swing.JLabel LabelTel;
    private javax.swing.JLabel LabelTitulo;
    // End of variables declaration//GEN-END:variables
}
