package proyectopoo.vistas;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JOptionPane;
import proyectopoo.utilidades.Imagenes;

public class AdminPane extends javax.swing.JFrame {
    
    Imagenes img = new Imagenes();
    
    
    
    public AdminPane() {
        
        initComponents();
        img.escalaImagenEnLabel(Icon);
        
    }
    
    public void abrirPanelInventario() {
        InventarioPane inventarioPane = new InventarioPane(true);
        inventarioPane.setAlwaysOnTop(true);
        inventarioPane.setEnabled(true);
        this.setEnabled(false);
        
        inventarioPane.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                AdminPane.this.setEnabled(true);
                AdminPane.this.toFront();
            }
        });
        
        inventarioPane.setVisible(true);
    }
    
    public void abrirPanelPagos() {
        PagosPane pagosPane = new PagosPane(true);
        pagosPane.setAlwaysOnTop(true);
        pagosPane.setEnabled(true);
        this.setEnabled(false);
        
        pagosPane.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                AdminPane.this.setEnabled(true);
                AdminPane.this.toFront();
            }
        });
        
        pagosPane.setVisible(true);
    }
    
    public void abrirPanelConfig() {
        ConfigPane configPane = new ConfigPane(true);
        configPane.setAlwaysOnTop(true);
        configPane.setEnabled(true);
        this.setEnabled(false);
        
        configPane.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                AdminPane.this.setEnabled(true);
                AdminPane.this.toFront();
            }
        });
        
        configPane.setVisible(true);
    }
    
    public void mostrarLoginPane() {
        LoginPane panelLog = new LoginPane();
        panelLog.setVisible(true);
        this.dispose(); // Cierra la ventana actual de inventario
    }

   @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Icon = new javax.swing.JLabel();
        buttonInv = new javax.swing.JButton();
        PagosPane = new javax.swing.JButton();
        ConfigPane = new javax.swing.JButton();
        LabelAdmin = new javax.swing.JLabel();
        ButtonSalir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        buttonInv.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        buttonInv.setText("Inventario");
        buttonInv.setPreferredSize(new java.awt.Dimension(162, 23));
        buttonInv.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                buttonInvMouseClicked(evt);
            }
        });
        buttonInv.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buttonInvActionPerformed(evt);
            }
        });

        PagosPane.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        PagosPane.setText("Pagos");
        PagosPane.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PagosPaneMouseClicked(evt);
            }
        });
        PagosPane.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PagosPaneActionPerformed(evt);
            }
        });

        ConfigPane.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        ConfigPane.setText("Configuración");
        ConfigPane.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ConfigPaneMouseClicked(evt);
            }
        });

        LabelAdmin.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        LabelAdmin.setText("Administrador");

        ButtonSalir.setBackground(new java.awt.Color(255, 204, 204));
        ButtonSalir.setText("Salir");
        ButtonSalir.setPreferredSize(new java.awt.Dimension(95, 23));
        ButtonSalir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ButtonSalirMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(LabelAdmin)
                .addGap(114, 114, 114))
            .addGroup(layout.createSequentialGroup()
                .addGap(91, 91, 91)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(ButtonSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ConfigPane, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PagosPane, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(buttonInv, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(91, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(37, Short.MAX_VALUE)
                .addComponent(Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LabelAdmin)
                .addGap(40, 40, 40)
                .addComponent(buttonInv, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(PagosPane)
                .addGap(30, 30, 30)
                .addComponent(ConfigPane)
                .addGap(30, 30, 30)
                .addComponent(ButtonSalir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void buttonInvMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_buttonInvMouseClicked
        abrirPanelInventario();
    }//GEN-LAST:event_buttonInvMouseClicked

    private void buttonInvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonInvActionPerformed

    }//GEN-LAST:event_buttonInvActionPerformed

    private void PagosPaneMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PagosPaneMouseClicked
        abrirPanelPagos();
    }//GEN-LAST:event_PagosPaneMouseClicked

    private void PagosPaneActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PagosPaneActionPerformed

    }//GEN-LAST:event_PagosPaneActionPerformed

    private void ConfigPaneMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ConfigPaneMouseClicked
        abrirPanelConfig();
    }//GEN-LAST:event_ConfigPaneMouseClicked

    private void ButtonSalirMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ButtonSalirMouseClicked
        int opcion = JOptionPane.showConfirmDialog(this, "¿Estás seguro de que quieres cerrar sesión?", "Cerrar Sesión", JOptionPane.YES_NO_OPTION);
        if (opcion == JOptionPane.YES_OPTION) {
            mostrarLoginPane();
        }
    }//GEN-LAST:event_ButtonSalirMouseClicked

   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ButtonSalir;
    private javax.swing.JButton ConfigPane;
    private javax.swing.JLabel Icon;
    private javax.swing.JLabel LabelAdmin;
    private javax.swing.JButton PagosPane;
    private javax.swing.JButton buttonInv;
    // End of variables declaration//GEN-END:variables
}
