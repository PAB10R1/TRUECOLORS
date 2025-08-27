
package View;

import admin.AdminStudents;
import admin.*;

import java.awt.BorderLayout;
import java.awt.Image;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JFrame;


public class AdminMenu extends javax.swing.JFrame {
    

    public AdminMenu() {
        initComponents();
        
        manyThingsJaja();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlFondo = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        lblLogo = new javax.swing.JLabel();
        lblGrade = new javax.swing.JLabel();
        lblStudent = new javax.swing.JLabel();
        lblTeacher = new javax.swing.JLabel();
        lblCourse = new javax.swing.JLabel();
        lblScore = new javax.swing.JLabel();
        lblReport = new javax.swing.JLabel();
        courseicon = new javax.swing.JLabel();
        studenticon = new javax.swing.JLabel();
        teachericon = new javax.swing.JLabel();
        gradesicon = new javax.swing.JLabel();
        reportsicon = new javax.swing.JLabel();
        scoresicon = new javax.swing.JLabel();
        lblBack = new javax.swing.JLabel();
        panelBase = new FondoLogin();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnlFondo.setBackground(new java.awt.Color(230, 243, 249));
        pnlFondo.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(0, 0, 51));
        jPanel1.setForeground(new java.awt.Color(51, 0, 153));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblLogo.setBackground(new java.awt.Color(102, 51, 255));
        lblLogo.setForeground(new java.awt.Color(204, 51, 0));
        jPanel1.add(lblLogo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 205, 56));

        lblGrade.setFont(new java.awt.Font("Roboto", 0, 24)); // NOI18N
        lblGrade.setForeground(new java.awt.Color(255, 255, 255));
        lblGrade.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblGrade.setText("Grados");
        lblGrade.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblGradeMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblGradeMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblGradeMouseExited(evt);
            }
        });
        jPanel1.add(lblGrade, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 540, 132, 50));

        lblStudent.setFont(new java.awt.Font("Roboto", 0, 24)); // NOI18N
        lblStudent.setForeground(new java.awt.Color(255, 255, 255));
        lblStudent.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblStudent.setText("Alumnos");
        lblStudent.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblStudentMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblStudentMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblStudentMouseExited(evt);
            }
        });
        jPanel1.add(lblStudent, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 140, 132, 50));

        lblTeacher.setFont(new java.awt.Font("Roboto", 0, 24)); // NOI18N
        lblTeacher.setForeground(new java.awt.Color(255, 255, 255));
        lblTeacher.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblTeacher.setText("Maestros");
        lblTeacher.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblTeacherMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblTeacherMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblTeacherMouseExited(evt);
            }
        });
        jPanel1.add(lblTeacher, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 220, 132, 50));

        lblCourse.setFont(new java.awt.Font("Roboto", 0, 24)); // NOI18N
        lblCourse.setForeground(new java.awt.Color(255, 255, 255));
        lblCourse.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblCourse.setText("Cursos");
        lblCourse.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblCourseMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblCourseMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblCourseMouseExited(evt);
            }
        });
        jPanel1.add(lblCourse, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 300, 132, 50));

        lblScore.setFont(new java.awt.Font("Roboto", 0, 24)); // NOI18N
        lblScore.setForeground(new java.awt.Color(255, 255, 255));
        lblScore.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblScore.setText("Notas");
        lblScore.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblScoreMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblScoreMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblScoreMouseExited(evt);
            }
        });
        jPanel1.add(lblScore, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 380, 132, 50));

        lblReport.setFont(new java.awt.Font("Roboto", 0, 24)); // NOI18N
        lblReport.setForeground(new java.awt.Color(255, 255, 255));
        lblReport.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblReport.setText("Reportes");
        lblReport.setMaximumSize(new java.awt.Dimension(77, 29));
        lblReport.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblReportMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                lblReportMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                lblReportMouseExited(evt);
            }
        });
        jPanel1.add(lblReport, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 460, 132, 50));
        jPanel1.add(courseicon, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 300, 56, 52));
        jPanel1.add(studenticon, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 140, 56, 52));
        jPanel1.add(teachericon, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, 56, 52));
        jPanel1.add(gradesicon, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 540, 56, 52));
        jPanel1.add(reportsicon, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 460, 56, 52));
        jPanel1.add(scoresicon, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 380, 56, 52));

        lblBack.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblBackMouseClicked(evt);
            }
        });
        jPanel1.add(lblBack, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 650, 40, 40));

        pnlFondo.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(-7, 0, 240, 750));

        panelBase.setLayout(new java.awt.BorderLayout());
        pnlFondo.add(panelBase, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 0, 1060, 750));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlFondo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlFondo, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void lblStudentMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblStudentMouseEntered
        put(lblStudent);
    }//GEN-LAST:event_lblStudentMouseEntered

    private void lblStudentMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblStudentMouseExited
        quit(lblStudent);
    }//GEN-LAST:event_lblStudentMouseExited

    private void lblTeacherMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblTeacherMouseEntered
        put(lblTeacher);
    }//GEN-LAST:event_lblTeacherMouseEntered

    private void lblTeacherMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblTeacherMouseExited
        quit(lblTeacher);
    }//GEN-LAST:event_lblTeacherMouseExited

    private void lblCourseMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblCourseMouseEntered
        put(lblCourse);
    }//GEN-LAST:event_lblCourseMouseEntered

    private void lblCourseMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblCourseMouseExited
        quit(lblCourse);
    }//GEN-LAST:event_lblCourseMouseExited

    private void lblScoreMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblScoreMouseEntered
        put(lblScore);
    }//GEN-LAST:event_lblScoreMouseEntered

    private void lblScoreMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblScoreMouseExited
        quit(lblScore);
    }//GEN-LAST:event_lblScoreMouseExited

    private void lblReportMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblReportMouseEntered
        put(lblReport);
    }//GEN-LAST:event_lblReportMouseEntered

    private void lblReportMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblReportMouseExited
        quit(lblReport);
    }//GEN-LAST:event_lblReportMouseExited

    private void lblGradeMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblGradeMouseEntered
        put(lblGrade);
    }//GEN-LAST:event_lblGradeMouseEntered

    private void lblGradeMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblGradeMouseExited
        quit(lblGrade);
    }//GEN-LAST:event_lblGradeMouseExited

    private void lblStudentMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblStudentMouseClicked
        AdminStudents panelStudents = new AdminStudents(); 

        panelBase.removeAll();                 
        panelBase.add(panelStudents, BorderLayout.CENTER); 
        panelBase.revalidate();                 
        panelBase.repaint();                           
    }//GEN-LAST:event_lblStudentMouseClicked

    private void lblTeacherMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblTeacherMouseClicked
        AdminTeachers panelTeachers = new AdminTeachers(); 

        panelBase.removeAll();                 
        panelBase.add(panelTeachers, BorderLayout.CENTER); 
        panelBase.revalidate();                 
        panelBase.repaint();  
    }//GEN-LAST:event_lblTeacherMouseClicked

    private void lblCourseMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblCourseMouseClicked
        AdminCourses panelCourses = new AdminCourses(); 

        panelBase.removeAll();                 
        panelBase.add(panelCourses, BorderLayout.CENTER); 
        panelBase.revalidate();                 
        panelBase.repaint();  
    }//GEN-LAST:event_lblCourseMouseClicked

    private void lblGradeMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblGradeMouseClicked
        AdminGrade panelCourses = new AdminGrade(); 

        panelBase.removeAll();                 
        panelBase.add(panelCourses, BorderLayout.CENTER); 
        panelBase.revalidate();                 
        panelBase.repaint(); 
    }//GEN-LAST:event_lblGradeMouseClicked

    private void lblReportMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblReportMouseClicked
        AdminReports panelReports = new AdminReports(); 

        panelBase.removeAll();                 
        panelBase.add(panelReports, BorderLayout.CENTER); 
        panelBase.revalidate();                 
        panelBase.repaint(); 
    }//GEN-LAST:event_lblReportMouseClicked

    private void lblScoreMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblScoreMouseClicked
        AdminScores panelScores = new AdminScores(); 

        panelBase.removeAll();                 
        panelBase.add(panelScores, BorderLayout.CENTER); 
        panelBase.revalidate();                 
        panelBase.repaint(); 
    }//GEN-LAST:event_lblScoreMouseClicked

    private void lblBackMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblBackMouseClicked
        Principal jPanelPrincipal = new Principal(); 

        jPanelPrincipal.setLocationRelativeTo(null);
        jPanelPrincipal.setVisible(true);
        this.setVisible(false);
    }//GEN-LAST:event_lblBackMouseClicked
       

    
    
    public void put(JLabel lbl){
        lbl.setFont(lbl.getFont().deriveFont(Font.BOLD));
    }
    
    public void quit(JLabel lbl){
        lbl.setFont(lbl.getFont().deriveFont(Font.PLAIN));
    }


    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AdminMenu().setVisible(true);
            }
        });
    }
    
    public void manyThingsJaja(){
        setImage(lblLogo, "/images/logo.png"); // ruta relativa
        
        setImage(studenticon,"/images/studenticon.png");
        setImage(teachericon,"/images/teachericon.png");
        setImage(courseicon,"/images/courseicon.png");
        setImage(scoresicon,"/images/scoresicon.png");
        setImage(reportsicon,"/images/reportsicon.png");
        setImage(gradesicon,"/images/gradesicon.png");
        setImage(lblBack,"/images/back.png");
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
    private javax.swing.JLabel courseicon;
    private javax.swing.JLabel gradesicon;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblBack;
    private javax.swing.JLabel lblCourse;
    private javax.swing.JLabel lblGrade;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblReport;
    private javax.swing.JLabel lblScore;
    private javax.swing.JLabel lblStudent;
    private javax.swing.JLabel lblTeacher;
    private javax.swing.JPanel panelBase;
    private javax.swing.JPanel pnlFondo;
    private javax.swing.JLabel reportsicon;
    private javax.swing.JLabel scoresicon;
    private javax.swing.JLabel studenticon;
    private javax.swing.JLabel teachericon;
    // End of variables declaration//GEN-END:variables
}
