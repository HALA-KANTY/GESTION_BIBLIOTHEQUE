/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.bibliotheque;

import com.bibliotheque.utils.DatabaseConnection;
import java.sql.*;
import java.util.*;
import javax.swing.*;
import com.toedter.calendar.JDateChooser;

public class ModifierPretPanel extends javax.swing.JPanel {

   private DefaultListModel<ItemPret> panierModel;
    private String idPret;
    

    public ModifierPretPanel(String idPret) {
        this.idPret = idPret;
        initComponents(); // Généré par NetBeans
        configurerInterface();
        chargerDonneesPret();
    }


   private void configurerInterface() {
        // 1. Adapter les libellés
        jLabel5.setText("MODIFICATION DE PRÊT");
        
        // 2. Désactiver les composants non nécessaires
        cmbLivres.setEnabled(false);
        spnQuantite.setEnabled(false);
        btnAjouter.setEnabled(false);
        btnVider.setEnabled(false);
        
        // 3. Renommer les boutons
        btnValider.setText("Enregistrer modifications");
    }
   
    private void chargerDonneesPret() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            // 1. Charger les membres (comme dans PretPanel)
            chargerMembres();
            
            // 2. Charger les infos du prêt
            try (PreparedStatement stmt = conn.prepareStatement(
                    "SELECT p.id_membre, p.date_pret, p.date_retour_prevue, " +
                    "m.nom FROM PRET p JOIN MEMBRE m ON p.id_membre = m.idpers " +
                    "WHERE p.id_pret = ?")) {
                
                stmt.setString(1, idPret);
                ResultSet rs = stmt.executeQuery();
                
                if (rs.next()) {
                    // Sélectionner le membre dans la comboBox
                    cmbMembres.setSelectedItem(rs.getString("id_membre") + " - " + rs.getString("nom"));
                    
                    // Définir les dates
                    dateChooserPret.setDate(rs.getDate("date_pret"));
                    dateChooserRetour.setDate(rs.getDate("date_retour_prevue"));
                }
            }
            
            // 3. Charger les livres du prêt dans le "panier"
            chargerLivresPret(conn);
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erreur chargement: " + e.getMessage());
        }
    }
    
 private void chargerLivresPret(Connection conn) throws SQLException {
        panierModel.clear();
        
        try (PreparedStatement stmt = conn.prepareStatement(
                "SELECT l.idlivre, l.designation, pi.quantite " +
                "FROM PRET_ITEM pi JOIN LIVRE l ON pi.id_livre = l.idlivre " +
                "WHERE pi.id_pret = ?")) {
            
            stmt.setString(1, idPret);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                panierModel.addElement(new ItemPret(
                    rs.getString("idlivre"),
                    rs.getString("designation"),
                    rs.getInt("quantite")
                ));
            }
        }
        
        firePanierChanged();
        updatePanierTotal();
    }
private void firePanierChanged() {
    // Sauvegarder la sélection actuelle
    int selectedIndex = listPanier.getSelectedIndex();
    
    // Créer un modèle compatible avec JList<String>
    DefaultListModel<String> tempModel = new DefaultListModel<>();
    for (int i = 0; i < panierModel.size(); i++) {
        ItemPret item = panierModel.getElementAt(i);
        tempModel.addElement(item.getTitre() + " (x" + item.getQuantite() + ")");
    }
    
    listPanier.setModel(tempModel);
    
    // Restaurer la sélection
    if (selectedIndex >= 0 && selectedIndex < listPanier.getModel().getSize()) {
        listPanier.setSelectedIndex(selectedIndex);
    }
}
 
private void updatePanierTotal() {
        int total = panierModel.size();
        int quantiteTotale = 0;
        
        for (int i = 0; i < total; i++) {
            quantiteTotale += panierModel.getElementAt(i).getQuantite();
        }
        
        lblPanier.setText("PANIER (" + total + " article(s))");
        lblTotal.setText("Total : " + quantiteTotale + " livre(s)");
    }
    
 private void chargerMembres() {
        cmbMembres.removeAllItems();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT idpers, nom FROM MEMBRE");
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                cmbMembres.addItem(rs.getString("idpers") + " - " + rs.getString("nom"));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erreur chargement membres: " + e.getMessage());
        }
    }
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        cmbLivres = new javax.swing.JComboBox<>();
        lblStock = new javax.swing.JLabel();
        spnQuantite = new javax.swing.JSpinner();
        btnAjouter = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        listPanier = new javax.swing.JList<>();
        lblPanier = new javax.swing.JLabel();
        btnVider = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        cmbMembres = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        dateChooserPret = new com.toedter.calendar.JDateChooser();
        lblTotal = new javax.swing.JLabel();
        dateChooserRetour = new com.toedter.calendar.JDateChooser();
        jLabel9 = new javax.swing.JLabel();
        btnValider = new javax.swing.JButton();

        jPanel1.setLayout(null);

        jLabel5.setFont(new java.awt.Font("Perpetua Titling MT", 1, 36)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(243, 64, 64));
        jLabel5.setText("Modifier  preter");
        jPanel1.add(jLabel5);
        jLabel5.setBounds(280, 0, 390, 71);

        jLabel2.setFont(new java.awt.Font("Rockwell Condensed", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(54, 90, 90));
        jLabel2.setText("Livre disponible ");

        cmbLivres.setFont(new java.awt.Font("Rockwell Condensed", 1, 24)); // NOI18N
        cmbLivres.setForeground(new java.awt.Color(54, 90, 90));
        cmbLivres.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbLivresActionPerformed(evt);
            }
        });

        lblStock.setFont(new java.awt.Font("Rockwell Condensed", 1, 24)); // NOI18N
        lblStock.setForeground(new java.awt.Color(54, 90, 90));
        lblStock.setText("Stock disponible : ");

        spnQuantite.setFont(new java.awt.Font("Rockwell Condensed", 1, 24)); // NOI18N

        btnAjouter.setBackground(new java.awt.Color(51, 153, 0));
        btnAjouter.setFont(new java.awt.Font("Rockwell Condensed", 1, 24)); // NOI18N
        btnAjouter.setForeground(new java.awt.Color(255, 255, 255));
        btnAjouter.setText("Ajouter au liste de pret");
        btnAjouter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAjouterActionPerformed(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Rockwell Condensed", 1, 24)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(54, 90, 90));
        jLabel6.setText("Quantité preter ");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(67, 67, 67)
                        .addComponent(jLabel2))
                    .addComponent(cmbLivres, javax.swing.GroupLayout.PREFERRED_SIZE, 295, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(lblStock, javax.swing.GroupLayout.PREFERRED_SIZE, 261, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(56, 56, 56)
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(76, 76, 76)
                        .addComponent(spnQuantite, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnAjouter)))
                .addContainerGap(15, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmbLivres, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(lblStock)
                .addGap(40, 40, 40)
                .addComponent(jLabel6)
                .addGap(18, 18, 18)
                .addComponent(spnQuantite, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 71, Short.MAX_VALUE)
                .addComponent(btnAjouter, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(45, 45, 45))
        );

        jPanel1.add(jPanel2);
        jPanel2.setBounds(0, 59, 310, 443);

        listPanier.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane1.setViewportView(listPanier);

        jPanel1.add(jScrollPane1);
        jScrollPane1.setBounds(310, 150, 270, 255);

        lblPanier.setFont(new java.awt.Font("Rockwell Condensed", 1, 24)); // NOI18N
        lblPanier.setForeground(new java.awt.Color(54, 90, 90));
        lblPanier.setText("PANIER ( 0 article )");
        jPanel1.add(lblPanier);
        lblPanier.setBounds(330, 100, 199, 29);

        btnVider.setBackground(new java.awt.Color(153, 0, 0));
        btnVider.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        btnVider.setForeground(new java.awt.Color(255, 255, 255));
        btnVider.setText("Vider le liste ");
        jPanel1.add(btnVider);
        btnVider.setBounds(380, 410, 140, 38);

        jLabel4.setFont(new java.awt.Font("Rockwell Condensed", 1, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(54, 90, 90));
        jLabel4.setText("Membre");

        cmbMembres.setFont(new java.awt.Font("Rockwell Condensed", 1, 24)); // NOI18N
        cmbMembres.setForeground(new java.awt.Color(54, 90, 90));
        cmbMembres.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbMembresActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Rockwell Condensed", 1, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(54, 90, 90));
        jLabel7.setText("Date de Pret :");

        lblTotal.setFont(new java.awt.Font("Rockwell Condensed", 1, 24)); // NOI18N
        lblTotal.setForeground(new java.awt.Color(54, 90, 90));
        lblTotal.setText("Total : 0 livre(s)");

        jLabel9.setFont(new java.awt.Font("Rockwell Condensed", 1, 24)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(54, 90, 90));
        jLabel9.setText("Date de retour :");

        btnValider.setBackground(new java.awt.Color(51, 153, 0));
        btnValider.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        btnValider.setForeground(new java.awt.Color(255, 255, 255));
        btnValider.setText("Valider");
        btnValider.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnValiderActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(142, 142, 142)
                .addComponent(jLabel4)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap(24, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cmbMembres, javax.swing.GroupLayout.PREFERRED_SIZE, 334, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(79, 79, 79)
                        .addComponent(lblTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 164, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(dateChooserRetour, javax.swing.GroupLayout.DEFAULT_SIZE, 157, Short.MAX_VALUE)
                            .addComponent(dateChooserPret, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnValider, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(107, 107, 107))
            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel3Layout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 164, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(184, Short.MAX_VALUE)))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmbMembres, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel7)
                    .addComponent(dateChooserPret, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addComponent(dateChooserRetour, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblTotal)
                .addGap(29, 29, 29)
                .addComponent(btnValider, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(31, Short.MAX_VALUE))
            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                    .addContainerGap(181, Short.MAX_VALUE)
                    .addComponent(jLabel9)
                    .addGap(161, 161, 161)))
        );

        jPanel1.add(jPanel3);
        jPanel3.setBounds(580, 90, 364, 371);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 961, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 961, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 530, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 508, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void cmbLivresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbLivresActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbLivresActionPerformed

    private void btnAjouterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAjouterActionPerformed
        //
    }//GEN-LAST:event_btnAjouterActionPerformed

    private void cmbMembresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbMembresActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbMembresActionPerformed

    private void btnValiderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnValiderActionPerformed
        // Validation

    }//GEN-LAST:event_btnValiderActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAjouter;
    private javax.swing.JButton btnValider;
    private javax.swing.JButton btnVider;
    private javax.swing.JComboBox<String> cmbLivres;
    private javax.swing.JComboBox<String> cmbMembres;
    private com.toedter.calendar.JDateChooser dateChooserPret;
    private com.toedter.calendar.JDateChooser dateChooserRetour;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblPanier;
    private javax.swing.JLabel lblStock;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JList<String> listPanier;
    private javax.swing.JSpinner spnQuantite;
    // End of variables declaration//GEN-END:variables
}
