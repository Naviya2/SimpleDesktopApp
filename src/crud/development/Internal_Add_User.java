/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JInternalFrame.java to edit this template
 */
package crud.development;

import com.mysql.jdbc.Connection;
import com.mysql.jdbc.PreparedStatement;
import java.awt.Image;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.plaf.basic.BasicInternalFrameUI;


public class Internal_Add_User extends javax.swing.JInternalFrame {

    String imagePath = null;

    public Internal_Add_User() {
        initComponents();
        BasicInternalFrameUI ui = (BasicInternalFrameUI)this.getUI();
        ui.setNorthPane(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        admin_name = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        admin_age = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        admin_gender = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        admin_mobile = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        admin_nic = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        admin_email = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        admin_image = new javax.swing.JLabel();
        submit_ad = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        admin_username = new javax.swing.JTextField();
        admin_password = new javax.swing.JTextField();

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Name :");

        admin_name.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        admin_name.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                admin_nameActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 126, 254));
        jLabel2.setText("ADD ADMIN");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("Username :");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Age :");

        admin_age.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        admin_age.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                admin_ageActionPerformed(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("Gender :");

        admin_gender.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Male", "Female" }));
        admin_gender.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                admin_genderActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Mobile No :");

        admin_mobile.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        admin_mobile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                admin_mobileActionPerformed(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(0, 0, 0));
        jLabel9.setText("NIC :");

        admin_nic.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        admin_nic.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                admin_nicActionPerformed(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 0, 0));
        jLabel8.setText("Email :");

        admin_email.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        admin_email.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                admin_emailActionPerformed(evt);
            }
        });

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(0, 0, 0));
        jLabel11.setText("Image :");

        admin_image.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        admin_image.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/addimage2525.png"))); // NOI18N
        admin_image.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        admin_image.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                admin_imageMouseClicked(evt);
            }
        });

        submit_ad.setBackground(new java.awt.Color(0, 126, 254));
        submit_ad.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        submit_ad.setForeground(new java.awt.Color(255, 255, 255));
        submit_ad.setText("SUBMIT");
        submit_ad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                submit_adActionPerformed(evt);
            }
        });

        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/add admin.png"))); // NOI18N

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(0, 0, 0));
        jLabel12.setText("Password :");

        admin_username.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        admin_username.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                admin_usernameActionPerformed(evt);
            }
        });

        admin_password.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        admin_password.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                admin_passwordActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(10, Short.MAX_VALUE)
                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addComponent(jLabel4)
                    .addComponent(jLabel12)
                    .addComponent(jLabel7)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jLabel3))
                    .addComponent(jLabel9)
                    .addComponent(jLabel8)
                    .addComponent(jLabel11))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(admin_image, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(submit_ad, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(admin_email, javax.swing.GroupLayout.DEFAULT_SIZE, 278, Short.MAX_VALUE)
                        .addComponent(admin_age, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(admin_gender, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(admin_nic)
                        .addComponent(admin_mobile))
                    .addComponent(admin_name, javax.swing.GroupLayout.PREFERRED_SIZE, 278, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(admin_password, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 193, Short.MAX_VALUE)
                        .addComponent(admin_username, javax.swing.GroupLayout.Alignment.LEADING)))
                .addContainerGap(15, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(27, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addGap(40, 40, 40)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(admin_name, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(admin_username, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(admin_password, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(admin_age, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(admin_gender, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(7, 7, 7)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(admin_mobile, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(admin_nic, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(admin_email, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(admin_image, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 86, Short.MAX_VALUE)
                        .addComponent(submit_ad, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 28, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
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

    private void admin_nameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_admin_nameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_admin_nameActionPerformed

    private void admin_ageActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_admin_ageActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_admin_ageActionPerformed

    private void admin_genderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_admin_genderActionPerformed

    }//GEN-LAST:event_admin_genderActionPerformed

    private void admin_mobileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_admin_mobileActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_admin_mobileActionPerformed

    private void admin_nicActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_admin_nicActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_admin_nicActionPerformed

    private void admin_emailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_admin_emailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_admin_emailActionPerformed

    private void admin_imageMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_admin_imageMouseClicked
        JFileChooser file = new JFileChooser();
        File dir = new File(System.getProperty("user.home"));
        file.setCurrentDirectory(dir);
        FileNameExtensionFilter filter = new FileNameExtensionFilter("*.jpg", "*.HEIC", "*.png");
        file.addChoosableFileFilter(filter);
        int result = file.showSaveDialog(null);

        if(result == JFileChooser.APPROVE_OPTION){
            File selection = file.getSelectedFile();
            String path = selection.getAbsolutePath();
            ImageIcon img_icon = new ImageIcon(path);
            Image get_img = img_icon.getImage();
            Image set_size = get_img.getScaledInstance(90, 90, java.awt.Image.SCALE_SMOOTH);
            img_icon = new ImageIcon(set_size);
            admin_image.removeAll();
            admin_image.setIcon(img_icon);
            String imagePath = path;
        }
    }//GEN-LAST:event_admin_imageMouseClicked

    private void submit_adActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_submit_adActionPerformed
        try {
            Connection conn = Database.connect();
            String name = admin_name.getText();
            String username = admin_username.getText();
            String password = admin_password.getText();
            String age = admin_age.getText();
            String gender = admin_gender.getSelectedItem().toString();
            String mobile_No = admin_mobile.getText();
            String nic = admin_nic.getText();
            String email = admin_email.getText();
            if (imagePath != null){
                FileInputStream image = null;
                File file = new File(imagePath);

                try {
                    image = new FileInputStream(file);
                } catch (FileNotFoundException ex) {
                    Logger.getLogger(Internal_Add_Data.class.getName()).log(Level.SEVERE, null, ex);
                }

                String insert_AdminDetails_WithImg = "INSERT INTO users (Name, UserName, Password, Age, Gender, MobileNo, NIC, Email, Image, Role) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement insert_pst = (PreparedStatement) conn.prepareStatement(insert_AdminDetails_WithImg);

                insert_pst.setString(1, name);
                insert_pst.setString(2, username);
                insert_pst.setString(3, password);
                insert_pst.setString(4, age);
                insert_pst.setString(5, gender);
                insert_pst.setString(6, mobile_No);
                insert_pst.setString(7, nic);
                insert_pst.setString(8, email);
                insert_pst.setBlob(9, image);
                insert_pst.setString(10, "Admin");
                insert_pst.executeUpdate();
                JOptionPane.showMessageDialog(null, "Admin Added Successfully !!");
                admin_name.setText("");
                admin_username.setText("");
                admin_password.setText("");
                admin_age.setText("");
                admin_mobile.setText("");
                admin_nic.setText("");
                admin_email.setText("");
                ImageIcon img = new ImageIcon("C:\\Users\\USER\\Documents\\NetBeansProjects\\CRUD Development\\src\\Images\\addimage2525.png");
                admin_image.removeAll();
                admin_image.setIcon(img);
                this.revalidate();
                this.repaint();
            }else{
                String insert_AdminDetails_WithoutImg = "INSERT INTO users (Name, UserName, Password, Age, Gender, MobileNo, NIC, Email, Role) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement insert_pst = (PreparedStatement) conn.prepareStatement(insert_AdminDetails_WithoutImg);
                insert_pst.setString(1, name);
                insert_pst.setString(2, username);
                insert_pst.setString(3, password);
                insert_pst.setString(4, age);
                insert_pst.setString(5, gender);
                insert_pst.setString(6, mobile_No);
                insert_pst.setString(7, nic);
                insert_pst.setString(8, email);
                insert_pst.setString(9, "Admin");
                insert_pst.executeUpdate();
                JOptionPane.showMessageDialog(null, "Admin Added Successfully !!");
                admin_name.setText("");
                admin_username.setText("");
                admin_password.setText("");
                admin_age.setText("");
                admin_mobile.setText("");
                admin_nic.setText("");
                admin_email.setText("");
                ImageIcon img = new ImageIcon("C:\\Users\\USER\\Documents\\NetBeansProjects\\CRUD Development\\src\\Images\\addimage2525.png");
                admin_image.removeAll();
                admin_image.setIcon(img);
                this.revalidate();
                this.repaint();
            }
            imagePath = null;
        } catch (SQLException ex) {
            Logger.getLogger(Internal_Add_Data.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_submit_adActionPerformed

    private void admin_usernameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_admin_usernameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_admin_usernameActionPerformed

    private void admin_passwordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_admin_passwordActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_admin_passwordActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField admin_age;
    private javax.swing.JTextField admin_email;
    private javax.swing.JComboBox<String> admin_gender;
    private javax.swing.JLabel admin_image;
    private javax.swing.JTextField admin_mobile;
    private javax.swing.JTextField admin_name;
    private javax.swing.JTextField admin_nic;
    private javax.swing.JTextField admin_password;
    private javax.swing.JTextField admin_username;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JButton submit_ad;
    // End of variables declaration//GEN-END:variables
}
