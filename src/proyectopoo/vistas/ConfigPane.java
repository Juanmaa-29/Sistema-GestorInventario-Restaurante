package proyectopoo.vistas;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import proyectopoo.controladores.ConfigController;
import proyectopoo.utilidades.Imagenes;

public class ConfigPane extends javax.swing.JFrame {
    
    Imagenes img = new Imagenes();
    private final boolean admin;
    private ConfigController controller;
    
    public ConfigPane(boolean admin) {
        initComponents();
        this.admin = admin;
        ocultarPestanas();
        img.escalaImagenEnLabel(Icon);
        
        this.controller = new ConfigController(this);
        
        ocultarColumnaID(TablaUsuarios, 0);
        ocultarColumnaID(TablaProveedores, 0);
        ocultarColumnaID(TablaProductos, 0);
        
    }
    
    private void ocultarColumnaID(JTable tabla, int columnaIndex) {
        tabla.getColumnModel().getColumn(columnaIndex).setMinWidth(0);
        tabla.getColumnModel().getColumn(columnaIndex).setMaxWidth(0);
        tabla.getColumnModel().getColumn(columnaIndex).setWidth(0);
    }

    

    
    private void ocultarPestanas() {
        tabbedPane.setUI(new javax.swing.plaf.basic.BasicTabbedPaneUI() {
            @Override
            protected int calculateTabAreaHeight(int tabPlacement, int runCount, int maxTabHeight) {
                return 0;
            }

            @Override
            protected void installDefaults() {
                super.installDefaults();
                contentBorderInsets = new java.awt.Insets(0, 0, 0, 0); 
            }
        });
    }
    
    public DefaultTableModel getTablaUsuariosModel() {
        return (DefaultTableModel) TablaUsuarios.getModel();
    }
    
    public DefaultTableModel getTablaProveedoresModel() {
        return (DefaultTableModel) TablaProveedores.getModel();
    }
    
    public DefaultTableModel getTablaProductosModel() {
        return (DefaultTableModel) TablaProductos.getModel();
    }
    
    public void abrirPanelNuevoUsuario() {
        PanelNuevoUsuario panelUsuario = new PanelNuevoUsuario();
        panelUsuario.setAlwaysOnTop(true);
        panelUsuario.setEnabled(true);
        this.setEnabled(false); 

        panelUsuario.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                ConfigPane.this.setEnabled(true); 
                ConfigPane.this.toFront(); 
                controller.actualizar(); 
                ocultarColumnaID(TablaUsuarios, 0);
                ocultarColumnaID(TablaProveedores, 0);
                ocultarColumnaID(TablaProductos, 0);
            }
        });
        panelUsuario.setVisible(true);
    }
    
    public void abrirPanelNuevoProducto() {
        PanelNuevoProducto panelProducto = new PanelNuevoProducto();
        panelProducto.setAlwaysOnTop(true);
        panelProducto.setEnabled(true);
        this.setEnabled(false);

        panelProducto.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                ConfigPane.this.setEnabled(true); 
                ConfigPane.this.toFront(); 
                controller.actualizar(); 
                ocultarColumnaID(TablaUsuarios, 0);
                ocultarColumnaID(TablaProveedores, 0);
                ocultarColumnaID(TablaProductos, 0);
            }
        });
        panelProducto.setVisible(true);
    }
    
    public void abrirPanelNuevoProveedor() {
        PanelNuevoProveedor panelProveedor = new PanelNuevoProveedor();
        panelProveedor.setAlwaysOnTop(true);
        panelProveedor.setEnabled(true);
        this.setEnabled(false); 

        panelProveedor.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                ConfigPane.this.setEnabled(true); 
                ConfigPane.this.toFront(); 
                controller.actualizar(); 
                ocultarColumnaID(TablaUsuarios, 0);
                ocultarColumnaID(TablaProveedores, 0);
                ocultarColumnaID(TablaProductos, 0);
                
            }
        });
        panelProveedor.setVisible(true);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        BotonNuevo = new javax.swing.JButton();
        BotonBorrar = new javax.swing.JButton();
        ButtonEditar = new javax.swing.JButton();
        PanelBotones = new javax.swing.JPanel();
        ButtonUsuarios = new javax.swing.JButton();
        ButtonProveedores = new javax.swing.JButton();
        ButtonProductos = new javax.swing.JButton();
        Icon = new javax.swing.JLabel();
        ButtonSalir = new javax.swing.JButton();
        tabbedPane = new javax.swing.JTabbedPane();
        UsuariosPane = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        TablaUsuarios = new javax.swing.JTable();
        ProveedoresPane = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        TablaProveedores = new javax.swing.JTable();
        ProductosPane = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        TablaProductos = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        BotonNuevo.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        BotonNuevo.setText("Nuevo");
        BotonNuevo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BotonNuevoMouseClicked(evt);
            }
        });
        BotonNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BotonNuevoActionPerformed(evt);
            }
        });

        BotonBorrar.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        BotonBorrar.setText("Borrar");
        BotonBorrar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BotonBorrarMouseClicked(evt);
            }
        });

        ButtonEditar.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        ButtonEditar.setText("Editar");
        ButtonEditar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ButtonEditarMouseClicked(evt);
            }
        });

        ButtonUsuarios.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        ButtonUsuarios.setText("Usuarios");
        ButtonUsuarios.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ButtonUsuariosMouseClicked(evt);
            }
        });
        ButtonUsuarios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonUsuariosActionPerformed(evt);
            }
        });

        ButtonProveedores.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        ButtonProveedores.setText("Proveedores");
        ButtonProveedores.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ButtonProveedoresMouseClicked(evt);
            }
        });

        ButtonProductos.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        ButtonProductos.setText("Productos");
        ButtonProductos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ButtonProductosMouseClicked(evt);
            }
        });

        ButtonSalir.setBackground(new java.awt.Color(255, 204, 204));
        ButtonSalir.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        ButtonSalir.setText("Salir");
        ButtonSalir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ButtonSalirMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout PanelBotonesLayout = new javax.swing.GroupLayout(PanelBotones);
        PanelBotones.setLayout(PanelBotonesLayout);
        PanelBotonesLayout.setHorizontalGroup(
            PanelBotonesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelBotonesLayout.createSequentialGroup()
                .addContainerGap(43, Short.MAX_VALUE)
                .addGroup(PanelBotonesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(ButtonProveedores, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(ButtonUsuarios, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(ButtonProductos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Icon, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(40, 40, 40))
            .addGroup(PanelBotonesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(ButtonSalir)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        PanelBotonesLayout.setVerticalGroup(
            PanelBotonesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelBotonesLayout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addComponent(Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36)
                .addComponent(ButtonUsuarios)
                .addGap(36, 36, 36)
                .addComponent(ButtonProveedores)
                .addGap(36, 36, 36)
                .addComponent(ButtonProductos)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(ButtonSalir)
                .addContainerGap())
        );

        tabbedPane.setMinimumSize(getPreferredSize());
        tabbedPane.setPreferredSize(new java.awt.Dimension(665, 460));

        jScrollPane1.setPreferredSize(new java.awt.Dimension(665, 415));

        TablaUsuarios.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        TablaUsuarios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Nombre", "Telefono", "Usuario", "Contraseña", "Nivel"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(TablaUsuarios);

        javax.swing.GroupLayout UsuariosPaneLayout = new javax.swing.GroupLayout(UsuariosPane);
        UsuariosPane.setLayout(UsuariosPaneLayout);
        UsuariosPaneLayout.setHorizontalGroup(
            UsuariosPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(UsuariosPaneLayout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        UsuariosPaneLayout.setVerticalGroup(
            UsuariosPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, UsuariosPaneLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39))
        );

        tabbedPane.addTab("tab1", UsuariosPane);

        jScrollPane2.setPreferredSize(new java.awt.Dimension(665, 415));

        TablaProveedores.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        TablaProveedores.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Nombre", "Telefono", "Correo", "Direccion", "RFC"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(TablaProveedores);

        javax.swing.GroupLayout ProveedoresPaneLayout = new javax.swing.GroupLayout(ProveedoresPane);
        ProveedoresPane.setLayout(ProveedoresPaneLayout);
        ProveedoresPaneLayout.setHorizontalGroup(
            ProveedoresPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ProveedoresPaneLayout.createSequentialGroup()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        ProveedoresPaneLayout.setVerticalGroup(
            ProveedoresPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, ProveedoresPaneLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39))
        );

        tabbedPane.addTab("tab2", ProveedoresPane);

        jScrollPane3.setPreferredSize(new java.awt.Dimension(665, 415));

        TablaProductos.setFont(new java.awt.Font("Arial", 0, 15)); // NOI18N
        TablaProductos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Nombre", "Descripcion", "Unidad", "Proveedor"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane3.setViewportView(TablaProductos);

        javax.swing.GroupLayout ProductosPaneLayout = new javax.swing.GroupLayout(ProductosPane);
        ProductosPane.setLayout(ProductosPaneLayout);
        ProductosPaneLayout.setHorizontalGroup(
            ProductosPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ProductosPaneLayout.createSequentialGroup()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        ProductosPaneLayout.setVerticalGroup(
            ProductosPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, ProductosPaneLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39))
        );

        tabbedPane.addTab("tab3", ProductosPane);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(PanelBotones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(BotonNuevo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(ButtonEditar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(BotonBorrar)
                        .addGap(25, 25, 25))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(tabbedPane, javax.swing.GroupLayout.PREFERRED_SIZE, 665, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(15, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PanelBotones, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(tabbedPane, javax.swing.GroupLayout.PREFERRED_SIZE, 472, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ButtonEditar)
                    .addComponent(BotonNuevo)
                    .addComponent(BotonBorrar))
                .addGap(24, 24, 24))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void ButtonUsuariosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ButtonUsuariosMouseClicked
        tabbedPane.setSelectedIndex(0);
    }//GEN-LAST:event_ButtonUsuariosMouseClicked

    private void ButtonProveedoresMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ButtonProveedoresMouseClicked
        tabbedPane.setSelectedIndex(1);
    }//GEN-LAST:event_ButtonProveedoresMouseClicked

    private void ButtonProductosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ButtonProductosMouseClicked
        tabbedPane.setSelectedIndex(2);
    }//GEN-LAST:event_ButtonProductosMouseClicked

    private void ButtonSalirMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ButtonSalirMouseClicked
        this.dispose();
    }//GEN-LAST:event_ButtonSalirMouseClicked

    private void BotonNuevoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BotonNuevoMouseClicked
       int index = tabbedPane.getSelectedIndex();
       
        switch (index) {
            case 0 -> abrirPanelNuevoUsuario();
            case 1 -> abrirPanelNuevoProveedor();
            case 2 -> abrirPanelNuevoProducto();
            default -> JOptionPane.showMessageDialog(this, "Error en el switch de las ventanas");
            
        }
    }//GEN-LAST:event_BotonNuevoMouseClicked

    private void BotonNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonNuevoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BotonNuevoActionPerformed

    private void BotonBorrarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BotonBorrarMouseClicked
        
        int opcion = JOptionPane.showConfirmDialog(this, "El elemento se borrara permanentemente, ¿Quieres continuar?", "Borrar elemento", JOptionPane.YES_NO_OPTION);
        if (opcion == JOptionPane.YES_OPTION) {
            int index = tabbedPane.getSelectedIndex();
            String Nombre = null;
            int row = -1;
            String msg = null;
            switch (index) {
                case 0 -> row = TablaUsuarios.getSelectedRow();
                case 1 -> row = TablaProveedores.getSelectedRow();
                case 2 -> row = TablaProductos.getSelectedRow();
                default -> JOptionPane.showMessageDialog(this, "Error al obtener la fila seleccionada");
            }

            if(row != -1){
                switch (index) {
                    case 0 -> {
                        Nombre = TablaUsuarios.getValueAt(row,0).toString();
                        controller.SuspenderUsuario(Nombre);
                        msg = "Usuario";
                    }
                    case 1 -> {
                        Nombre = TablaProveedores.getValueAt(row,0).toString();
                        controller.SuspenderProveedor(Nombre);
                        msg = "Proveedor";
                    }
                    case 2 -> { 
                        Nombre = TablaProductos.getValueAt(row,0).toString();
                        controller.SuspenderProducto(Nombre);
                        msg = "Producto";
                    }
                    default -> JOptionPane.showMessageDialog(this, "Error al obtener la fila seleccionada");
                }
                if(msg != null){
                    JOptionPane.showMessageDialog(this, msg + " Borrado Con Exito");
                    controller.actualizar();
                }
            }else{
                JOptionPane.showMessageDialog(this, "No hay ningun elemento seleccionado","Error",JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_BotonBorrarMouseClicked

    private void ButtonUsuariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonUsuariosActionPerformed
        
    }//GEN-LAST:event_ButtonUsuariosActionPerformed

    private void ButtonEditarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ButtonEditarMouseClicked
        int index = tabbedPane.getSelectedIndex();
        JTable tablaActual = null;
        String tipo = null;

        switch (index) {
            case 0 -> { tablaActual = TablaUsuarios; tipo = "usuarios"; }
            case 1 -> { tablaActual = TablaProveedores; tipo = "proveedores"; }
            case 2 -> { tablaActual = TablaProductos; tipo = "productos"; }
            default -> {
                JOptionPane.showMessageDialog(ConfigPane.this, "Pestaña no válida");
                return;
            }
        }

        int filaSeleccionada = tablaActual.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(ConfigPane.this, "Selecciona una fila para editar.");
            return;
        }

        int id = Integer.parseInt(tablaActual.getValueAt(filaSeleccionada, 0).toString());

        PanelModificar panel = new PanelModificar(id, tipo);
        panel.setAlwaysOnTop(true);
        panel.setEnabled(true);
        ConfigPane.this.setEnabled(false);

        panel.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                ConfigPane.this.setEnabled(true);
                ConfigPane.this.toFront();
                controller.actualizar();
                ocultarColumnaID(TablaUsuarios, 0);
                ocultarColumnaID(TablaProveedores, 0);
                ocultarColumnaID(TablaProductos, 0);
            }
        });
        panel.setVisible(true);
    }//GEN-LAST:event_ButtonEditarMouseClicked

   
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BotonBorrar;
    private javax.swing.JButton BotonNuevo;
    private javax.swing.JButton ButtonEditar;
    private javax.swing.JButton ButtonProductos;
    private javax.swing.JButton ButtonProveedores;
    private javax.swing.JButton ButtonSalir;
    private javax.swing.JButton ButtonUsuarios;
    private javax.swing.JLabel Icon;
    private javax.swing.JPanel PanelBotones;
    private javax.swing.JPanel ProductosPane;
    private javax.swing.JPanel ProveedoresPane;
    private javax.swing.JTable TablaProductos;
    private javax.swing.JTable TablaProveedores;
    private javax.swing.JTable TablaUsuarios;
    private javax.swing.JPanel UsuariosPane;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTabbedPane tabbedPane;
    // End of variables declaration//GEN-END:variables
}
