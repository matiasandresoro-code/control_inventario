
package com.mycompany.ecommerce.igu;

import com.mycompany.ecommerce.logica.Supermercado;
import com.mycompany.ecommerce.logica.Controladora;
import com.mycompany.ecommerce.logica.Electronico;
import com.mycompany.ecommerce.logica.Producto;
import java.awt.CardLayout;
import java.util.List;
import javax.swing.table.DefaultTableModel;


public class Inventario extends javax.swing.JFrame {
    
    Controladora control = null;
    CardLayout cardLayout = null;
    
    int idProductoSeleccionado = -1;
    
    javax.swing.JPopupMenu menuClickDerecho;
    javax.swing.JMenuItem itemEditar;
    javax.swing.JMenuItem itemEliminar;
    

   
    public Inventario() {
        control = new Controladora();
        initComponents();
        menuClickDerecho = new javax.swing.JPopupMenu();
        itemEditar = new javax.swing.JMenuItem("Editar Producto");
        itemEliminar = new javax.swing.JMenuItem("Eliminar Producto");
        
        menuClickDerecho.add(itemEditar);
        menuClickDerecho.add(itemEliminar);
        itemEliminar.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                if (idProductoSeleccionado != -1) {
                    
                    // 1. Preguntamos si está seguro (devuelve 0 si dice que SÍ, 1 si dice que NO)
                    int confirmacion = javax.swing.JOptionPane.showConfirmDialog(null, 
                            "¿Estás seguro de que deseas eliminar el producto con ID " + idProductoSeleccionado + "?", 
                            "Confirmar Eliminación", 
                            javax.swing.JOptionPane.YES_NO_OPTION,
                            javax.swing.JOptionPane.WARNING_MESSAGE);
                    
                    // Si el usuario hizo clic en "Sí" (YES_OPTION)
                    if (confirmacion == javax.swing.JOptionPane.YES_OPTION) {
                        try {
                            // 2. Llamamos al gerente para que lo borre de la BD
                            control.eliminarProd(idProductoSeleccionado);
                            
                            // 3. Mostramos mensaje de éxito
                            javax.swing.JOptionPane.showMessageDialog(null, "Producto eliminado correctamente.", "Éxito", javax.swing.JOptionPane.INFORMATION_MESSAGE);
                            
                            // 4. Actualizamos SOLO la tabla que el usuario está mirando ahora mismo
                            String seleccionado = (String) cmbSupElecTodo.getSelectedItem();
                            if ("Supermercado".equals(seleccionado)) {
                                cargarTablaSupermercado();
                            } else if ("Electronico".equals(seleccionado)) {
                                cargarTablaElectronico();
                            } else if ("Todo".equals(seleccionado)) {
                                cargarTablaTodo();
                            }
                            
                        } catch (Exception ex) {
                            // Por si falla la base de datos
                            javax.swing.JOptionPane.showMessageDialog(null, "No se pudo eliminar el producto: " + ex.getMessage(), "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
                        }
                    }
                }
            }
        });
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        btnAtras = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        cmbSupElecTodo = new javax.swing.JComboBox<>();
        panelContenedor = new javax.swing.JPanel();
        panelVacio = new javax.swing.JPanel();
        panelSupermercado = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaSupermercado = new javax.swing.JTable();
        panelElectronico = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tablaElectronico = new javax.swing.JTable();
        panelTodo = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tablaTodo = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 2, 24)); // NOI18N
        jLabel1.setText("Inventario");

        btnAtras.setText("ATRAS");
        btnAtras.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAtrasActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addGap(0, 41, Short.MAX_VALUE)
                .addComponent(btnAtras, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addComponent(btnAtras, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 24, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(535, Short.MAX_VALUE)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(215, 215, 215))
            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel2Layout.createSequentialGroup()
                    .addGap(164, 164, 164)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 211, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(137, Short.MAX_VALUE)))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel2Layout.createSequentialGroup()
                    .addGap(9, 9, 9)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(25, Short.MAX_VALUE)))
        );

        jLabel2.setText("Productos:");

        cmbSupElecTodo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-", "Supermercado", "Electronico", "Todo" }));
        cmbSupElecTodo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbSupElecTodoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(56, 56, 56)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmbSupElecTodo, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(cmbSupElecTodo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        panelContenedor.setLayout(new java.awt.CardLayout());

        javax.swing.GroupLayout panelVacioLayout = new javax.swing.GroupLayout(panelVacio);
        panelVacio.setLayout(panelVacioLayout);
        panelVacioLayout.setHorizontalGroup(
            panelVacioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1115, Short.MAX_VALUE)
        );
        panelVacioLayout.setVerticalGroup(
            panelVacioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 351, Short.MAX_VALUE)
        );

        panelContenedor.add(panelVacio, "card2");

        tablaSupermercado.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tablaSupermercado.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                tablaSupermercadoMouseReleased(evt);
            }
        });
        jScrollPane1.setViewportView(tablaSupermercado);

        javax.swing.GroupLayout panelSupermercadoLayout = new javax.swing.GroupLayout(panelSupermercado);
        panelSupermercado.setLayout(panelSupermercadoLayout);
        panelSupermercadoLayout.setHorizontalGroup(
            panelSupermercadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelSupermercadoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 1103, Short.MAX_VALUE)
                .addContainerGap())
        );
        panelSupermercadoLayout.setVerticalGroup(
            panelSupermercadoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelSupermercadoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 336, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(9, Short.MAX_VALUE))
        );

        panelContenedor.add(panelSupermercado, "panelSupermercado");

        tablaElectronico.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tablaElectronico.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                tablaElectronicoMouseReleased(evt);
            }
        });
        jScrollPane2.setViewportView(tablaElectronico);

        javax.swing.GroupLayout panelElectronicoLayout = new javax.swing.GroupLayout(panelElectronico);
        panelElectronico.setLayout(panelElectronicoLayout);
        panelElectronicoLayout.setHorizontalGroup(
            panelElectronicoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelElectronicoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 1103, Short.MAX_VALUE)
                .addContainerGap())
        );
        panelElectronicoLayout.setVerticalGroup(
            panelElectronicoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelElectronicoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 336, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(9, Short.MAX_VALUE))
        );

        panelContenedor.add(panelElectronico, "panelElectronico");

        tablaTodo.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tablaTodo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                tablaTodoMouseReleased(evt);
            }
        });
        jScrollPane3.setViewportView(tablaTodo);

        javax.swing.GroupLayout panelTodoLayout = new javax.swing.GroupLayout(panelTodo);
        panelTodo.setLayout(panelTodoLayout);
        panelTodoLayout.setHorizontalGroup(
            panelTodoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTodoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 1103, Short.MAX_VALUE)
                .addContainerGap())
        );
        panelTodoLayout.setVerticalGroup(
            panelTodoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelTodoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 336, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(9, Short.MAX_VALUE))
        );

        panelContenedor.add(panelTodo, "panelTodo");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(239, 239, 239)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(panelContenedor, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(panelContenedor, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    
    private void mostrarMenuClicDerecho(java.awt.event.MouseEvent evt, javax.swing.JTable tabla) {
        // Verificamos si el clic fue el derecho (PopupTrigger o botón derecho)
        if (evt.isPopupTrigger() || javax.swing.SwingUtilities.isRightMouseButton(evt)) {
            
            // Averiguamos qué fila está en las coordenadas (X, Y) del mouse
            int fila = tabla.rowAtPoint(evt.getPoint());
            
            // Si la fila es válida, la seleccionamos a la fuerza
            if (fila >= 0 && fila < tabla.getRowCount()) {
                tabla.setRowSelectionInterval(fila, fila);
                
                // Guardamois el id del producto que acabamos de tocar
                idProductoSeleccionado = Integer.parseInt(String.valueOf(tabla.getValueAt(tabla.getSelectedRow(), 0)));
                // ¡Mostramos el menú justo donde está el cursor!
                menuClickDerecho.show(evt.getComponent(), evt.getX(), evt.getY());
            }
        }
    }
    
    
    private void cmbSupElecTodoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbSupElecTodoActionPerformed
        
        cardLayout = (CardLayout) panelContenedor.getLayout();
        String seleccionado = (String) cmbSupElecTodo.getSelectedItem();
        
        if ("Supermercado".equals(seleccionado)){
            
            cardLayout.show(panelContenedor, "panelSupermercado");
            cargarTablaSupermercado();
        }else if("Electronico".equals(seleccionado)){
            cardLayout.show(panelContenedor, "panelElectronico");
            cargarTablaElectronico();
        }else if("Todo".equals(seleccionado)){
            cardLayout.show(panelContenedor, "panelTodo");
            cargarTablaTodo();
        }
    }//GEN-LAST:event_cmbSupElecTodoActionPerformed

    private void btnAtrasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAtrasActionPerformed
        this.setVisible(false);
    }//GEN-LAST:event_btnAtrasActionPerformed

    private void tablaSupermercadoMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaSupermercadoMouseReleased
        mostrarMenuClicDerecho(evt, tablaSupermercado);
    }//GEN-LAST:event_tablaSupermercadoMouseReleased

    private void tablaElectronicoMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaElectronicoMouseReleased
        mostrarMenuClicDerecho(evt, tablaElectronico);
    }//GEN-LAST:event_tablaElectronicoMouseReleased

    private void tablaTodoMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablaTodoMouseReleased
        mostrarMenuClicDerecho(evt, tablaTodo);
    }//GEN-LAST:event_tablaTodoMouseReleased

   
    public void cargarTablaSupermercado() {
        // Definir el modelo que queres que tenga la tabla
        DefaultTableModel modeloTabla = new DefaultTableModel(){
               
            // Definimos que la tabla NO SEA EDITABLE
            @Override
            public boolean isCellEditable(int row, int column){
                return false;
            }
        };
        
        // establecemos los nombres de las columnas
        String titulo[] = {"ID", "Tipo", "Nombre", "Precio", "Stock"};
        modeloTabla.setColumnIdentifiers(titulo);
        
        //carga de los datos desde la base de datos
        List<Supermercado> listaSupermercado = control.traerListaProductosSupermercado();
        
        // recorrer la lista y mostrar cada uno de los elementos
        if (listaSupermercado != null){
            for (Supermercado sup : listaSupermercado){
                Object[] objeto = {sup.getId(), sup.getTipo(), sup.getNombre(), sup.getPrecio(), sup.getStock()};
                
                modeloTabla.addRow(objeto);
                
            }
        }
        
        tablaSupermercado.setModel(modeloTabla);
        }
    
    public void cargarTablaElectronico() {
        // Definir el modelo que queres que tenga la tabla
        DefaultTableModel modeloTabla = new DefaultTableModel(){
               
            // Definimos que la tabla NO SEA EDITABLE
            @Override
            public boolean isCellEditable(int row, int column){
                return false;
            }
        };
        
        // establecemos los nombres de las columnas
        String titulo[] = {"ID", "Tipo","Marca", "Nombre", "Precio", "Stock"};
        modeloTabla.setColumnIdentifiers(titulo);
        
        //carga de los datos desde la base de datos
        List<Electronico> listaElectronico = control.traerListaProductosElectronicos();
        // recorrer la lista y mostrar cada uno de los elementos
        if (listaElectronico != null){
            for (Electronico elec    : listaElectronico){
                Object[] objeto = {elec.getId(), elec.getTipo(), elec.getMarca(), elec.getNombre(), elec.getPrecio(), elec.getStock()};
                
                modeloTabla.addRow(objeto);
                
            }
        }
        
        tablaElectronico.setModel(modeloTabla);
        }
    
    public void cargarTablaTodo() {
        // Definir el modelo que queres que tenga la tabla
        DefaultTableModel modeloTabla = new DefaultTableModel(){
               
            // Definimos que la tabla NO SEA EDITABLE
            @Override
            public boolean isCellEditable(int row, int column){
                return false;
            }
        };
        
        // establecemos los nombres de las columnas
        String titulo[] = {"ID", "Nombre", "Precio", "Stock", "Descripcion"};
        modeloTabla.setColumnIdentifiers(titulo);
        
        //carga de los datos desde la base de datos
        List<Producto> listaProducto = control.traerListaProductos();
        
        
        // recorrer la lista y mostrar cada uno de los elementos
        if (listaProducto != null){
            for (Producto prod    : listaProducto){
                Object[] objeto = {prod.getId(), prod.getNombre(), prod.getPrecio(), prod.getStock(), prod.getDescription()};
                
                modeloTabla.addRow(objeto);
                
            }
            
            
        }
        
        tablaTodo.setModel(modeloTabla);
        }
        
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAtras;
    private javax.swing.JComboBox<String> cmbSupElecTodo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JPanel panelContenedor;
    private javax.swing.JPanel panelElectronico;
    private javax.swing.JPanel panelSupermercado;
    private javax.swing.JPanel panelTodo;
    private javax.swing.JPanel panelVacio;
    private javax.swing.JTable tablaElectronico;
    private javax.swing.JTable tablaSupermercado;
    private javax.swing.JTable tablaTodo;
    // End of variables declaration//GEN-END:variables
}
