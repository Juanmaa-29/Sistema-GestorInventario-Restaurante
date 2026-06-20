package proyectopoo.vistas;

import javax.swing.JOptionPane;
import proyectopoo.controladores.NuevoUsuarioController;
import proyectopoo.utilidades.Imagenes;

public class PanelNuevoUsuario extends javax.swing.JFrame {
    
    Imagenes img = new Imagenes();
    NuevoUsuarioController controller = new NuevoUsuarioController();
    
    public PanelNuevoUsuario() {
        initComponents();
        img.escalaImagenEnLabel(Icon);
        
    }
    
    public int nivelUsuario(String nivel){
        if (null != nivel)switch (nivel) {
            case "Administrador" -> {
                return 1;
            }
            case "Inventario" -> {
                return 2;
            }
            case "Pagos" -> {
                return 3;
            }
            default -> {
            }
        }
        return 0;
    }
    
    public String validarPass(String p1, String p2){
        if(p1.equals(p2)){
            return p1;
        }else{
            return "N";
        }
    }
    
        
    public void nuevoUsuario(){
        
        String nombre = BoxNombre.getText();
        String tel = BoxTel.getText();
        String usuario = BoxUsuario.getText();
        int nivel = nivelUsuario(CBoxNivel.getSelectedItem().toString());
        String pass = validarPass(Passw1.getText(), Passw2.getText());
        
        if(nombre.isEmpty()|| tel.isEmpty() || usuario.isEmpty() || nivel==0){
            JOptionPane.showMessageDialog(this, "Por favor llena todos los campos");
        }else if(tel.matches("^\\d+$")){
            if(!"N".equals(pass)){
                controller.registrarNuevoUsuario(nombre, tel, nivel, usuario, pass, this);
            }else{
                JOptionPane.showMessageDialog(this, "Las contraseñas no coinciden");
            }
        }else{
            JOptionPane.showMessageDialog(this, "Número de telefono no válido");
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Icon = new javax.swing.JLabel();
        LabelTitulo = new javax.swing.JLabel();
        LabelNombre = new javax.swing.JLabel();
        LabelTel = new javax.swing.JLabel();
        LabelNivel = new javax.swing.JLabel();
        LabelProv = new javax.swing.JLabel();
        ButtonCancelar = new javax.swing.JButton();
        ButtonGuardar = new javax.swing.JButton();
        BoxNombre = new javax.swing.JTextField();
        BoxTel = new javax.swing.JTextField();
        CBoxNivel = new javax.swing.JComboBox<>();
        BoxUsuario = new javax.swing.JTextField();
        LabelContra = new javax.swing.JLabel();
        Passw1 = new javax.swing.JPasswordField();
        Passw2 = new javax.swing.JPasswordField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);

        LabelTitulo.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        LabelTitulo.setText("NUEVO USUARIO");

        LabelNombre.setFont(LabelTitulo.getFont());
        LabelNombre.setText("Nombre");

        LabelTel.setFont(LabelTitulo.getFont());
        LabelTel.setText("Telefono");

        LabelNivel.setFont(LabelTitulo.getFont());
        LabelNivel.setText("Nivel");

        LabelProv.setFont(LabelTitulo.getFont());
        LabelProv.setText("Usuario");

        ButtonCancelar.setFont(LabelTitulo.getFont());
        ButtonCancelar.setText("Cancelar");
        ButtonCancelar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ButtonCancelarMouseClicked(evt);
            }
        });

        ButtonGuardar.setFont(LabelTitulo.getFont());
        ButtonGuardar.setText("Guardar");
        ButtonGuardar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ButtonGuardarMouseClicked(evt);
            }
        });

        CBoxNivel.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Administrador", "Inventario", "Pagos" }));

        LabelContra.setFont(LabelTitulo.getFont());
        LabelContra.setText("Contraseña");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(ButtonGuardar)
                        .addGap(42, 42, 42)
                        .addComponent(ButtonCancelar)
                        .addGap(14, 14, 14))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGap(35, 35, 35)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LabelNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(LabelTel)
                            .addComponent(LabelNivel, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(LabelProv)
                            .addComponent(LabelContra))
                        .addGap(35, 35, 35)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(BoxUsuario)
                            .addComponent(Passw1)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(BoxNombre)
                                    .addComponent(BoxTel)
                                    .addComponent(CBoxNivel, 0, 168, Short.MAX_VALUE))
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addComponent(Passw2))))
                .addGap(57, 57, 57))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(LabelTitulo))
                .addGap(125, 125, 125))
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
                    .addComponent(BoxTel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelNivel)
                    .addComponent(CBoxNivel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelProv)
                    .addComponent(BoxUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(21, 21, 21)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelContra)
                    .addComponent(Passw1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(Passw2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 61, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ButtonCancelar)
                    .addComponent(ButtonGuardar))
                .addGap(17, 17, 17))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents
    
    private void ButtonCancelarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ButtonCancelarMouseClicked
       dispose();
    }//GEN-LAST:event_ButtonCancelarMouseClicked

    private void ButtonGuardarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ButtonGuardarMouseClicked
       nuevoUsuario();
    }//GEN-LAST:event_ButtonGuardarMouseClicked

    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField BoxNombre;
    private javax.swing.JTextField BoxTel;
    private javax.swing.JTextField BoxUsuario;
    private javax.swing.JButton ButtonCancelar;
    private javax.swing.JButton ButtonGuardar;
    private javax.swing.JComboBox<String> CBoxNivel;
    private javax.swing.JLabel Icon;
    private javax.swing.JLabel LabelContra;
    private javax.swing.JLabel LabelNivel;
    private javax.swing.JLabel LabelNombre;
    private javax.swing.JLabel LabelProv;
    private javax.swing.JLabel LabelTel;
    private javax.swing.JLabel LabelTitulo;
    private javax.swing.JPasswordField Passw1;
    private javax.swing.JPasswordField Passw2;
    // End of variables declaration//GEN-END:variables
}
