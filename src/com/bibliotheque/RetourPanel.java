/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.bibliotheque;

import java.awt.Component;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.*;
import javax.swing.DefaultListCellRenderer;
import com.toedter.calendar.JDateChooser;
import com.bibliotheque.utils.DatabaseConnection;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class RetourPanel extends javax.swing.JPanel {  


    public RetourPanel() {
        initComponents();
        configurerComposants();
        chargerPretsEnCours();
    }

    private void configurerComposants() {
        dateRetour.setDate(new Date());
        
        cmbPretsEnCours.addActionListener(e -> {
            String selected = (String) cmbPretsEnCours.getSelectedItem();
            if (selected != null) {
                String details = (String) cmbPretsEnCours.getClientProperty(selected);
                lblDetailsPret.setText(details != null ? details : "");
                chargerLivresDuPret(selected.split(" - ")[0]);
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel5 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        listLivresPretes = new javax.swing.JList<>();
        lblPanier = new javax.swing.JLabel();
        cmbPretsEnCours = new javax.swing.JComboBox<>();
        dateRetour = new com.toedter.calendar.JDateChooser();
        jLabel9 = new javax.swing.JLabel();
        btnValiderRetour = new javax.swing.JButton();
        lblDetailsPret = new javax.swing.JLabel();

        jLabel5.setFont(new java.awt.Font("Perpetua Titling MT", 1, 36)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(243, 64, 64));
        jLabel5.setText("Rendre un livre");

        listLivresPretes.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane1.setViewportView(listLivresPretes);

        lblPanier.setFont(new java.awt.Font("Rockwell Condensed", 1, 24)); // NOI18N
        lblPanier.setForeground(new java.awt.Color(54, 90, 90));
        lblPanier.setText("Listes des livres preter");

        cmbPretsEnCours.setFont(new java.awt.Font("Rockwell Condensed", 1, 24)); // NOI18N
        cmbPretsEnCours.setForeground(new java.awt.Color(54, 90, 90));
        cmbPretsEnCours.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbPretsEnCoursActionPerformed(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Rockwell Condensed", 1, 24)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(54, 90, 90));
        jLabel9.setText("Date de retour :");

        btnValiderRetour.setBackground(new java.awt.Color(51, 153, 0));
        btnValiderRetour.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        btnValiderRetour.setForeground(new java.awt.Color(255, 255, 255));
        btnValiderRetour.setText("Valider");
        btnValiderRetour.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnValiderRetourActionPerformed(evt);
            }
        });

        lblDetailsPret.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblDetailsPret.setForeground(new java.awt.Color(54, 90, 90));
        lblDetailsPret.setText("jLabel1");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(282, 282, 282)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 360, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(44, 44, 44)
                        .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 164, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(27, 27, 27)
                        .addComponent(dateRetour, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(156, 156, 156)
                        .addComponent(btnValiderRetour, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblDetailsPret))
                    .addComponent(cmbPretsEnCours, javax.swing.GroupLayout.PREFERRED_SIZE, 469, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 99, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(lblPanier, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(102, 102, 102))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblPanier)
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 255, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(cmbPretsEnCours, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(29, 29, 29)
                        .addComponent(lblDetailsPret)
                        .addGap(40, 40, 40)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(dateRetour, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel9))
                        .addGap(78, 78, 78)
                        .addComponent(btnValiderRetour, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(105, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void cmbPretsEnCoursActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbPretsEnCoursActionPerformed
    //
    }//GEN-LAST:event_cmbPretsEnCoursActionPerformed


    private void btnValiderRetourActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnValiderRetourActionPerformed
   if (!validerSelections()) return;
        
        int confirm = JOptionPane.showConfirmDialog(this,
            "Confirmez-vous le retour de tous les livres de ce prêt?",
            "Confirmation", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            enregistrerRetour();
        }

    }//GEN-LAST:event_btnValiderRetourActionPerformed

      private boolean validerSelections() {
        if (cmbPretsEnCours.getSelectedItem() == null) {
            afficherErreur("Veuillez sélectionner un prêt à retourner");
            return false;
        }
        
        if (dateRetour.getDate() == null) {
            afficherErreur("Veuillez sélectionner une date de retour");
            return false;
        }
        
        return true;
    }

    private void chargerPretsEnCours() {
        cmbPretsEnCours.removeAllItems();
        lblDetailsPret.setText("");
        
        String query = "SELECT p.id_pret, m.nom, p.date_pret, p.date_retour_prevue, " +
                      "p.statut, DATEDIFF(CURDATE(), p.date_retour_prevue) AS jours_retard " +
                      "FROM PRET p " +
                      "JOIN MEMBRE m ON p.id_membre = m.idpers " +
                      "WHERE p.statut = 'EN_COURS' OR (p.statut = 'EN_RETARD' AND p.date_retour_effectif IS NULL) " +
                      "ORDER BY p.date_retour_prevue ASC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
             
            ResultSet rs = stmt.executeQuery();
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            
            while (rs.next()) {
                String idPret = rs.getString("id_pret");
                String nomMembre = rs.getString("nom");
                String itemCombo = String.format("%s - %s", idPret, nomMembre);
                cmbPretsEnCours.addItem(itemCombo);
                
                String details = String.format(
                    "<html>Date prêt: %s<br>Retour prévu: %s<br>Statut: %s%s</html>",
                    sdf.format(rs.getDate("date_pret")),
                    sdf.format(rs.getDate("date_retour_prevue")),
                    rs.getString("statut"),
                    rs.getInt("jours_retard") > 0 ? 
                        String.format(" (Retard: +%d jours)", rs.getInt("jours_retard")) : ""
                );
                
                cmbPretsEnCours.putClientProperty(itemCombo, details);
            }
        } catch (SQLException e) {
            afficherErreurBD("Erreur lors du chargement des prêts", e);
        }
    }

    private void chargerLivresDuPret(String idPret) {
        DefaultListModel<String> model = new DefaultListModel<>();
        
        String query = "SELECT l.idlivre, l.designation, pi.quantite " +
                      "FROM PRET_ITEM pi " +
                      "JOIN LIVRE l ON pi.id_livre = l.idlivre " +
                      "WHERE pi.id_pret = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
             
            stmt.setString(1, idPret);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                String livreInfo = String.format("%s - %s (Quantité: %d)",
                    rs.getString("idlivre"),
                    rs.getString("designation"),
                    rs.getInt("quantite"));
                model.addElement(livreInfo);
            }
        } catch (SQLException e) {
            afficherErreurBD("Erreur lors du chargement des livres", e);
        }
        
        listLivresPretes.setModel(model);
    }

    private void enregistrerRetour() {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false);
            
            // 1. Récupérer l'ID du prêt
            String selectedItem = (String) cmbPretsEnCours.getSelectedItem();
            String idPret = selectedItem.split(" - ")[0];
            
            // 2. Mettre à jour le prêt (date retour + statut)
            String updatePretSql = "UPDATE PRET SET date_retour_effectif = ?, statut = 'RETOURNE' WHERE id_pret = ?";
            try (PreparedStatement stmt = conn.prepareStatement(updatePretSql)) {
                stmt.setDate(1, new java.sql.Date(dateRetour.getDate().getTime()));
                stmt.setString(2, idPret);
                stmt.executeUpdate();
            }
            
            // 3. Restocker tous les livres du prêt
            String updateStockSql = "UPDATE LIVRE l " +
                                  "JOIN PRET_ITEM pi ON l.idlivre = pi.id_livre " +
                                  "SET l.exemplaire = l.exemplaire + pi.quantite " +
                                  "WHERE pi.id_pret = ?";
            try (PreparedStatement stmt = conn.prepareStatement(updateStockSql)) {
                stmt.setString(1, idPret);
                stmt.executeUpdate();
            }
            
            conn.commit();
            
            JOptionPane.showMessageDialog(this,
                "Retour enregistré avec succès!\nTous les livres ont été restockés.",
                "Succès", JOptionPane.INFORMATION_MESSAGE);
            
            // Rafraîchir l'affichage
            chargerPretsEnCours();
            listLivresPretes.setModel(new DefaultListModel<>());
            
        } catch (SQLException e) {
            if (conn != null) {
                try { conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            }
            JOptionPane.showMessageDialog(this, 
                "Erreur lors de l'enregistrement du retour: " + e.getMessage(),
                "Erreur", JOptionPane.ERROR_MESSAGE);
        } finally {
            if (conn != null) {
                try { 
                    conn.setAutoCommit(true); 
                    conn.close(); 
                } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }

    private void afficherErreur(String message) {
        JOptionPane.showMessageDialog(this, message, "Erreur", JOptionPane.ERROR_MESSAGE);
    }

    private void afficherErreurBD(String message, SQLException e) {
        JOptionPane.showMessageDialog(this, 
            message + ": " + e.getMessage(),
            "Erreur BD", JOptionPane.ERROR_MESSAGE);
    }






    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnValiderRetour;
    private javax.swing.JComboBox<String> cmbPretsEnCours;
    private com.toedter.calendar.JDateChooser dateRetour;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDetailsPret;
    private javax.swing.JLabel lblPanier;
    private javax.swing.JList<String> listLivresPretes;
    // End of variables declaration//GEN-END:variables
}

