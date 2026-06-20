
package proyectopoo.vistas;

import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import proyectopoo.controladores.InventarioController;
import proyectopoo.utilidades.ExportarExcel;
import proyectopoo.utilidades.Imagenes;


public class InventarioPane extends javax.swing.JFrame {
    
    private final ExportarExcel ex;
    private final TableRowSorter<DefaultTableModel> rowSorter;
    private InventarioController controller; 
    private final Imagenes img = new Imagenes(); 
    private final boolean admin;
    public InventarioPane(boolean admin) {
        initComponents(); 
        this.admin = admin;
        this.ex = new ExportarExcel();
        if(admin){
            buttonCerrarSesion.setVisible(false);
            
        }
        img.escalaImagenEnLabel(Icon); 

        DefaultTableModel model = (DefaultTableModel) tablaInventario.getModel();
        rowSorter = new TableRowSorter<>(model);
        tablaInventario.setRowSorter(rowSorter);

        configurarAlineacionCeldas();

        this.controller = new InventarioController(this); 

        BoxProducto.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent evt) {
                controller.filtrarInventario(BoxProducto.getText().trim(), BoxProveedor.getText().trim(), CBoxAlmacen.getSelectedItem().toString().trim());
            }
        });

        BoxProveedor.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent evt) {
                controller.filtrarInventario(BoxProducto.getText().trim(), BoxProveedor.getText().trim(), CBoxAlmacen.getSelectedItem().toString().trim());
            }
        });
        
        CBoxAlmacen.addActionListener((ActionEvent e) -> {
            controller.filtrarInventario(BoxProducto.getText().trim(), BoxProveedor.getText().trim(), CBoxAlmacen.getSelectedItem().toString().trim());
        });
        
        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE); 
        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                controller.salirAplicacion(); 
            }
        });
    }

    
    public DefaultTableModel getTablaInventarioModel() {
        return (DefaultTableModel) tablaInventario.getModel();
    }
    
    public JTable getTablaInventario() {
        return tablaInventario;
    }
    
    public TableRowSorter<DefaultTableModel> getRowSorter() {
        return rowSorter;
    }
    
   
    public void abrirPanelRecibirProductos() {
        PanelRecibirProductos panelRecib = new PanelRecibirProductos();
        panelRecib.setAlwaysOnTop(true);
        panelRecib.setEnabled(true);
        this.setEnabled(false); 

        panelRecib.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                InventarioPane.this.setEnabled(true); 
                InventarioPane.this.toFront(); 
                controller.recargarInventario(); 
            }
        });
        panelRecib.setVisible(true);
    }

   
    public void abrirPanelReporteMovimientos() {
        PanelReporteMovimientos panelRepor = new PanelReporteMovimientos();
        panelRepor.setAlwaysOnTop(true);
        panelRepor.setEnabled(true);
        this.setEnabled(false);

        panelRepor.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                InventarioPane.this.setEnabled(true);
                InventarioPane.this.toFront();
                controller.recargarInventario(); 
            }
        });
        panelRepor.setVisible(true);
    }

    
    public void abrirPanelTraspaso() {
        PanelTraspaso panelTraspaso = new PanelTraspaso();
        panelTraspaso.setAlwaysOnTop(true);
        panelTraspaso.setEnabled(true);
        this.setEnabled(false);

        panelTraspaso.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                InventarioPane.this.setEnabled(true);
                InventarioPane.this.toFront();
                controller.recargarInventario();
            }
        });
        panelTraspaso.setVisible(true);
    }

    
    public void mostrarLoginPane() {
        LoginPane panelLog = new LoginPane();
        panelLog.setVisible(true);
        this.dispose(); 
    }

   
    
    private void configurarAlineacionCeldas() {
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        DefaultTableCellRenderer rightRenderer = new DefaultTableCellRenderer();
        rightRenderer.setHorizontalAlignment(SwingConstants.RIGHT);

        try {
            tablaInventario.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
            tablaInventario.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
            tablaInventario.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);
            tablaInventario.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.err.println("Error al configurar alineación de celdas: El índice de columna está fuera de rango. Asegúrate de que la tabla esté cargada primero. " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        LabelProveedor = new javax.swing.JLabel();
        LabelProducto = new javax.swing.JLabel();
        BoxProducto = new javax.swing.JTextField();
        BoxProveedor = new javax.swing.JTextField();
        BotonExportar = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        Icon = new javax.swing.JLabel();
        buttonRecib = new javax.swing.JButton();
        buttonTraspaso = new javax.swing.JButton();
        buttonMov = new javax.swing.JButton();
        ButtonSalir = new javax.swing.JButton();
        buttonCerrarSesion = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        LabelAlmacen = new javax.swing.JLabel();
        CBoxAlmacen = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaInventario = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(231, 228, 228));
        setResizable(false);

        jPanel2.setOpaque(false);

        LabelProveedor.setText("Proveedor");

        LabelProducto.setText("Producto");

        BoxProveedor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BoxProveedorActionPerformed(evt);
            }
        });

        BotonExportar.setText("Exportar");
        BotonExportar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BotonExportarMouseClicked(evt);
            }
        });

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        buttonRecib.setText("Recibir");
        buttonRecib.setPreferredSize(new java.awt.Dimension(162, 23));
        buttonRecib.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                buttonRecibMouseClicked(evt);
            }
        });
        buttonRecib.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buttonRecibActionPerformed(evt);
            }
        });

        buttonTraspaso.setText("Traspaso");
        buttonTraspaso.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                buttonTraspasoMouseClicked(evt);
            }
        });
        buttonTraspaso.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buttonTraspasoActionPerformed(evt);
            }
        });

        buttonMov.setText("Movimientos");
        buttonMov.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                buttonMovMouseClicked(evt);
            }
        });
        buttonMov.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buttonMovActionPerformed(evt);
            }
        });

        ButtonSalir.setBackground(new java.awt.Color(255, 204, 204));
        ButtonSalir.setText("Salir");
        ButtonSalir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ButtonSalirMouseClicked(evt);
            }
        });
        ButtonSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonSalirActionPerformed(evt);
            }
        });

        buttonCerrarSesion.setText("Cerrar Sesion");
        buttonCerrarSesion.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        buttonCerrarSesion.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                buttonCerrarSesionMouseClicked(evt);
            }
        });
        buttonCerrarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buttonCerrarSesionActionPerformed(evt);
            }
        });
        buttonCerrarSesion.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                buttonCerrarSesionKeyPressed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(buttonCerrarSesion)
                            .addComponent(ButtonSalir)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(buttonRecib, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(buttonMov, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(buttonTraspaso, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(42, 42, 42)
                .addComponent(buttonRecib, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(buttonMov)
                .addGap(18, 18, 18)
                .addComponent(buttonTraspaso)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(buttonCerrarSesion)
                .addGap(5, 5, 5)
                .addComponent(ButtonSalir)
                .addContainerGap())
        );

        jLabel3.setBackground(new java.awt.Color(255, 204, 102));
        jLabel3.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText(".- REPORTE DE INVENTARIO -.");

        LabelAlmacen.setText("Almacen");

        CBoxAlmacen.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Todos", "General", "Cocina", "Carpa" }));

        tablaInventario.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"Coca", null, "General", "Marval"},
                {"Sprite", null, "Cocina", null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Producto", "Cantidad", "Almacen", "Proveedor"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Integer.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tablaInventario.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        tablaInventario.setAutoscrolls(false);
        tablaInventario.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        tablaInventario.setEnabled(false);
        tablaInventario.setFocusable(false);
        tablaInventario.setRequestFocusEnabled(false);
        tablaInventario.setSelectionBackground(new java.awt.Color(244, 162, 56));
        tablaInventario.setShowGrid(true);
        jScrollPane1.setViewportView(tablaInventario);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 16, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 824, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(LabelProducto)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(BoxProducto, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(22, 22, 22)
                                .addComponent(LabelProveedor)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(BoxProveedor, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(22, 22, 22)
                                .addComponent(LabelAlmacen)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(CBoxAlmacen, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(323, 323, 323)
                                .addComponent(BotonExportar, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(20, 20, 20)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 791, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 20, Short.MAX_VALUE))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3)
                .addGap(24, 24, 24)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BoxProveedor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BoxProducto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(LabelProveedor)
                    .addComponent(LabelProducto)
                    .addComponent(LabelAlmacen)
                    .addComponent(CBoxAlmacen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 387, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BotonExportar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void buttonCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonCerrarSesionActionPerformed
 
    }//GEN-LAST:event_buttonCerrarSesionActionPerformed

    private void buttonMovActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonMovActionPerformed
     
    }//GEN-LAST:event_buttonMovActionPerformed

    private void buttonTraspasoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonTraspasoActionPerformed
        
    }//GEN-LAST:event_buttonTraspasoActionPerformed

    private void buttonRecibActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonRecibActionPerformed
        
    }//GEN-LAST:event_buttonRecibActionPerformed

    private void BoxProveedorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BoxProveedorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BoxProveedorActionPerformed

    private void ButtonSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonSalirActionPerformed
      
    }//GEN-LAST:event_ButtonSalirActionPerformed

    private void buttonRecibMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_buttonRecibMouseClicked
        controller.abrirRecibirProductos();
    }//GEN-LAST:event_buttonRecibMouseClicked

    private void buttonMovMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_buttonMovMouseClicked
        controller.abrirReporteMovimientos();

    }//GEN-LAST:event_buttonMovMouseClicked

    private void buttonTraspasoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_buttonTraspasoMouseClicked
        controller.abrirTraspaso();
    }//GEN-LAST:event_buttonTraspasoMouseClicked

    private void ButtonSalirMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ButtonSalirMouseClicked
        if(admin){
           int opcion = JOptionPane.showConfirmDialog(this, "¿Estás seguro de que quieres regresar?", "Inicio Admin", JOptionPane.YES_NO_OPTION);
           if (opcion == JOptionPane.YES_OPTION) {
               this.dispose();
        }
        }else{
            controller.salirAplicacion();
        }
        
    }//GEN-LAST:event_ButtonSalirMouseClicked

    private void buttonCerrarSesionKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_buttonCerrarSesionKeyPressed
        
    }//GEN-LAST:event_buttonCerrarSesionKeyPressed

    private void buttonCerrarSesionMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_buttonCerrarSesionMouseClicked
        if(!admin){
            controller.cerrarSesion();
        }
        
    }//GEN-LAST:event_buttonCerrarSesionMouseClicked

    private void BotonExportarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BotonExportarMouseClicked

        try {
            this.setAlwaysOnTop(false);
            ex.exportarExcel(tablaInventario);
            this.toFront();
        } catch (IOException e) {
            Logger.getLogger(InventarioPane.class.getName()).log(Level.SEVERE, null, e);
        }
    }//GEN-LAST:event_BotonExportarMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BotonExportar;
    private javax.swing.JTextField BoxProducto;
    private javax.swing.JTextField BoxProveedor;
    private javax.swing.JButton ButtonSalir;
    private javax.swing.JComboBox<String> CBoxAlmacen;
    private javax.swing.JLabel Icon;
    private javax.swing.JLabel LabelAlmacen;
    private javax.swing.JLabel LabelProducto;
    private javax.swing.JLabel LabelProveedor;
    private javax.swing.JButton buttonCerrarSesion;
    private javax.swing.JButton buttonMov;
    private javax.swing.JButton buttonRecib;
    private javax.swing.JButton buttonTraspaso;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tablaInventario;
    // End of variables declaration//GEN-END:variables
}
