package proyectopoo.vistas;

import java.util.List;
import javax.swing.JOptionPane;
import proyectopoo.modelos.ModificarDAO;
import proyectopoo.utilidades.Imagenes;

public class PanelModificar extends javax.swing.JFrame {
    
    int id;
    String tipo;
    ModificarDAO dao = new ModificarDAO();
    Imagenes img = new Imagenes();
    
    public PanelModificar(int id, String tipo) {
        this.id = id;
        this.tipo = tipo;
        initComponents();
        
        img.escalaImagenEnLabel(Icon);
        
        llenarCamposCombo();
        // Al iniciar el panel
        if (BoxCampo.getItemCount() > 0) {
            cargarValorActual();
        }

        // O cada vez que cambia la selección en el combo
        BoxCampo.addActionListener(e -> {
            if (BoxCampo.getSelectedIndex() >= 0) {
                cargarValorActual();
            }
        });

    }
    
    private void llenarCamposCombo() {
        List<String> campos = dao.LlenarCBox(tipo);
        BoxCampo.removeAllItems();
        for (String campo : campos) {
            BoxCampo.addItem(campo);
        }
       
    }
    
    private void cargarValorActual() {
        String campo = BoxCampo.getSelectedItem().toString();
        String valor = dao.obtenerValorActual(tipo, id, campo);
        TextActual.setText(valor);
    }

  @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton2 = new javax.swing.JButton();
        BoxCampo = new javax.swing.JComboBox<>();
        TextActual = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        TextNuevo = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        ButtonGuardar = new javax.swing.JButton();
        ButtonCancelar = new javax.swing.JButton();
        Icon = new javax.swing.JLabel();

        jButton2.setText("jButton2");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        BoxCampo.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        BoxCampo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        TextActual.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        TextActual.setEnabled(false);
        TextActual.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TextActualActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        jLabel1.setText("Campo:");

        jLabel2.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        jLabel2.setText("Actual:");

        TextNuevo.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N

        jLabel3.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        jLabel3.setText("Nuevo:");

        ButtonGuardar.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        ButtonGuardar.setText("Guardar");
        ButtonGuardar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ButtonGuardarMouseClicked(evt);
            }
        });

        ButtonCancelar.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        ButtonCancelar.setText("Cancelar");
        ButtonCancelar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ButtonCancelarMouseClicked(evt);
            }
        });
        ButtonCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonCancelarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(20, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(TextNuevo)
                    .addComponent(TextActual)
                    .addComponent(BoxCampo, 0, 271, Short.MAX_VALUE))
                .addContainerGap(20, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(87, 87, 87)
                .addComponent(ButtonGuardar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(ButtonCancelar)
                .addGap(87, 87, 87))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(119, 119, 119))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BoxCampo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(TextActual, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(TextNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(48, 48, 48)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ButtonCancelar)
                    .addComponent(ButtonGuardar))
                .addGap(20, 20, 20))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void ButtonCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonCancelarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ButtonCancelarActionPerformed

    private void ButtonCancelarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ButtonCancelarMouseClicked
        this.dispose();
    }//GEN-LAST:event_ButtonCancelarMouseClicked

    private void TextActualActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TextActualActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TextActualActionPerformed

    private void ButtonGuardarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ButtonGuardarMouseClicked
        String campo = BoxCampo.getSelectedItem().toString();
        String nuevo = TextNuevo.getText().trim();

        // Validar INT
        if (campo.equalsIgnoreCase("nivel") || campo.equalsIgnoreCase("telefono")) {
            try {
                Integer.parseInt(nuevo);
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "El valor debe ser un número entero para el campo " + campo);
                return;  // Termina aquí si no es válido
            }
        }

        // Validar enum
        if (campo.equalsIgnoreCase("unidad")) {
            if (!nuevo.equalsIgnoreCase("pza") && !nuevo.equalsIgnoreCase("kg")) {
                JOptionPane.showMessageDialog(this, "El valor para 'unidad' debe ser 'pza' o 'kg'.");
                return;  // Termina aquí si no es válido
            }
        }

        // Aquí más validaciones si necesitas

        // Ya validado, ahora llamas al DAO
        boolean exito = false;
        try {
            exito = dao.modificarCampoConSP(id, tipo, campo, nuevo);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al modificar: " + e.getMessage());
            return;
        }

        if (exito) {
            JOptionPane.showMessageDialog(this, "Campo modificado correctamente.");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Error al modificar el campo.");
            TextNuevo.setText("");
        }


        

    }//GEN-LAST:event_ButtonGuardarMouseClicked

   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> BoxCampo;
    private javax.swing.JButton ButtonCancelar;
    private javax.swing.JButton ButtonGuardar;
    private javax.swing.JLabel Icon;
    private javax.swing.JTextField TextActual;
    private javax.swing.JTextField TextNuevo;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    // End of variables declaration//GEN-END:variables
}
