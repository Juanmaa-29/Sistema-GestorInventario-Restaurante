
package proyectopoo.vistas;

import java.awt.HeadlessException;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import proyectopoo.controladores.RecibirProductosController;
import proyectopoo.modelos.DetalleRecepcion;
import proyectopoo.modelos.Producto;
import proyectopoo.modelos.Proveedor;
import proyectopoo.utilidades.Imagenes;


public class PanelRecibirProductos extends javax.swing.JFrame {
    
    Imagenes img = new Imagenes();
    private RecibirProductosController controller;
    
    public PanelRecibirProductos() {
        controller = new RecibirProductosController();
        initComponents();
        OcultarId();
        img.escalaImagenEnLabel(Icon);
                
        CBoxProveedor.setModel(controller.getProveedoresComboBoxModel());
        CBoxPago.setModel(controller.getTiposPagoComboBoxModel());
        
        DefaultTableModel model = (DefaultTableModel) tablaRecepcion.getModel();
        model.setRowCount(0);
            
        controller.limpiarRecepcionTemporal(this);
        
        visibilidad(false);
        
        
    }
    
    private void OcultarId(){
        tablaRecepcion.getColumnModel().getColumn(0).setMinWidth(0);
        tablaRecepcion.getColumnModel().getColumn(0).setMaxWidth(0);
        tablaRecepcion.getColumnModel().getColumn(0).setWidth(0);
    }
    private void visibilidad(boolean x){
        BoxProducto.setEnabled(x);
        BoxCantidad.setEnabled(x);
        BoxPrecio.setEnabled(x);
        ButtonAñadir.setEnabled(x);
        ButtonBorrar.setEnabled(x);
        tablaRecepcion.setEnabled(x);
        CBoxProveedor.setEnabled(!x);
        CBoxPago.setEnabled(!x);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaRecepcion = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        BoxPrecio = new javax.swing.JTextField();
        BoxProducto = new javax.swing.JComboBox<>();
        CBoxProveedor = new javax.swing.JComboBox<>();
        CBoxPago = new javax.swing.JComboBox<>();
        ButtonAñadir = new javax.swing.JButton();
        ButtonSave = new javax.swing.JButton();
        ButtonCancel = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        Icon = new javax.swing.JLabel();
        ButtonBorrar = new javax.swing.JButton();
        ButtonSig = new javax.swing.JButton();
        ButtonCambiar = new javax.swing.JButton();
        BoxCantidad = new javax.swing.JSpinner();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Recibir Productos");
        setSize(new java.awt.Dimension(255, 370));

        jLabel1.setText("Producto");

        jLabel2.setText("Cantidad");

        jLabel3.setText("Precio");

        tablaRecepcion.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Id", "Producto", "Cantidad", "Precio"
            }
        ));
        jScrollPane1.setViewportView(tablaRecepcion);

        jLabel4.setText("proveedor");

        jLabel5.setText("Tipo de pago");

        BoxProducto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BoxProductoActionPerformed(evt);
            }
        });

        CBoxPago.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CBoxPagoActionPerformed(evt);
            }
        });

        ButtonAñadir.setText("Añadir");
        ButtonAñadir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonAñadirActionPerformed(evt);
            }
        });

        ButtonSave.setText("Guardar");
        ButtonSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonSaveActionPerformed(evt);
            }
        });

        ButtonCancel.setText("Cancelar");
        ButtonCancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonCancelActionPerformed(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        jLabel6.setText("RECEPCIÓN DE PRODUCTOS");

        ButtonBorrar.setText("Borrar");
        ButtonBorrar.setPreferredSize(new java.awt.Dimension(76, 23));
        ButtonBorrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonBorrarActionPerformed(evt);
            }
        });

        ButtonSig.setText("Siguiente");
        ButtonSig.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ButtonSigMouseClicked(evt);
            }
        });
        ButtonSig.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonSigActionPerformed(evt);
            }
        });

        ButtonCambiar.setText("Cambiar");
        ButtonCambiar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ButtonCambiarMouseClicked(evt);
            }
        });
        ButtonCambiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonCambiarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel1)
                                    .addComponent(jLabel2))
                                .addGap(28, 28, 28)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(BoxProducto, 0, 165, Short.MAX_VALUE)
                                    .addComponent(BoxPrecio, javax.swing.GroupLayout.DEFAULT_SIZE, 165, Short.MAX_VALUE)
                                    .addComponent(BoxCantidad))
                                .addGap(49, 49, 49))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(ButtonAñadir)
                                .addGap(100, 100, 100)))
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 255, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(59, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel4))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(CBoxProveedor, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(CBoxPago, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(ButtonSig, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(27, 27, 27)
                                .addComponent(ButtonCambiar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 123, Short.MAX_VALUE)
                        .addComponent(Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(143, 143, 143))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel6)
                .addGap(106, 106, 106))
            .addGroup(layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addComponent(ButtonSave, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(ButtonCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(ButtonBorrar, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(133, 133, 133))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(8, 8, 8)
                        .addComponent(Icon, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(CBoxProveedor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(CBoxPago, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(ButtonCambiar)
                            .addComponent(ButtonSig))))
                .addGap(18, 18, 18)
                .addComponent(jLabel6)
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 275, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(BoxProducto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(26, 26, 26)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(BoxCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(27, 27, 27)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(BoxPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3))
                        .addGap(18, 18, 18)
                        .addComponent(ButtonAñadir)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(ButtonBorrar, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ButtonCancel)
                    .addComponent(ButtonSave))
                .addGap(20, 20, 20))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents
       

   


    private void BoxProductoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BoxProductoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BoxProductoActionPerformed

    private void CBoxPagoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CBoxPagoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CBoxPagoActionPerformed

    private void ButtonAñadirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonAñadirActionPerformed
        
        try {
            String nombreProducto = BoxProducto.getSelectedItem() != null ? BoxProducto.getSelectedItem().toString() : "";
            String cantText = BoxCantidad.getValue().toString();
            String precioText = BoxPrecio.getText();

            if (nombreProducto.isEmpty() || cantText.isEmpty() || precioText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Todos los campos (Producto, Cantidad, Precio) deben estar llenos.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int cantidad;
            try {
                cantidad = Integer.parseInt(cantText);
                if (cantidad <= 0) {
                    JOptionPane.showMessageDialog(PanelRecibirProductos.this, "Cantidad debe ser un entero mayor que cero.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Cantidad debe ser un número entero válido.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            double precio;
            try {
                precio = Double.parseDouble(precioText);
                if (precio <= 0) {
                    JOptionPane.showMessageDialog(this, "Precio debe ser un número decimal mayor que cero.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Precio debe ser un número decimal válido.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Producto productoSeleccionado = (Producto) BoxProducto.getSelectedItem();
            if (productoSeleccionado == null) {
                JOptionPane.showMessageDialog(this, "Producto no seleccionado.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            int productoId = productoSeleccionado.getId();
            
            DetalleRecepcion detalle = new DetalleRecepcion(productoId, nombreProducto, cantidad, precio);

            if (controller.anadirProductoARecepcion(detalle,this)) {
                DefaultTableModel model = (DefaultTableModel) tablaRecepcion.getModel();
                model.insertRow(0, new Object[]{detalle.getProductoId(), detalle.getNombreProducto(), detalle.getCantidad(), detalle.getPrecioUnitario()});
                BoxCantidad.setValue(0);
                BoxPrecio.setText("");
            }

        } catch (ClassCastException ex) {
            JOptionPane.showMessageDialog(this, "Error al obtener el producto seleccionado. Asegúrate de que JComboBox esté usando objetos Producto.", "Error Interno", JOptionPane.ERROR_MESSAGE);
        } catch (HeadlessException ex) {
            JOptionPane.showMessageDialog(this, "Ocurrió un error inesperado al añadir el producto: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        
    }//GEN-LAST:event_ButtonAñadirActionPerformed

    private void ButtonCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonCancelActionPerformed
        controller.limpiarRecepcionTemporal(this);
        this.dispose();
    }//GEN-LAST:event_ButtonCancelActionPerformed

    private void ButtonSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonSaveActionPerformed

       DefaultTableModel modelo = (DefaultTableModel) tablaRecepcion.getModel();
        if (modelo.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "No hay productos en la tabla para registrar.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Proveedor proveedorSeleccionado = (Proveedor) CBoxProveedor.getSelectedItem();
        if (proveedorSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "Selecciona un proveedor.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        int proveedorId = proveedorSeleccionado.getId();

        String tipoPago = CBoxPago.getSelectedItem().toString();

        int usuarioId = 1; 

        if (controller.guardarRecepcionFinal(usuarioId, proveedorId, tipoPago, this)) {
            modelo.setRowCount(0); 
            JOptionPane.showMessageDialog(this, "Ticket de recepción registrado correctamente y stock actualizado.");
            this.dispose();
        }
        
    }//GEN-LAST:event_ButtonSaveActionPerformed

    private void ButtonBorrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonBorrarActionPerformed
        DefaultTableModel modelo = (DefaultTableModel) tablaRecepcion.getModel();
        int filaSeleccionada = tablaRecepcion.getSelectedRow();
        if (filaSeleccionada >= 0) {
            int productoId = Integer.parseInt(modelo.getValueAt(filaSeleccionada, 0).toString());
            try {
                boolean eliminado = controller.eliminarDetalleRecepcionPorId(productoId);

                if (eliminado) {
                    modelo.removeRow(filaSeleccionada);
                }       
                
            } catch (SQLException ex) {
                Logger.getLogger(PanelRecibirProductos.class.getName()).log(Level.SEVERE, null, ex);
            }
            
        } else {
            JOptionPane.showMessageDialog(this, "Selecciona una fila para borrar.", "Advertencia", JOptionPane.WARNING_MESSAGE);
        }

    }//GEN-LAST:event_ButtonBorrarActionPerformed

    private void ButtonSigActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonSigActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ButtonSigActionPerformed

    private void ButtonSigMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ButtonSigMouseClicked
        Proveedor proveedorSeleccionado = (Proveedor) CBoxProveedor.getSelectedItem();
        int proveedorId = proveedorSeleccionado.getId();
        BoxProducto.setModel(controller.getProductosComboBoxModel(proveedorId));
        visibilidad(true);
        
    }//GEN-LAST:event_ButtonSigMouseClicked

    private void ButtonCambiarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ButtonCambiarMouseClicked
        DefaultTableModel modelo = (DefaultTableModel) tablaRecepcion.getModel();
        if(modelo.getRowCount()==0){
            visibilidad(false);
            BoxCantidad.setValue(0);
            BoxPrecio.setText("");
        }else{
            JOptionPane.showMessageDialog(this, "La tabla debe de estar vacia para realizar algun cambio");
        }
        
    }//GEN-LAST:event_ButtonCambiarMouseClicked

    private void ButtonCambiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ButtonCambiarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ButtonCambiarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JSpinner BoxCantidad;
    private javax.swing.JTextField BoxPrecio;
    private javax.swing.JComboBox<proyectopoo.modelos.Producto> BoxProducto;
    private javax.swing.JButton ButtonAñadir;
    private javax.swing.JButton ButtonBorrar;
    private javax.swing.JButton ButtonCambiar;
    private javax.swing.JButton ButtonCancel;
    private javax.swing.JButton ButtonSave;
    private javax.swing.JButton ButtonSig;
    private javax.swing.JComboBox<String> CBoxPago;
    private javax.swing.JComboBox<proyectopoo.modelos.Proveedor> CBoxProveedor;
    private javax.swing.JLabel Icon;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tablaRecepcion;
    // End of variables declaration//GEN-END:variables
}
