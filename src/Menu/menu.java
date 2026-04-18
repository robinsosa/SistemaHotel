package Menu;
import Conexion.Conexion;
import Login.login;
import java.awt.Image;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
public class menu extends javax.swing.JFrame {
    public menu() {
        initComponents();
        this.setLocationRelativeTo(this);
        setImageLabel(jLabel2, "src/imagenes/registroIcon.png");
        jPanel2.setComponentZOrder(jLabel2, 0);
        jPanel2.repaint();
        cargarTabla(); 
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenuItem1 = new javax.swing.JMenuItem();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jtabladedatos = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jmenu = new javax.swing.JMenuBar();
        jmenuinicio = new javax.swing.JMenu();
        jmenucerrar = new javax.swing.JMenuItem();
        jmenuclientes = new javax.swing.JMenu();
        jmenuevocliente = new javax.swing.JMenuItem();
        jmenuEditarCli = new javax.swing.JMenuItem();
        jmenuEliminarCli = new javax.swing.JMenuItem();
        jmenuhabitacion = new javax.swing.JMenu();
        jmenuevahabitacion = new javax.swing.JMenuItem();
        jmenuEditarHab = new javax.swing.JMenuItem();
        jmenureserva = new javax.swing.JMenu();
        jmenuevareserva = new javax.swing.JMenuItem();
        jmenuEditarRes = new javax.swing.JMenuItem();
        jmenupagos = new javax.swing.JMenu();
        jmenuevopago = new javax.swing.JMenuItem();
        jmenuEditarPag = new javax.swing.JMenuItem();

        jMenuItem1.setText("jMenuItem1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(246, 13, 13)));

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "CLIENTES REGISTRADOS", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI Black", 2, 14), new java.awt.Color(51, 204, 0))); // NOI18N

        jtabladedatos.setBackground(new java.awt.Color(204, 204, 255));
        jtabladedatos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Nombre", "Piso", "Habitacion", "Monto", "Dias"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.Integer.class, java.lang.Integer.class, java.lang.Double.class, java.lang.Integer.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jtabladedatos);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1))
                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 226, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jmenu.setBackground(new java.awt.Color(204, 204, 255));

        jmenuinicio.setText("INICIO");
        jmenuinicio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jmenuinicioActionPerformed(evt);
            }
        });

        jmenucerrar.setText("Cerrar");
        jmenucerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jmenucerrarActionPerformed(evt);
            }
        });
        jmenuinicio.add(jmenucerrar);

        jmenu.add(jmenuinicio);

        jmenuclientes.setText("CLIENTES");
        jmenuclientes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jmenuclientesActionPerformed(evt);
            }
        });

        jmenuevocliente.setText("Nuevo");
        jmenuevocliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jmenuevoclienteActionPerformed(evt);
            }
        });
        jmenuclientes.add(jmenuevocliente);

        jmenuEditarCli.setText("Editar");
        jmenuEditarCli.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jmenuEditarCliActionPerformed(evt);
            }
        });
        jmenuclientes.add(jmenuEditarCli);

        jmenuEliminarCli.setText("Eliminar");
        jmenuEliminarCli.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jmenuEliminarCliActionPerformed(evt);
            }
        });
        jmenuclientes.add(jmenuEliminarCli);

        jmenu.add(jmenuclientes);

        jmenuhabitacion.setText("HABITACION");
        jmenuhabitacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jmenuhabitacionActionPerformed(evt);
            }
        });

        jmenuevahabitacion.setText("Nuevo");
        jmenuevahabitacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jmenuevahabitacionActionPerformed(evt);
            }
        });
        jmenuhabitacion.add(jmenuevahabitacion);

        jmenuEditarHab.setText("Editar");
        jmenuEditarHab.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jmenuEditarHabActionPerformed(evt);
            }
        });
        jmenuhabitacion.add(jmenuEditarHab);

        jmenu.add(jmenuhabitacion);

        jmenureserva.setText("RESERVA");
        jmenureserva.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jmenureservaActionPerformed(evt);
            }
        });

        jmenuevareserva.setText("Nuevo");
        jmenuevareserva.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jmenuevareservaActionPerformed(evt);
            }
        });
        jmenureserva.add(jmenuevareserva);

        jmenuEditarRes.setText("Editar");
        jmenuEditarRes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jmenuEditarResActionPerformed(evt);
            }
        });
        jmenureserva.add(jmenuEditarRes);

        jmenu.add(jmenureserva);

        jmenupagos.setText("PAGOS");
        jmenupagos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jmenupagosActionPerformed(evt);
            }
        });

        jmenuevopago.setText("Nuevo");
        jmenuevopago.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jmenuevopagoActionPerformed(evt);
            }
        });
        jmenupagos.add(jmenuevopago);

        jmenuEditarPag.setText("Editar");
        jmenuEditarPag.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jmenuEditarPagActionPerformed(evt);
            }
        });
        jmenupagos.add(jmenuEditarPag);

        jmenu.add(jmenupagos);

        setJMenuBar(jmenu);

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

    private void jmenucerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jmenucerrarActionPerformed
        // TODO add your handling code here:
        login.idUsuarioActual = 0;
        login.rolUsuario      = "";
        login.nombreUsuario   = "";
        login lo = new login();
        lo.setVisible(true);
        this.dispose();
        
    }//GEN-LAST:event_jmenucerrarActionPerformed

    private void jmenuclientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jmenuclientesActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jmenuclientesActionPerformed

    private void jmenuhabitacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jmenuhabitacionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jmenuhabitacionActionPerformed

    private void jmenureservaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jmenureservaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jmenureservaActionPerformed

    private void jmenupagosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jmenupagosActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jmenupagosActionPerformed

    private void jmenuinicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jmenuinicioActionPerformed
        // TODO add your handling code here:
        cargarTabla();
    }//GEN-LAST:event_jmenuinicioActionPerformed

    private void jmenuevoclienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jmenuevoclienteActionPerformed
        // TODO add your handling code here:
        clientes cli = new clientes();
        cli.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jmenuevoclienteActionPerformed

    private void jmenuevahabitacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jmenuevahabitacionActionPerformed
        // TODO add your handling code here:
        Habitacion hab = new Habitacion();
        hab.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jmenuevahabitacionActionPerformed

    private void jmenuevareservaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jmenuevareservaActionPerformed
        // TODO add your handling code here:
        Reserva res = new Reserva();
        res.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jmenuevareservaActionPerformed

    private void jmenuevopagoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jmenuevopagoActionPerformed
        // TODO add your handling code here:
        Pago pag = new Pago();
        pag.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jmenuevopagoActionPerformed

    private void jmenuEditarCliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jmenuEditarCliActionPerformed
        // TODO add your handling code here:
        int fila = jtabladedatos.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(null, "Selecciona un cliente de la tabla");
            return;
        }
        int idCliente = (int) jtabladedatos.getValueAt(fila, 0);
        clientes cli = new clientes(idCliente);
        cli.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jmenuEditarCliActionPerformed

    private void jmenuEditarPagActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jmenuEditarPagActionPerformed
        // TODO add your handling code here:
        int fila = jtabladedatos.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(null, "Selecciona un cliente de la tabla");
            return;
        }
        int idCliente = (int) jtabladedatos.getValueAt(fila, 0);
        Pago editP = new Pago(idCliente);
        editP.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jmenuEditarPagActionPerformed

    private void jmenuEditarResActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jmenuEditarResActionPerformed
        // TODO add your handling code here:
        int fila = jtabladedatos.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(null, "Selecciona un cliente de la tabla");
            return;
        }
        int idCliente = (int) jtabladedatos.getValueAt(fila, 0);
        Reserva editR = new Reserva(idCliente);
        editR.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jmenuEditarResActionPerformed

    private void jmenuEditarHabActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jmenuEditarHabActionPerformed
        // TODO add your handling code here:
        int fila = jtabladedatos.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(null, "Selecciona un cliente de la tabla");
            return;
        }
        int idCliente = (int) jtabladedatos.getValueAt(fila, 0);
        Habitacion editH = new Habitacion(idCliente);
        editH.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jmenuEditarHabActionPerformed

    private void jmenuEliminarCliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jmenuEliminarCliActionPerformed
        // TODO add your handling code here:
        int fila = jtabladedatos.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(null, "Selecciona un cliente de la tabla");
            return;
        }
        int idCliente    = (int) jtabladedatos.getValueAt(fila, 0);
        String nombre    = (String) jtabladedatos.getValueAt(fila, 1);

        int confirm = JOptionPane.showConfirmDialog(null,
            "¿Eliminar a " + nombre + " y todos sus datos?\n" +
            "Se eliminarán sus reservas y pagos también.",
            "Confirmar eliminación",
            JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            eliminarCliente(idCliente);
    }
    }//GEN-LAST:event_jmenuEliminarCliActionPerformed
    
    private void eliminarCliente(int idCliente) {
        try {
            Connection con = Conexion.conectar();

            // Obtener reservas del cliente
            String sqlRes = "SELECT id, id_habitacion FROM reservas WHERE id_cliente = ?";
            PreparedStatement psRes = con.prepareStatement(sqlRes);
            psRes.setInt(1, idCliente);
            ResultSet rsRes = psRes.executeQuery();

            while (rsRes.next()) {
                int idReserva    = rsRes.getInt("id");
                int idHabitacion = rsRes.getInt("id_habitacion");

                // Eliminar pagos
                PreparedStatement psPago = con.prepareStatement(
                    "DELETE FROM pagos WHERE id_reserva = ?");
                psPago.setInt(1, idReserva);
                psPago.executeUpdate();

                // Liberar habitación
                PreparedStatement psHab = con.prepareStatement(
                    "UPDATE habitaciones SET estado = 'disponible' WHERE id = ?");
                psHab.setInt(1, idHabitacion);
                psHab.executeUpdate();
            }

            // Eliminar reservas
            PreparedStatement psDelRes = con.prepareStatement(
                "DELETE FROM reservas WHERE id_cliente = ?");
            psDelRes.setInt(1, idCliente);
            psDelRes.executeUpdate();

            // Eliminar cliente
            PreparedStatement psDelCli = con.prepareStatement(
                "DELETE FROM clientes WHERE id = ?");
            psDelCli.setInt(1, idCliente);
            psDelCli.executeUpdate();

            con.close();
            JOptionPane.showMessageDialog(null, "Cliente eliminado correctamente ✅");
            cargarTabla();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }
    
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
   
        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new menu().setVisible(true);
            }
        });
    }
    private void setImageLabel(JLabel labelName, String root ){
        ImageIcon imagen = new ImageIcon(root);
          Icon icon = new ImageIcon(
            imagen.getImage().getScaledInstance(labelName.getWidth(), labelName.getHeight(), Image.SCALE_DEFAULT));
          labelName.setIcon(icon);
          this.repaint();
    }
    
    private void cargarTabla() {
        try {
            Connection con = Conexion.conectar();

            String sql;
            PreparedStatement ps;

            // Admin ve TODOS, recepcionista ve solo los suyos
            if (login.rolUsuario.equals("admin") || login.rolUsuario.equals("gerente")) {
                sql =
                    "SELECT c.id, c.nombre, h.piso, h.numero, p.monto, " +
                    "DATEDIFF(r.fecha_salida, r.fecha_ingreso) AS dias " +
                    "FROM clientes c " +
                    "JOIN reservas r ON r.id_cliente = c.id " +
                    "JOIN habitaciones h ON h.id = r.id_habitacion " +
                    "JOIN pagos p ON p.id_reserva = r.id " +
                    "ORDER BY c.id DESC";
                ps = con.prepareStatement(sql);
            } else {
                // Recepcionista solo ve sus clientes
                sql =
                    "SELECT c.id, c.nombre, h.piso, h.numero, p.monto, " +
                    "DATEDIFF(r.fecha_salida, r.fecha_ingreso) AS dias " +
                    "FROM clientes c " +
                    "JOIN reservas r ON r.id_cliente = c.id " +
                    "JOIN habitaciones h ON h.id = r.id_habitacion " +
                    "JOIN pagos p ON p.id_reserva = r.id " +
                    "WHERE c.id_usuario = ? " +
                    "ORDER BY c.id DESC";
                ps = con.prepareStatement(sql);
                ps.setInt(1, login.idUsuarioActual);
            }

            ResultSet rs = ps.executeQuery();
            DefaultTableModel modelo = (DefaultTableModel) jtabladedatos.getModel();
            modelo.setRowCount(0); // limpiar tabla

            while (rs.next()) {
                modelo.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getInt("piso"),
                    rs.getInt("numero"),
                    rs.getDouble("monto"),
                    rs.getInt("dias")
                });
            }
            con.close();

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error al cargar datos: " + e.getMessage());
            }
        }

    
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel2;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JMenuBar jmenu;
    private javax.swing.JMenuItem jmenuEditarCli;
    private javax.swing.JMenuItem jmenuEditarHab;
    private javax.swing.JMenuItem jmenuEditarPag;
    private javax.swing.JMenuItem jmenuEditarRes;
    private javax.swing.JMenuItem jmenuEliminarCli;
    private javax.swing.JMenuItem jmenucerrar;
    private javax.swing.JMenu jmenuclientes;
    private javax.swing.JMenuItem jmenuevahabitacion;
    private javax.swing.JMenuItem jmenuevareserva;
    private javax.swing.JMenuItem jmenuevocliente;
    private javax.swing.JMenuItem jmenuevopago;
    private javax.swing.JMenu jmenuhabitacion;
    private javax.swing.JMenu jmenuinicio;
    private javax.swing.JMenu jmenupagos;
    private javax.swing.JMenu jmenureserva;
    private javax.swing.JTable jtabladedatos;
    // End of variables declaration//GEN-END:variables
}
