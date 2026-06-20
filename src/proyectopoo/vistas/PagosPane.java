package proyectopoo.vistas;

import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import proyectopoo.controladores.PagosController;
import proyectopoo.utilidades.Imagenes;


public class PagosPane extends javax.swing.JFrame {
    
    private final TableRowSorter<DefaultTableModel> rowSorter;
    Imagenes img = new Imagenes();
    private final PagosController controller;
    private final boolean admin;
    
    public PagosPane(boolean admin) {
        this.admin = admin;
        initComponents();
        
        if(admin){
            buttonCerrarSesion.setVisible(false);
        }
        
        img.escalaImagenEnLabel(Icon);
        
        DefaultTableModel model = (DefaultTableModel) TablaTickets.getModel();
        rowSorter = new TableRowSorter<>(model);
        TablaTickets.setRowSorter(rowSorter);
        
        this.controller = new PagosController(this);
        
        TablaTickets.addMouseListener(new java.awt.event.MouseAdapter() {
            
            @Override
            public void  mouseClicked(java.awt.event.MouseEvent evt){
                
                try {
                    int filaSeleccionada = TablaTickets.rowAtPoint(evt.getPoint());
                    int ticketId = Integer.parseInt(TablaTickets.getValueAt(filaSeleccionada, 0).toString());
                    String estado = TablaTickets.getValueAt(filaSeleccionada,4).toString();
                    PanelDetallesTickets panelDetalle = new PanelDetallesTickets(ticketId,estado);
                    
                    if(filaSeleccionada >= 0) {
                        
                        panelDetalle.setAlwaysOnTop(true);   
                        panelDetalle.setEnabled(true);        
                        PagosPane.this.setEnabled(false);                     
                        
                        panelDetalle.addWindowListener(new WindowAdapter() {
                            
                            @Override
                            public void windowClosed(WindowEvent e) {
                                PagosPane.this.setEnabled(true);  
                                PagosPane.this.toFront();          
                                controller.recargarDatos();
                            }
                            
                        });
                        
                        panelDetalle.setVisible(true);
                    }
                } catch (SQLException ex) {
                    Logger.getLogger(PagosPane.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        });
        
        
        
        BoxProveedor.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent evt) {
                controller.filtrarInventario(BoxProveedor.getText().trim(), BoxEstado.getSelectedItem().toString().trim());
            }
        });

        BoxEstado.addActionListener((ActionEvent e) -> {
            controller.filtrarInventario(BoxProveedor.getText().trim(), BoxEstado.getSelectedItem().toString().trim());
        });
        
                
        
    }

    public void mostrarLoginPane() {
        LoginPane panelLog = new LoginPane();
        panelLog.setVisible(true);
        this.dispose(); 
    }
    
    public DefaultTableModel getTablaTicketsModel() {
        return (DefaultTableModel) TablaTickets.getModel();
    }
   
    public TableRowSorter<DefaultTableModel> getRowSorter() {
        return rowSorter;
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Icon = new javax.swing.JLabel();
        Title = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        TablaTickets = new javax.swing.JTable();
        buttonSalir = new javax.swing.JButton();
        LabelProveedor = new javax.swing.JLabel();
        BoxProveedor = new javax.swing.JTextField();
        BoxEstado = new javax.swing.JComboBox<>();
        labelEstado = new javax.swing.JLabel();
        buttonCerrarSesion = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        Icon.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N

        Title.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        Title.setText("CONTROL DE PAGOS");

        TablaTickets.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Ticket", "Fecha", "Proveedor", "Total", "Estado"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(TablaTickets);

        buttonSalir.setBackground(new java.awt.Color(255, 204, 204));
        buttonSalir.setText("Salir");
        buttonSalir.setPreferredSize(new java.awt.Dimension(77, 23));
        buttonSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buttonSalirActionPerformed(evt);
            }
        });

        LabelProveedor.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        LabelProveedor.setText("Proveedor");

        BoxProveedor.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        BoxProveedor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BoxProveedorActionPerformed(evt);
            }
        });

        BoxEstado.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        BoxEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Todo", "Pagado", "Pendiente" }));

        labelEstado.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        labelEstado.setText("Estado");

        buttonCerrarSesion.setBackground(new java.awt.Color(255, 204, 204));
        buttonCerrarSesion.setText("Cerrar Sesion");
        buttonCerrarSesion.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        buttonCerrarSesion.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                buttonCerrarSesionMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 761, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(71, 71, 71)
                                .addComponent(LabelProveedor, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(BoxProveedor, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(labelEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(BoxEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(68, 68, 68))))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(buttonCerrarSesion)
                            .addComponent(buttonSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(217, 217, 217)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Title)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(14, 14, 14)
                                .addComponent(Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(buttonSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(buttonCerrarSesion))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(Title)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BoxEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(labelEstado)
                    .addComponent(BoxProveedor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(LabelProveedor))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 382, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(17, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void BoxProveedorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BoxProveedorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BoxProveedorActionPerformed

    private void buttonSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonSalirActionPerformed
       if(admin){
           int opcion = JOptionPane.showConfirmDialog(this, "¿Estás seguro de que quieres regresar?", "Inicio Admin", JOptionPane.YES_NO_OPTION);
           if (opcion == JOptionPane.YES_OPTION) {
               this.dispose();
        }
        }else{
            controller.salirAplicacion();
        }
        
    }//GEN-LAST:event_buttonSalirActionPerformed

    private void buttonCerrarSesionMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_buttonCerrarSesionMouseClicked
        if(!admin){
            controller.cerrarSesion();
        }
    }//GEN-LAST:event_buttonCerrarSesionMouseClicked
    
   
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> BoxEstado;
    private javax.swing.JTextField BoxProveedor;
    private javax.swing.JLabel Icon;
    private javax.swing.JLabel LabelProveedor;
    private javax.swing.JTable TablaTickets;
    private javax.swing.JLabel Title;
    private javax.swing.JButton buttonCerrarSesion;
    private javax.swing.JButton buttonSalir;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel labelEstado;
    // End of variables declaration//GEN-END:variables
}
