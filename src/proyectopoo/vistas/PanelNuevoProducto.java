
package proyectopoo.vistas;

import javax.swing.JOptionPane;
import proyectopoo.controladores.NuevoProductoController;
import proyectopoo.modelos.Proveedor;
import proyectopoo.utilidades.Imagenes;


public class PanelNuevoProducto extends javax.swing.JFrame {
    Imagenes img = new Imagenes();
    NuevoProductoController controller;
    public PanelNuevoProducto() {
        controller = new NuevoProductoController();
        initComponents();
        img.escalaImagenEnLabel(Icon);
        CBoxProveedor.setModel(controller.getProveedoresComboBoxModel());
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        BoxDesc = new javax.swing.JTextField();
        CBoxUnidad = new javax.swing.JComboBox<>();
        Icon = new javax.swing.JLabel();
        CBoxProveedor = new javax.swing.JComboBox<>();
        LabelTitulo = new javax.swing.JLabel();
        LabelNombre = new javax.swing.JLabel();
        LabelDesc = new javax.swing.JLabel();
        LabelUnidad = new javax.swing.JLabel();
        LabelProv = new javax.swing.JLabel();
        ButtonCancelar = new javax.swing.JButton();
        ButtonGuardar = new javax.swing.JButton();
        BoxNombre = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);

        CBoxUnidad.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "pza", "kg" }));

        CBoxProveedor.setToolTipText("");

        LabelTitulo.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        LabelTitulo.setText("NUEVO PRODUCTO");

        LabelNombre.setText("Nombre");

        LabelDesc.setText("Descripcion");

        LabelUnidad.setText("Unidad");

        LabelProv.setText("Proveedor");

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
                            .addComponent(LabelDesc)
                            .addComponent(LabelUnidad, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(LabelProv))
                        .addGap(35, 35, 35)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(BoxNombre)
                            .addComponent(BoxDesc)
                            .addComponent(CBoxUnidad, 0, 168, Short.MAX_VALUE)
                            .addComponent(CBoxProveedor, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 124, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(117, 117, 117))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(LabelTitulo)
                        .addGap(104, 104, 104))))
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
                    .addComponent(LabelDesc)
                    .addComponent(BoxDesc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelUnidad)
                    .addComponent(CBoxUnidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LabelProv)
                    .addComponent(CBoxProveedor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 36, Short.MAX_VALUE)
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
        String desc = BoxDesc.getText();
        String unidad = CBoxUnidad.getSelectedItem().toString();
        Proveedor prov = (Proveedor) CBoxProveedor.getSelectedItem();
        int id = prov.getId();
        if (nombre.isEmpty()||desc.isEmpty()){
            JOptionPane.showMessageDialog(this, "Ningun campo puede quedar vacio.");
        }else{
            controller.registrarNuevoProducto(nombre, desc, unidad, id, this);
            dispose();
        }
        
        
    }//GEN-LAST:event_ButtonGuardarMouseClicked

    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField BoxDesc;
    private javax.swing.JTextField BoxNombre;
    private javax.swing.JButton ButtonCancelar;
    private javax.swing.JButton ButtonGuardar;
    private javax.swing.JComboBox<Proveedor> CBoxProveedor;
    private javax.swing.JComboBox<String> CBoxUnidad;
    private javax.swing.JLabel Icon;
    private javax.swing.JLabel LabelDesc;
    private javax.swing.JLabel LabelNombre;
    private javax.swing.JLabel LabelProv;
    private javax.swing.JLabel LabelTitulo;
    private javax.swing.JLabel LabelUnidad;
    // End of variables declaration//GEN-END:variables
}
