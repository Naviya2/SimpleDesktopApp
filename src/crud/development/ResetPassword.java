/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package crud.development;

import com.mysql.jdbc.Connection;
import java.sql.ResultSet;
import com.mysql.jdbc.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;


public class ResetPassword extends javax.swing.JFrame {
    Connection conn = null;
    PreparedStatement pst = null;
    ResultSet rst = null;
    
    public ResetPassword() {
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jpanel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        res_nic = new javax.swing.JTextField();
        res_pwd1 = new javax.swing.JPasswordField();
        res_pwd2 = new javax.swing.JPasswordField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        pwd_not_match = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jpanel.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/resetpwd.jpg"))); // NOI18N

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 25)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 125, 254));
        jLabel2.setText("Reset Password");

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/userid.png"))); // NOI18N

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/icons8-password-25.png"))); // NOI18N

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/icons8-password-25.png"))); // NOI18N

        res_nic.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        res_nic.setText("Enter NIC");
        res_nic.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                res_nicFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                res_nicFocusLost(evt);
            }
        });

        res_pwd1.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        res_pwd1.setText("New Password");
        res_pwd1.setEchoChar('\u0000');
        res_pwd1.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                res_pwd1FocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                res_pwd1FocusLost(evt);
            }
        });

        res_pwd2.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        res_pwd2.setText("Re-Type New Password");
        res_pwd2.setEchoChar('\u0000');
        res_pwd2.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                res_pwd2FocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                res_pwd2FocusLost(evt);
            }
        });
        res_pwd2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                res_pwd2KeyReleased(evt);
            }
        });

        jButton1.setBackground(new java.awt.Color(0, 125, 254));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("RESET");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setBackground(new java.awt.Color(0, 125, 254));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("BACK TO LOGIN");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        pwd_not_match.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        pwd_not_match.setForeground(new java.awt.Color(255, 0, 51));
        pwd_not_match.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        javax.swing.GroupLayout jpanelLayout = new javax.swing.GroupLayout(jpanel);
        jpanel.setLayout(jpanelLayout);
        jpanelLayout.setHorizontalGroup(
            jpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpanelLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 358, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jpanelLayout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addGroup(jpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jpanelLayout.createSequentialGroup()
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(res_nic, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 24, Short.MAX_VALUE))
                            .addGroup(jpanelLayout.createSequentialGroup()
                                .addGroup(jpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jpanelLayout.createSequentialGroup()
                                        .addGap(10, 10, 10)
                                        .addComponent(jLabel2))
                                    .addGroup(jpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(jButton2)
                                        .addGroup(jpanelLayout.createSequentialGroup()
                                            .addGroup(jpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addGroup(jpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addComponent(res_pwd1, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
                                                .addComponent(res_pwd2)
                                                .addComponent(pwd_not_match, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                                .addContainerGap(24, Short.MAX_VALUE))))
                    .addGroup(jpanelLayout.createSequentialGroup()
                        .addGap(79, 79, 79)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
        );
        jpanelLayout.setVerticalGroup(
            jpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jpanelLayout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addGroup(jpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jpanelLayout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 358, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(45, Short.MAX_VALUE))
                    .addGroup(jpanelLayout.createSequentialGroup()
                        .addGap(52, 52, 52)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addGroup(jpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(res_nic, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(jpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(res_pwd1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(jpanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(res_pwd2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(1, 1, 1)
                        .addComponent(pwd_not_match, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton1)
                        .addGap(33, 33, 33)
                        .addComponent(jButton2)
                        .addGap(21, 21, 21))))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jpanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jpanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        String nic = res_nic.getText();
        String pwd1 = res_pwd1.getText();
        String pwd2 = res_pwd2.getText();
      
        if(nic.isEmpty() || pwd1.isEmpty() || pwd2.isEmpty()|| nic.equals("Enter NIC") || pwd1.equals("New Password") || pwd2.equals("Re-Type New Password"))
            JOptionPane.showMessageDialog(null, "NIC Or Password Fields Cannot Be Empty !!");
        else{
            conn = Database.connect();
            String getNic = "SELECT UserName, NIC FROM users WHERE NIC="+nic;
            try {
                pst = (PreparedStatement) conn.prepareStatement(getNic);
                rst = pst.executeQuery();
                if (rst.next()){
                    String usrname = rst.getString("UserName");
                    String NIC = rst.getString("NIC");
                    String updatePass = "Update users SET Password = '"+ pwd1 +"'WHERE NIC = '"+ NIC +"'";
                    if(pwd2.equals(pwd1)){
                        pst = (PreparedStatement) conn.prepareStatement(updatePass);
                        pst.executeUpdate();
                        JOptionPane.showMessageDialog(null, "Password Updated Successfully !!\n\nUsername : "+ usrname+"\nNew Password : "+pwd1+"\n\nPlease Login Again With Username And New Password!");
                        UserLogin usrlg = new UserLogin();
                        usrlg.setVisible(true);
                        this.dispose();
                    }else{
                        JOptionPane.showMessageDialog(null, "Please Re-Check The Password Fields");
                    }
                }else{
                    JOptionPane.showMessageDialog(null, "Your NIC is Invalid !!");
                }
            } catch (SQLException ex) {
                Logger.getLogger(ResetPassword.class.getName()).log(Level.SEVERE, null, ex);
            }  
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        UserLogin ul = new UserLogin();
        ul.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void res_nicFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_res_nicFocusGained
        if(res_nic.getText().equals("Enter NIC")){
            res_nic.setText("");
        }
    }//GEN-LAST:event_res_nicFocusGained

    private void res_nicFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_res_nicFocusLost
        if(res_nic.getText().equals("")){
            res_nic.setText("Enter NIC");
        }
    }//GEN-LAST:event_res_nicFocusLost

    private void res_pwd1FocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_res_pwd1FocusGained
        if(res_pwd1.getText().equals("New Password")){
            res_pwd1.setText("");
            res_pwd1.setEchoChar('*');
        }
    }//GEN-LAST:event_res_pwd1FocusGained

    private void res_pwd1FocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_res_pwd1FocusLost
        if(res_pwd1.getText().equals("")){
            res_pwd1.setText("New Password");
            res_pwd1.setEchoChar('\u0000');
        }
    }//GEN-LAST:event_res_pwd1FocusLost

    private void res_pwd2FocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_res_pwd2FocusGained
        if(res_pwd2.getText().equals("Re-Type New Password")){
            res_pwd2.setText("");
            res_pwd2.setEchoChar('*');
        }
    }//GEN-LAST:event_res_pwd2FocusGained

    private void res_pwd2FocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_res_pwd2FocusLost
        if(res_pwd2.getText().equals("")){
            res_pwd2.setText("Re-Type New Password");
            pwd_not_match.setText("This Field Cannot Be Empty!!");
            res_pwd2.setEchoChar('\u0000');
        }
    }//GEN-LAST:event_res_pwd2FocusLost

    private void res_pwd2KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_res_pwd2KeyReleased
        if(!res_pwd2.getText().equals(res_pwd1.getText())){
            pwd_not_match.setText("<html>This Password Doesn't Match<br />With The Previous One !!</html>");
        }else{
            pwd_not_match.setText("");
        }
    }//GEN-LAST:event_res_pwd2KeyReleased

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
            java.util.logging.Logger.getLogger(ResetPassword.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ResetPassword.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ResetPassword.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ResetPassword.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ResetPassword().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jpanel;
    private javax.swing.JLabel pwd_not_match;
    private javax.swing.JTextField res_nic;
    private javax.swing.JPasswordField res_pwd1;
    private javax.swing.JPasswordField res_pwd2;
    // End of variables declaration//GEN-END:variables
}
