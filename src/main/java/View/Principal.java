
package View;


import java.awt.BorderLayout;
import java.awt.Image;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JFrame;


public class Principal extends javax.swing.JFrame {
    

    public Principal() {
        initComponents();
        
        manyThingsJaja();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlFondo = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        lblLogo = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        lblTeacher = new javax.swing.JLabel();
        lblMaestro = new javax.swing.JLabel();
        lblinfo1 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        lblinfo2 = new javax.swing.JLabel();
        lblAdmin = new javax.swing.JLabel();
        lblAdministration = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnlFondo.setBackground(new java.awt.Color(230, 243, 249));
        pnlFondo.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(0, 0, 51));
        jPanel1.setForeground(new java.awt.Color(51, 0, 153));

        lblLogo.setBackground(new java.awt.Color(102, 51, 255));
        lblLogo.setForeground(new java.awt.Color(204, 51, 0));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 538, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(371, 371, 371))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(21, Short.MAX_VALUE))
        );

        pnlFondo.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(-7, 0, 1310, -1));

        jPanel2.setBackground(new java.awt.Color(0, 0, 0));
        jPanel2.setPreferredSize(new java.awt.Dimension(2, 400));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 2, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );

        pnlFondo.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 250, -1, -1));

        jPanel3.setBackground(new java.awt.Color(248, 233, 206));
        jPanel3.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel3.setForeground(new java.awt.Color(248, 229, 215));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblTeacher.setBackground(new java.awt.Color(204, 204, 204));
        lblTeacher.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblTeacherMouseEntered(evt);
            }
        });
        jPanel3.add(lblTeacher, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 50, 271, 201));

        lblMaestro.setFont(new java.awt.Font("Roboto", 0, 48)); // NOI18N
        lblMaestro.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblMaestro.setText("Maestros");
        lblMaestro.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblMaestroMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblMaestroMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblMaestroMouseExited(evt);
            }
        });
        jPanel3.add(lblMaestro, new org.netbeans.lib.awtextra.AbsoluteConstraints(102, 270, 260, -1));

        lblinfo1.setFont(new java.awt.Font("Roboto", 2, 18)); // NOI18N
        lblinfo1.setText("Servicio para catedráticos de la escuela");
        jPanel3.add(lblinfo1, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 340, 320, -1));

        pnlFondo.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 250, 450, 410));

        jPanel4.setBackground(new java.awt.Color(222, 223, 239));
        jPanel4.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel4.setForeground(new java.awt.Color(248, 229, 215));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblinfo2.setFont(new java.awt.Font("Roboto", 2, 18)); // NOI18N
        lblinfo2.setText("Servicio para gestion administrativa");
        jPanel4.add(lblinfo2, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 340, 290, -1));

        lblAdmin.setFont(new java.awt.Font("Roboto", 0, 48)); // NOI18N
        lblAdmin.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAdmin.setText("Administracion");
        lblAdmin.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblAdminMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblAdminMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblAdminMouseExited(evt);
            }
        });
        jPanel4.add(lblAdmin, new org.netbeans.lib.awtextra.AbsoluteConstraints(13, 267, 430, 60));

        lblAdministration.setBackground(new java.awt.Color(204, 204, 204));
        jPanel4.add(lblAdministration, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 40, 219, 201));

        pnlFondo.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 250, 450, 410));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlFondo, javax.swing.GroupLayout.PREFERRED_SIZE, 1300, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlFondo, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 750, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void lblTeacherMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblTeacherMouseEntered

    }//GEN-LAST:event_lblTeacherMouseEntered

    private void lblMaestroMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblMaestroMouseClicked
        LoginMaestro panelMaestro = new LoginMaestro(); 

        panelMaestro.setLocationRelativeTo(null);
        panelMaestro.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_lblMaestroMouseClicked

    private void lblMaestroMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblMaestroMouseEntered
        put(lblMaestro); 
    }//GEN-LAST:event_lblMaestroMouseEntered
   
    private void lblAdminMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblAdminMouseEntered
   
        put(lblAdmin);       
    }//GEN-LAST:event_lblAdminMouseEntered

    private void lblAdminMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblAdminMouseExited

        quit(lblAdmin);
    }//GEN-LAST:event_lblAdminMouseExited

    private void lblMaestroMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblMaestroMouseExited
        quit(lblMaestro); 
    }//GEN-LAST:event_lblMaestroMouseExited

    private void lblAdminMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblAdminMouseClicked
        LoginAdmin panelAdmin = new LoginAdmin(); 

        panelAdmin.setLocationRelativeTo(null);
        panelAdmin.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_lblAdminMouseClicked
    
    public void put(JLabel lbl){
        lbl.setForeground(new Color (35, 163, 173));
        lbl.setFont(lbl.getFont().deriveFont(55f));
    }
    
    public void quit(JLabel lbl){
        lbl.setForeground(new Color(0,0,0));
        lbl.setFont(lbl.getFont().deriveFont(48f));
    }


    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Principal().setVisible(true);
            }
        });
    }
    
    public void manyThingsJaja(){
        setImage(lblLogo, "/images/logo.png"); // ruta relativa
        setImage(lblTeacher, "/images/teacher.png"); // ruta relativa
        setImage(lblAdministration, "/images/administration.png"); // ruta relativa

    }
    public void setImage(JLabel lblName, String resourcePath) {
        java.net.URL imgURL = getClass().getResource(resourcePath);
        if (imgURL != null) {
            ImageIcon imagen = new ImageIcon(imgURL);
            Icon icono = new ImageIcon(
                imagen.getImage().getScaledInstance(
                    lblName.getWidth(), 
                    lblName.getHeight(), 
                    Image.SCALE_SMOOTH
                )
            );
            lblName.setIcon(icono);
        } else {
            System.err.println("⚠ No se encontró la imagen: " + resourcePath);
        }
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JLabel lblAdmin;
    private javax.swing.JLabel lblAdministration;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblMaestro;
    private javax.swing.JLabel lblTeacher;
    private javax.swing.JLabel lblinfo1;
    private javax.swing.JLabel lblinfo2;
    private javax.swing.JPanel pnlFondo;
    // End of variables declaration//GEN-END:variables
}
