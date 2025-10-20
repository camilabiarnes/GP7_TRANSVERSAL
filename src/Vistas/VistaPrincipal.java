

package Vistas;

public class VistaPrincipal extends javax.swing.JFrame {

    public VistaPrincipal() {
     
    initComponents();
    
    setSize(1200, 700);
    setLocationRelativeTo(null);
    setContentPane(jDesktopPane1);
    setTitle("Sistema de Gestión  ULP");
    
   
    }
   

 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jDesktopPane1 = new javax.swing.JDesktopPane();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenuItem2 = new javax.swing.JMenuItem();
        jMenuItem1 = new javax.swing.JMenuItem();
        jMenuItemInscripciones = new javax.swing.JMenuItem();
        jMenuItemCargaNotas = new javax.swing.JMenuItem();
        jMenuItemListarInscripciones = new javax.swing.JMenuItem();
        jMenuItemAlumnosPorMateria = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();
        jMenuItem3 = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout jDesktopPane1Layout = new javax.swing.GroupLayout(jDesktopPane1);
        jDesktopPane1.setLayout(jDesktopPane1Layout);
        jDesktopPane1Layout.setHorizontalGroup(
            jDesktopPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1032, Short.MAX_VALUE)
        );
        jDesktopPane1Layout.setVerticalGroup(
            jDesktopPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 646, Short.MAX_VALUE)
        );

        jMenu1.setText("Gestion");
        jMenu1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenu1ActionPerformed(evt);
            }
        });

        jMenuItem2.setText("Alumnos");
        jMenuItem2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem2ActionPerformed(evt);
            }
        });
        jMenu1.add(jMenuItem2);

        jMenuItem1.setText("Materias");
        jMenuItem1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem1ActionPerformed(evt);
            }
        });
        jMenu1.add(jMenuItem1);

        jMenuItemInscripciones.setText("Inscripciones");
        jMenuItemInscripciones.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemInscripcionesActionPerformed(evt);
            }
        });
        jMenu1.add(jMenuItemInscripciones);

        jMenuItemCargaNotas.setText("Cargar Notas");
        jMenuItemCargaNotas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemCargaNotasActionPerformed(evt);
            }
        });
        jMenu1.add(jMenuItemCargaNotas);

        jMenuItemListarInscripciones.setText("Listar Inscripciones");
        jMenuItemListarInscripciones.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemListarInscripcionesActionPerformed(evt);
            }
        });
        jMenu1.add(jMenuItemListarInscripciones);

        jMenuItemAlumnosPorMateria.setText("Alumnos por Materia");
        jMenuItemAlumnosPorMateria.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemAlumnosPorMateriaActionPerformed(evt);
            }
        });
        jMenu1.add(jMenuItemAlumnosPorMateria);

        jMenuBar1.add(jMenu1);
        jMenu1.getAccessibleContext().setAccessibleDescription("");

        jMenu2.setText("Salir");

        jMenuItem3.setText("Cerrar Aplicacion");
        jMenuItem3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem3ActionPerformed(evt);
            }
        });
        jMenu2.add(jMenuItem3);

        jMenuBar1.add(jMenu2);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jDesktopPane1)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jDesktopPane1)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

   
    private void jMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem1ActionPerformed
       
        
            VistaMateria vistaMateria = new VistaMateria();
        jDesktopPane1.add(vistaMateria);
        jDesktopPane1.moveToFront(vistaMateria);
        vistaMateria.setVisible(true);
    }//GEN-LAST:event_jMenuItem1ActionPerformed

    private void jMenuItem3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem3ActionPerformed
     
        
          System.exit(0);
    }//GEN-LAST:event_jMenuItem3ActionPerformed

    private void jMenu1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenu1ActionPerformed

        
      
    }//GEN-LAST:event_jMenu1ActionPerformed

    private void jMenuItem2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem2ActionPerformed

           VistaAlumno vistaAlumno = new VistaAlumno();
        jDesktopPane1.add(vistaAlumno);
        jDesktopPane1.moveToFront(vistaAlumno);
        vistaAlumno.setVisible(true);
        
    }//GEN-LAST:event_jMenuItem2ActionPerformed

    private void jMenuItemInscripcionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemInscripcionesActionPerformed
      VistaInscripcion vistaInscripcion = new VistaInscripcion();
    jDesktopPane1.add(vistaInscripcion);
    jDesktopPane1.moveToFront(vistaInscripcion);
    vistaInscripcion.setVisible(true);
    }//GEN-LAST:event_jMenuItemInscripcionesActionPerformed

    private void jMenuItemCargaNotasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemCargaNotasActionPerformed
      VistaCargaNotas vistaCargaNotas = new VistaCargaNotas();
    jDesktopPane1.add(vistaCargaNotas);
    jDesktopPane1.moveToFront(vistaCargaNotas);
    vistaCargaNotas.setVisible(true);
    }//GEN-LAST:event_jMenuItemCargaNotasActionPerformed

    private void jMenuItemListarInscripcionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemListarInscripcionesActionPerformed
      VistaListarInscripciones vistaListarInscripciones = new VistaListarInscripciones();
    jDesktopPane1.add(vistaListarInscripciones);
    jDesktopPane1.moveToFront(vistaListarInscripciones);
    vistaListarInscripciones.setVisible(true);
    }//GEN-LAST:event_jMenuItemListarInscripcionesActionPerformed

    private void jMenuItemAlumnosPorMateriaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemAlumnosPorMateriaActionPerformed
 
    VistaAlumnosPorMateria vistaAlumnosPorMateria = new VistaAlumnosPorMateria();
    jDesktopPane1.add(vistaAlumnosPorMateria);
    jDesktopPane1.moveToFront(vistaAlumnosPorMateria);
    vistaAlumnosPorMateria.setVisible(true);
    }//GEN-LAST:event_jMenuItemAlumnosPorMateriaActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
       
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(VistaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(VistaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(VistaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VistaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
     
        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new VistaPrincipal().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JDesktopPane jDesktopPane1;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenuItem jMenuItem2;
    private javax.swing.JMenuItem jMenuItem3;
    private javax.swing.JMenuItem jMenuItemAlumnosPorMateria;
    private javax.swing.JMenuItem jMenuItemCargaNotas;
    private javax.swing.JMenuItem jMenuItemInscripciones;
    private javax.swing.JMenuItem jMenuItemListarInscripciones;
    // End of variables declaration//GEN-END:variables

}
