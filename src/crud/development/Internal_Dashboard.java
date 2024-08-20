/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JInternalFrame.java to edit this template
 */
package crud.development;

import com.mysql.jdbc.Connection;
import com.mysql.jdbc.PreparedStatement;
import java.awt.Color;
import java.awt.Image;
import java.sql.Blob;
import java.sql.ResultSet;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.border.Border;
import javax.swing.plaf.basic.BasicInternalFrameUI;

/**
 *
 * @author USER
 */
public class Internal_Dashboard extends javax.swing.JInternalFrame {
    
    Connection conn = null;
    PreparedStatement pst = null;
    ResultSet rst = null;
    
    public Internal_Dashboard() {
        initComponents();
        BasicInternalFrameUI ui = (BasicInternalFrameUI)this.getUI();
        ui.setNorthPane(null);
        
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton1 = new javax.swing.JButton();
        dashb_pnl = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        searchfield = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        imglable = new javax.swing.JLabel();
        l1 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        l2 = new javax.swing.JLabel();
        l3 = new javax.swing.JLabel();
        l4 = new javax.swing.JLabel();
        l5 = new javax.swing.JLabel();
        l6 = new javax.swing.JLabel();
        l7 = new javax.swing.JLabel();
        l9 = new javax.swing.JLabel();
        l11 = new javax.swing.JLabel();
        l12 = new javax.swing.JLabel();
        l13 = new javax.swing.JLabel();
        l14 = new javax.swing.JLabel();
        l15 = new javax.swing.JLabel();
        l16 = new javax.swing.JLabel();
        l8 = new javax.swing.JLabel();
        l10 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();

        jButton1.setText("jButton1");

        dashb_pnl.setBackground(new java.awt.Color(255, 255, 255));
        dashb_pnl.setForeground(new java.awt.Color(255, 255, 255));
        dashb_pnl.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        dashb_pnl.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                dashb_pnlMouseClicked(evt);
            }
        });

        jLabel1.setBackground(new java.awt.Color(0, 125, 254));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 27)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/icons8-search-25 black.png"))); // NOI18N

        searchfield.setBackground(new java.awt.Color(255, 255, 255));
        searchfield.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        searchfield.setForeground(new java.awt.Color(0, 0, 0));
        searchfield.setText("Enter Name or NIC");
        searchfield.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                searchfieldFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                searchfieldFocusLost(evt);
            }
        });
        searchfield.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                searchfieldMouseClicked(evt);
            }
        });
        searchfield.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchfieldActionPerformed(evt);
            }
        });
        searchfield.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                searchfieldKeyReleased(evt);
            }
        });

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/2678409.jpg"))); // NOI18N

        imglable.setBackground(new java.awt.Color(255, 255, 255));
        imglable.setForeground(new java.awt.Color(0, 125, 254));
        imglable.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        l1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        l1.setForeground(new java.awt.Color(0, 0, 0));

        l2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        l2.setForeground(new java.awt.Color(0, 0, 0));

        l3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        l3.setForeground(new java.awt.Color(0, 0, 0));

        l4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        l4.setForeground(new java.awt.Color(0, 0, 0));

        l5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        l5.setForeground(new java.awt.Color(0, 0, 0));

        l6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        l6.setForeground(new java.awt.Color(0, 0, 0));

        l7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        l7.setForeground(new java.awt.Color(0, 0, 0));

        l9.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        l11.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        l12.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        l13.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        l14.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        l15.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        l16.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        l8.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        l8.setForeground(new java.awt.Color(0, 0, 0));

        l10.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        l10.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        l10.setVerticalTextPosition(javax.swing.SwingConstants.TOP);

        jButton2.setBackground(new java.awt.Color(255, 255, 255));
        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Images/icons8-clear-30.png"))); // NOI18N
        jButton2.setBorder(null);
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout dashb_pnlLayout = new javax.swing.GroupLayout(dashb_pnl);
        dashb_pnl.setLayout(dashb_pnlLayout);
        dashb_pnlLayout.setHorizontalGroup(
            dashb_pnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dashb_pnlLayout.createSequentialGroup()
                .addContainerGap(7, Short.MAX_VALUE)
                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 403, Short.MAX_VALUE)
                .addGroup(dashb_pnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(dashb_pnlLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 2, Short.MAX_VALUE)
                        .addGroup(dashb_pnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(dashb_pnlLayout.createSequentialGroup()
                                .addGroup(dashb_pnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(dashb_pnlLayout.createSequentialGroup()
                                        .addGroup(dashb_pnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(l5)
                                            .addComponent(l4))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(dashb_pnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(l13, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(l14, javax.swing.GroupLayout.PREFERRED_SIZE, 203, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, dashb_pnlLayout.createSequentialGroup()
                                                .addComponent(l12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addGap(49, 49, 49))))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, dashb_pnlLayout.createSequentialGroup()
                                        .addGap(0, 0, Short.MAX_VALUE)
                                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(8, 8, 8))
                            .addGroup(dashb_pnlLayout.createSequentialGroup()
                                .addGroup(dashb_pnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(dashb_pnlLayout.createSequentialGroup()
                                        .addGroup(dashb_pnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(l6)
                                            .addComponent(l7)
                                            .addComponent(l8))
                                        .addGap(12, 12, 12)
                                        .addGroup(dashb_pnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(l15, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(l16, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(dashb_pnlLayout.createSequentialGroup()
                                        .addGroup(dashb_pnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(l2)
                                            .addComponent(l3)
                                            .addComponent(l1))
                                        .addGap(29, 29, 29)
                                        .addGroup(dashb_pnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(l9, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(l11, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(l10, javax.swing.GroupLayout.PREFERRED_SIZE, 203, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(dashb_pnlLayout.createSequentialGroup()
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(searchfield, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 40, Short.MAX_VALUE)))
                        .addContainerGap())
                    .addGroup(dashb_pnlLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(imglable, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        dashb_pnlLayout.setVerticalGroup(
            dashb_pnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(dashb_pnlLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(dashb_pnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(searchfield, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(dashb_pnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(dashb_pnlLayout.createSequentialGroup()
                        .addComponent(imglable, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(dashb_pnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(l1, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(l9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(dashb_pnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(l2, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(l10, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(dashb_pnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(l3, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(l11, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(dashb_pnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(l4, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(l12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(dashb_pnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(l5, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(l13, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(dashb_pnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(l6, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(l14, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(dashb_pnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(l15, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(l7, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(dashb_pnlLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 58, Short.MAX_VALUE)
                        .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 43, Short.MAX_VALUE)))
                .addGroup(dashb_pnlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(l8, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(l16, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(23, 23, 23))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(dashb_pnl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(dashb_pnl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void searchfieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchfieldActionPerformed

    }//GEN-LAST:event_searchfieldActionPerformed

    private void searchfieldFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_searchfieldFocusLost
        if (searchfield.getText().equals("")){
            searchfield.setText("Enter Name or NIC");
            searchfield.setForeground(Color.black);
        }
    }//GEN-LAST:event_searchfieldFocusLost

    private void searchfieldFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_searchfieldFocusGained
        if (searchfield.getText().equals("Enter Name or NIC")){
            searchfield.setText(null);
            searchfield.setForeground(Color.black);
        }
    }//GEN-LAST:event_searchfieldFocusGained

    private void searchfieldKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_searchfieldKeyReleased
        try {
            String SearchTxt = searchfield.getText().trim();
            if (SearchTxt != "Enter Name or NIC"){
                String Search_Query = "SELECT * FROM students WHERE Name LIKE '"+SearchTxt+"%' OR NIC LIKE '"+SearchTxt+"%'";
                conn = Database.connect();
                pst = (PreparedStatement) conn.prepareStatement(Search_Query);
                rst = pst.executeQuery();
   
                if (rst.next()){
                    String set_Name = rst.getString("Name");
                    String set_Address = rst.getString("Address");
                    String set_Age = rst.getString("Age");
                    String set_Gender = rst.getString("Gender");
                    String set_Mobile = rst.getString("MobileNo");
                    String set_NIC = rst.getString("NIC");
                    String set_Email = rst.getString("Email");
                    String set_Date = rst.getString("AddedDate");
                    Blob set_Image = rst.getBlob("Image");
                    if(set_Image != null){
                        byte[] imgbytes = set_Image.getBytes(1, (int) set_Image.length());
                        ImageIcon img = new ImageIcon(imgbytes);
                        Image get_img = img.getImage();
                        Image resize = get_img.getScaledInstance(110, 110, java.awt.Image.SCALE_SMOOTH);
                        img = new ImageIcon(resize);

                        l1.setText("Name :");
                        l1.setForeground(new Color(0,125,254));

                        l2.setText("Address :");
                        l2.setForeground(new Color(0,125,254));

                        l3.setText("Age :");
                        l3.setForeground(new Color(0,125,254));

                        l4.setText("Gender :");
                        l4.setForeground(new Color(0,125,254));

                        l5.setText("Mobile No :");
                        l5.setForeground(new Color(0,125,254));

                        l6.setText("NIC :");
                        l6.setForeground(new Color(0,125,254));
                        
                        l7.setText("Email :");
                        l7.setForeground(new Color(0,125,254));

                        l8.setText("Added On :");
                        l8.setForeground(new Color(0,125,254));

                        l9.setText(set_Name);
                        l9.setForeground(Color.black);

                        l10.setText("<html>"+set_Address+"</html>");
                        l10.setForeground(Color.black);

                        l11.setText(set_Age);
                        l11.setForeground(Color.black);

                        l12.setText(set_Gender);
                        l12.setForeground(Color.black);

                        l13.setText(set_Mobile);
                        l13.setForeground(Color.black);

                        l14.setText(set_NIC);
                        l14.setForeground(Color.black);

                        l15.setText(set_Email);
                        l15.setForeground(Color.black);

                        l16.setText(set_Date);
                        l16.setForeground(Color.black);

                        imglable.setIcon(img);
                        imglable.setBorder(BorderFactory.createLineBorder(new Color(0,125,254), 2));
                    }else{   
                        ImageIcon defaultimg = new ImageIcon("C:\\Users\\USER\\Documents\\NetBeansProjects\\CRUD Development\\src\\Images\\icons8-no-image-80.png");
                        l1.setText("Name :");
                        l1.setForeground(new Color(0,125,254));

                        l2.setText("Address :");
                        l2.setForeground(new Color(0,125,254));

                        l3.setText("Age :");
                        l3.setForeground(new Color(0,125,254));

                        l4.setText("Gender :");
                        l4.setForeground(new Color(0,125,254));

                        l5.setText("Mobile No :");
                        l5.setForeground(new Color(0,125,254));

                        l6.setText("NIC :");
                        l6.setForeground(new Color(0,125,254));

                        l7.setText("Email :");
                        l7.setForeground(new Color(0,125,254));

                        l8.setText("Added On :");
                        l8.setForeground(new Color(0,125,254));

                        l9.setText(set_Name);
                        l9.setForeground(Color.black);

                        l10.setText("<html>"+set_Address+"</html>");
                        l10.setForeground(Color.black);

                        l11.setText(set_Age);
                        l11.setForeground(Color.black);

                        l12.setText(set_Gender);
                        l12.setForeground(Color.black);

                        l13.setText(set_Mobile);
                        l13.setForeground(Color.black);

                        l14.setText(set_NIC);
                        l14.setForeground(Color.black);

                        l15.setText(set_Email);
                        l15.setForeground(Color.black);

                        l16.setText(set_Date);
                        l16.setForeground(Color.black);

                        imglable.setIcon(defaultimg);
                        imglable.setBorder(BorderFactory.createLineBorder(new Color(0,125,254), 2));
                    }
                    
                }
            }       
        } catch (Exception ex) {
            Logger.getLogger(Internal_Dashboard.class.getName()).log(Level.SEVERE, null, ex);
        }  
    }//GEN-LAST:event_searchfieldKeyReleased

    private void dashb_pnlMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dashb_pnlMouseClicked

    }//GEN-LAST:event_dashb_pnlMouseClicked

    private void searchfieldMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_searchfieldMouseClicked

    }//GEN-LAST:event_searchfieldMouseClicked

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        l1.setText("");
        l2.setText("");
        l3.setText("");
        l4.setText("");
        l5.setText("");
        l6.setText("");
        l7.setText("");
        l8.setText("");
        l9.setText("");
        l10.setText("");
        l11.setText("");
        l12.setText("");
        l13.setText("");
        l14.setText("");
        l15.setText("");
        l16.setText("");
        imglable.setIcon(null);
        imglable.setBorder(null);
        searchfield.setText("Enter Name or NIC");
    }//GEN-LAST:event_jButton2ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel dashb_pnl;
    private javax.swing.JLabel imglable;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel l1;
    private javax.swing.JLabel l10;
    private javax.swing.JLabel l11;
    private javax.swing.JLabel l12;
    private javax.swing.JLabel l13;
    private javax.swing.JLabel l14;
    private javax.swing.JLabel l15;
    private javax.swing.JLabel l16;
    private javax.swing.JLabel l2;
    private javax.swing.JLabel l3;
    private javax.swing.JLabel l4;
    private javax.swing.JLabel l5;
    private javax.swing.JLabel l6;
    private javax.swing.JLabel l7;
    private javax.swing.JLabel l8;
    private javax.swing.JLabel l9;
    private javax.swing.JTextField searchfield;
    // End of variables declaration//GEN-END:variables
}
