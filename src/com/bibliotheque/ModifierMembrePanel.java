/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.bibliotheque;

import java.sql.Connection;
import java.sql.ResultSet;
//import com.sun.jdi.connect.spi.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import com.bibliotheque.utils.DatabaseConnection;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
/**
 *
 * @author ASUS
 */
public class ModifierMembrePanel extends javax.swing.JPanel {

    private String membreId;
    
    public ModifierMembrePanel(String membreId) {
        this.membreId = membreId;
    initComponents();
    
    // Initialisation correcte du spinner pour l'âge
    SpinnerNumberModel ageModel = new SpinnerNumberModel(0, 0, 120, 1); // Limite d'âge entre 0 et 120
    spnAge.setModel(ageModel);
    
    chargerDonneesMembre();

    } 
    

   
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel6 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtNom = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        cbSexe = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        spnAge = new javax.swing.JSpinner();
        jLabel3 = new javax.swing.JLabel();
        txtContact = new javax.swing.JTextField();
        btnValider = new javax.swing.JButton();
        btnAnnuler = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(242, 246, 245));

        jLabel6.setBackground(new java.awt.Color(255, 51, 51));
        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com.img/modif.png"))); // NOI18N

        jLabel2.setFont(new java.awt.Font("Rockwell Condensed", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(54, 90, 90));
        jLabel2.setText("Nom et pénom :");

        txtNom.setFont(new java.awt.Font("Rockwell Condensed", 1, 24)); // NOI18N
        txtNom.setForeground(new java.awt.Color(54, 90, 90));

        jLabel1.setFont(new java.awt.Font("Rockwell Condensed", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(54, 90, 90));
        jLabel1.setText(" Sexe :");

        cbSexe.setFont(new java.awt.Font("Rockwell Condensed", 1, 24)); // NOI18N
        cbSexe.setForeground(new java.awt.Color(54, 90, 90));
        cbSexe.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Masculin", "Féminin" }));

        jLabel4.setFont(new java.awt.Font("Rockwell Condensed", 1, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(54, 90, 90));
        jLabel4.setText("Age :");

        spnAge.setFont(new java.awt.Font("Rockwell Condensed", 1, 24)); // NOI18N
        spnAge.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));

        jLabel3.setFont(new java.awt.Font("Rockwell Condensed", 1, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(54, 90, 90));
        jLabel3.setText("Adresse E-mail :");

        txtContact.setFont(new java.awt.Font("Rockwell Condensed", 1, 24)); // NOI18N
        txtContact.setForeground(new java.awt.Color(54, 90, 90));

        btnValider.setBackground(new java.awt.Color(51, 153, 0));
        btnValider.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        btnValider.setForeground(new java.awt.Color(255, 255, 255));
        btnValider.setText("Enregistrer");
        btnValider.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnValiderActionPerformed(evt);
            }
        });

        btnAnnuler.setBackground(new java.awt.Color(204, 0, 0));
        btnAnnuler.setFont(new java.awt.Font("Segoe UI Black", 1, 18)); // NOI18N
        btnAnnuler.setForeground(new java.awt.Color(255, 255, 255));
        btnAnnuler.setText("Annuler");
        btnAnnuler.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAnnulerActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Perpetua Titling MT", 1, 36)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(243, 64, 64));
        jLabel5.setText("Modifier un membre");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 380, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtNom, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(90, 90, 90)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(cbSexe, javax.swing.GroupLayout.PREFERRED_SIZE, 204, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(100, 100, 100)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(spnAge, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(130, 130, 130)
                        .addComponent(btnValider, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(50, 50, 50)
                        .addComponent(btnAnnuler, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtContact, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(37, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 456, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(225, 225, 225))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(txtNom, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(22, 22, 22)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel1)
                            .addComponent(cbSexe, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(31, 31, 31)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addComponent(spnAge, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(42, 42, 42)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(txtContact, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(68, 68, 68)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnValider, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnAnnuler, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(15, 15, 15))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnValiderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnValiderActionPerformed
       modifierMembre();
    }//GEN-LAST:event_btnValiderActionPerformed

    private void btnAnnulerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnnulerActionPerformed
        revenirListeMembres();
    }//GEN-LAST:event_btnAnnulerActionPerformed

 private void revenirListeMembres() {
        // Retour au panel MembresPanel
        java.awt.Container parent = this.getParent();
        parent.removeAll();
        parent.add(new MembresPanel());
        parent.revalidate();
        parent.repaint();
    }
private void chargerDonneesMembre() {
    try (Connection conn = DatabaseConnection.getConnection()) {
        String sql = "SELECT nom, sexe, age, contact FROM MEMBRE WHERE idpers = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, membreId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    txtNom.setText(rs.getString("nom"));
                    cbSexe.setSelectedItem(rs.getString("sexe"));
                    
                    // Chargement de l'âge avec validation
                    int age = rs.getInt("age");
                    if (age < 0) age = 0; // Valeur minimale
                    
                    spnAge.setValue(age);
                    
                    // Forcer la validation de la valeur
                    try {
                        spnAge.commitEdit();
                    } catch (java.text.ParseException e) {
                        System.err.println("Erreur de validation du spinner: " + e.getMessage());
                    }
                    
                    txtContact.setText(rs.getString("contact"));
                }
            }
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, 
            "Erreur de chargement des données: " + e.getMessage(), 
            "Erreur", 
            JOptionPane.ERROR_MESSAGE);
    }
}
                                         

private void modifierMembre() {
    // Validation des champs
    if (txtNom.getText().trim().isEmpty() || txtContact.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, 
            "Veuillez remplir tous les champs obligatoires", 
            "Erreur", 
            JOptionPane.ERROR_MESSAGE);
        return;
    }

    try (Connection conn = DatabaseConnection.getConnection()) {
        conn.setAutoCommit(false); // Désactiver l'auto-commit
        
        String sql = "UPDATE MEMBRE SET nom = ?, sexe = ?, age = ?, contact = ? WHERE idpers = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            // Récupérer la valeur de l'âge avec validation
            int age;
            try {
                age = (Integer)spnAge.getValue();
            } catch (Exception e) {
                age = 0; // Valeur par défaut en cas d'erreur
            }
            
            stmt.setString(1, txtNom.getText().trim());
            stmt.setString(2, cbSexe.getSelectedItem().toString());
            stmt.setInt(3, age);
            stmt.setString(4, txtContact.getText().trim());
            stmt.setString(5, membreId);
            
            int rowsUpdated = stmt.executeUpdate();
            
            if (rowsUpdated > 0) {
                conn.commit(); // Valider la transaction
                JOptionPane.showMessageDialog(this, 
                    "Membre modifié avec succès", 
                    "Succès", 
                    JOptionPane.INFORMATION_MESSAGE);
                
                // Optionnel: retour à la liste
                revenirListeMembres();
            } else {
                conn.rollback();
                JOptionPane.showMessageDialog(this, 
                    "Aucune modification effectuée", 
                    "Information", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, 
            "Erreur lors de la modification: " + e.getMessage(), 
            "Erreur", 
            JOptionPane.ERROR_MESSAGE);
    }
}


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAnnuler;
    private javax.swing.JButton btnValider;
    private javax.swing.JComboBox<String> cbSexe;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JSpinner spnAge;
    private javax.swing.JTextField txtContact;
    private javax.swing.JTextField txtNom;
    // End of variables declaration//GEN-END:variables
}
