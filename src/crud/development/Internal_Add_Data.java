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
import javax.swing.ComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.plaf.basic.BasicInternalFrameUI;


public class Internal_Add_Data extends javax.swing.JInternalFrame {

    String ImagePath = null;
    
    public Internal_Add_Data() {
        initComponents();
        BasicInternalFrameUI ui = (BasicInternalFrameUI)this.getUI();
        ui.setNorthPane(null);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        insert_mobile = new javax.swing.JTextField();
        insert_name = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        insert_address = new javax.swing.JTextArea();
        insert_gender = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        insert_nic = new javax.swing.JTextField();
        insert_email = new javax.swing.JTextField();
        insert_image = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        submit = new javax.swing.JButton();
        insert_age = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setPreferredSize(new java.awt.Dimension(712, 598));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Name :");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Age :");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("Address :");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("Gender :");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Mobile No :");

        insert_mobile.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        insert_mobile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                insert_mobileActionPerformed(evt);
            }
        });

        insert_name.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        insert_name.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                insert_nameActionPerformed(evt);
            }
        });

        insert_address.setColumns(20);
        insert_address.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        insert_address.setRows(5);
        jScrollPane1.setViewportView(insert_address);

        insert_gender.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Male", "Female" }));
        insert_gender.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                insert_genderActionPerformed(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 0, 0));
        jLabel8.setText("Email :");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(0, 0, 0));
        jLabel9.setText("NIC :");

        insert_nic.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        insert_nic.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                insert_nicActionPerformed(evt);
            }
        });

        insert_email.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        insert_email.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                insert_emailActionPerformed(evt);
            }
        });

        insert_image.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        insert_image.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/addimage2525.png"))); // NOI18N
        insert_image.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        insert_image.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                insert_imageMouseClicked(evt);
            }
        });

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(0, 0, 0));
        jLabel11.setText("Image :");

        submit.setBackground(new java.awt.Color(0, 126, 254));
        submit.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        submit.setForeground(new java.awt.Color(255, 255, 255));
        submit.setText("SUBMIT");
        submit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                submitActionPerformed(evt);
            }
        });

        insert_age.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        insert_age.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                insert_ageActionPerformed(evt);
            }
        });

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/insertdata.jpg"))); // NOI18N

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 126, 254));
        jLabel2.setText("INSERT DATA");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 359, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 8, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(jLabel7)
                    .addComponent(jLabel6)
                    .addComponent(jLabel9)
                    .addComponent(jLabel8)
                    .addComponent(jLabel11)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(insert_image, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(submit, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(insert_email, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(insert_nic, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(insert_mobile, javax.swing.GroupLayout.Alignment.LEADING))
                            .addComponent(insert_gender, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(insert_age, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2)
                            .addComponent(insert_name, javax.swing.GroupLayout.PREFERRED_SIZE, 278, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(12, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 448, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(submit, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(insert_name, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(4, 4, 4)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(insert_age, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(insert_gender, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(insert_mobile, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(insert_nic, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(insert_email, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(insert_image, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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

    private void insert_mobileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_insert_mobileActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_insert_mobileActionPerformed

    private void insert_nameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_insert_nameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_insert_nameActionPerformed

    private void insert_nicActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_insert_nicActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_insert_nicActionPerformed

    private void insert_emailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_insert_emailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_insert_emailActionPerformed

    private void insert_genderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_insert_genderActionPerformed
        
    }//GEN-LAST:event_insert_genderActionPerformed

    private void submitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_submitActionPerformed

        try {
            Connection conn = Database.connect();
            String Name = insert_name.getText();
            String Address = insert_address.getText();
            String Age = insert_age.getText();
            String Gender = insert_gender.getSelectedItem().toString();
            String Mobile_No = insert_mobile.getText();
            String NIC = insert_nic.getText();
            String Email = insert_email.getText();
            if (ImagePath != null){
                FileInputStream Image = null;
                File file = new File(ImagePath);

                try {
                    Image = new FileInputStream(file);
                } catch (FileNotFoundException ex) {
                    Logger.getLogger(Internal_Add_Data.class.getName()).log(Level.SEVERE, null, ex);
                }

                String insert_Query_With_Img = "INSERT INTO students (Name, Address, Age, Gender, MobileNo, NIC, Email, Image) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement insert_pst = (PreparedStatement) conn.prepareStatement(insert_Query_With_Img);

                insert_pst.setString(1, Name);
                insert_pst.setString(2, Address);
                insert_pst.setString(3, Age);
                insert_pst.setString(4, Gender);
                insert_pst.setString(5, Mobile_No);
                insert_pst.setString(6, NIC);
                insert_pst.setString(7, Email);
                insert_pst.setBlob(8, Image);

                insert_pst.executeUpdate();
                JOptionPane.showMessageDialog(null, "Student Added Successfully !!");
                insert_name.setText("");
                insert_address.setText("");
                insert_age.setText("");
                insert_mobile.setText("");
                insert_nic.setText("");
                insert_email.setText("");
                ImageIcon img = new ImageIcon("C:\\Users\\USER\\Documents\\NetBeansProjects\\CRUD Development\\src\\Images\\addimage2525.png");
                insert_image.removeAll();
                insert_image.setIcon(img);
                this.revalidate();
                this.repaint();
            }else{
                String insert_Query_Without_Img = "INSERT INTO students (Name, Address, Age, Gender, MobileNo, NIC, Email) VALUES (?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement insert_pst = (PreparedStatement) conn.prepareStatement(insert_Query_Without_Img);

                insert_pst.setString(1, Name);
                insert_pst.setString(2, Address);
                insert_pst.setString(3, Age);
                insert_pst.setString(4, Gender);
                insert_pst.setString(5, Mobile_No);
                insert_pst.setString(6, NIC);
                insert_pst.setString(7, Email);
                
                insert_pst.executeUpdate();
                JOptionPane.showMessageDialog(null, "Student Added Successfully !!");
                insert_name.setText("");
                insert_address.setText("");
                insert_age.setText("");
                insert_mobile.setText("");
                insert_nic.setText("");
                insert_email.setText("");
                ImageIcon img = new ImageIcon("C:\\Users\\USER\\Documents\\NetBeansProjects\\CRUD Development\\src\\Images\\addimage2525.png");
                insert_image.removeAll();
                insert_image.setIcon(img);
                this.revalidate();
                this.repaint();
            }
            ImagePath = null;
        } catch (SQLException ex) {
            Logger.getLogger(Internal_Add_Data.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }//GEN-LAST:event_submitActionPerformed

    private void insert_ageActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_insert_ageActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_insert_ageActionPerformed

    private void insert_imageMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_insert_imageMouseClicked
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
            insert_image.removeAll();
            insert_image.setIcon(img_icon);
            ImagePath = path;     
        } 
    }//GEN-LAST:event_insert_imageMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea insert_address;
    private javax.swing.JTextField insert_age;
    private javax.swing.JTextField insert_email;
    private javax.swing.JComboBox<String> insert_gender;
    private javax.swing.JLabel insert_image;
    private javax.swing.JTextField insert_mobile;
    private javax.swing.JTextField insert_name;
    private javax.swing.JTextField insert_nic;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton submit;
    // End of variables declaration//GEN-END:variables
}
