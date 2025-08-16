/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.bibliotheque;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Calendar;

import javax.swing.DefaultListModel;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.event.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import com.toedter.calendar.JDateChooser;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

import com.bibliotheque.utils.DatabaseConnection; // Votre classe de connexion
import com.bibliotheque.ItemPret; // Votre modèle d'item de prêt
import com.bibliotheque.utils.PdfGenerator;
import java.io.File;
import java.text.SimpleDateFormat;

public class PretPanel extends javax.swing.JPanel {

     private DefaultListModel<ItemPret> panierModel;


    public PretPanel() {
       initComponents();
        panierModel = new DefaultListModel<>();
        configureListPanier();
        
        // Initialisation
        dateChooserPret.setDate(new Date());
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, 14);
        dateChooserRetour.setDate(cal.getTime());
        
        chargerMembres();
        chargerLivresDisponibles();
        
        // Écouteurs
        cmbLivres.addActionListener(e -> updateStockDisplay());
        dateChooserPret.addPropertyChangeListener("date", e -> updateDateRetour());
        btnAjouter.addActionListener(e -> ajouterLivreAuPanier());
        //btnRetirer.addActionListener(e -> retirerLivreDuPanier());
        btnVider.addActionListener(e -> viderPanier());
        btnValider.addActionListener(e -> validerPret());
    }


    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel5 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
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
        jPanel2 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        cmbMembres = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        dateChooserPret = new com.toedter.calendar.JDateChooser();
        lblTotal = new javax.swing.JLabel();
        dateChooserRetour = new com.toedter.calendar.JDateChooser();
        jLabel9 = new javax.swing.JLabel();
        btnValider = new javax.swing.JButton();

        setLayout(null);

        jLabel5.setFont(new java.awt.Font("Perpetua Titling MT", 1, 36)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(243, 64, 64));
        jLabel5.setText("Preter un livre");
        add(jLabel5);
        jLabel5.setBounds(270, 0, 360, 71);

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

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(67, 67, 67)
                        .addComponent(jLabel2))
                    .addComponent(cmbLivres, javax.swing.GroupLayout.PREFERRED_SIZE, 295, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(lblStock, javax.swing.GroupLayout.PREFERRED_SIZE, 261, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(56, 56, 56)
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(76, 76, 76)
                        .addComponent(spnQuantite, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnAjouter)))
                .addContainerGap(15, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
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

        add(jPanel1);
        jPanel1.setBounds(0, 59, 310, 443);

        listPanier.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane1.setViewportView(listPanier);

        add(jScrollPane1);
        jScrollPane1.setBounds(310, 150, 270, 255);

        lblPanier.setFont(new java.awt.Font("Rockwell Condensed", 1, 24)); // NOI18N
        lblPanier.setForeground(new java.awt.Color(54, 90, 90));
        lblPanier.setText("PANIER ( 0 article )");
        add(lblPanier);
        lblPanier.setBounds(330, 100, 199, 29);

        btnVider.setBackground(new java.awt.Color(153, 0, 0));
        btnVider.setFont(new java.awt.Font("Segoe UI Black", 1, 14)); // NOI18N
        btnVider.setForeground(new java.awt.Color(255, 255, 255));
        btnVider.setText("Vider le liste ");
        add(btnVider);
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

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(142, 142, 142)
                .addComponent(jLabel4)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap(24, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cmbMembres, javax.swing.GroupLayout.PREFERRED_SIZE, 334, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(79, 79, 79)
                        .addComponent(lblTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 164, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(dateChooserRetour, javax.swing.GroupLayout.DEFAULT_SIZE, 157, Short.MAX_VALUE)
                            .addComponent(dateChooserPret, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnValider, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(107, 107, 107))
            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel2Layout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 164, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(184, Short.MAX_VALUE)))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cmbMembres, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel7)
                    .addComponent(dateChooserPret, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addComponent(dateChooserRetour, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblTotal)
                .addGap(29, 29, 29)
                .addComponent(btnValider, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(31, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                    .addContainerGap(181, Short.MAX_VALUE)
                    .addComponent(jLabel9)
                    .addGap(161, 161, 161)))
        );

        add(jPanel2);
        jPanel2.setBounds(580, 90, 364, 371);
    }// </editor-fold>//GEN-END:initComponents
  private void configureListPanier() {
        listPanier.setModel(new AbstractListModel<String>() {
        @Override
        public int getSize() {
            return panierModel.size();
        }

        @Override
        public String getElementAt(int index) {
            ItemPret item = panierModel.getElementAt(index);
            return item.getTitre() + " (x" + item.getQuantite() + ")";
        }
    });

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

  // --- Gestion du panier ---
    private void ajouterLivreAuPanier() {
        if (cmbLivres.getSelectedItem() == null) return;
        
        String selected = (String) cmbLivres.getSelectedItem();
        String[] parts = selected.split(" - ");
        String idLivre = parts[0];
        String titre = parts[1];
        int quantite = (int) spnQuantite.getValue();
        int stock = (Integer) cmbLivres.getClientProperty(idLivre);
        
        if (quantite > stock) {
            JOptionPane.showMessageDialog(this, "Stock insuffisant !");
            return;
        }
        
        // Mise à jour si existe déjà
        for (int i = 0; i < panierModel.size(); i++) {
            ItemPret item = panierModel.getElementAt(i);
            if (item.getIdLivre().equals(idLivre)) {
                item.setQuantite(item.getQuantite() + quantite);
                panierModel.set(i, item);
                mettreAJourAffichagePanier(idLivre, stock - quantite);
                return;
            }
        }
        
        // Nouvel item
        panierModel.addElement(new ItemPret(idLivre, titre, quantite));
        mettreAJourAffichagePanier(idLivre, stock - quantite);
    }

     private void mettreAJourAffichagePanier(String idLivre, int nouveauStock) {
        cmbLivres.putClientProperty(idLivre, nouveauStock);
        updateStockDisplay();
        firePanierChanged();
        updatePanierTotal();
    }

     

       private void viderPanier() {
        for (int i = 0; i < panierModel.size(); i++) {
            ItemPret item = panierModel.getElementAt(i);
            restockerLivre(item.getIdLivre(), item.getQuantite());
        }
        panierModel.clear();
        firePanierChanged();
        updatePanierTotal();
    }

       // --- Gestion des données ---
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
    
    private void chargerLivresDisponibles() {
        cmbLivres.removeAllItems();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                 "SELECT idlivre, designation, exemplaire FROM LIVRE WHERE exemplaire > 0");
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                String item = rs.getString("idlivre") + " - " + rs.getString("designation");
                cmbLivres.addItem(item);
                cmbLivres.putClientProperty(rs.getString("idlivre"), rs.getInt("exemplaire"));
            }
            
            updateStockDisplay();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erreur chargement livres: " + e.getMessage());
        }
    }
    
    private void updateStockDisplay() {
        if (cmbLivres.getSelectedItem() != null) {
            String selected = (String) cmbLivres.getSelectedItem();
            String idLivre = selected.split(" - ")[0];
            Integer stock = (Integer) cmbLivres.getClientProperty(idLivre);
            lblStock.setText("Stock : " + stock);
            
            SpinnerNumberModel model = (SpinnerNumberModel) spnQuantite.getModel();
            model.setMaximum(Math.max(1, stock));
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
    
    private void restockerLivre(String idLivre, int quantite) {
        for (int i = 0; i < cmbLivres.getItemCount(); i++) {
            String item = (String) cmbLivres.getItemAt(i);
            if (item.startsWith(idLivre + " - ")) {
                int currentStock = (Integer) cmbLivres.getClientProperty(idLivre);
                cmbLivres.putClientProperty(idLivre, currentStock + quantite);
                updateStockDisplay();
                break;
            }
        }
    }

      // --- Gestion des prêts ---
   private void validerPret() {
    try {
        // 1. Validation du prêt (votre code existant)
        String idMembre = ((String) cmbMembres.getSelectedItem()).split(" - ")[0];
        List<ItemPret> items = Collections.list(panierModel.elements());
        enregistrerPret(idMembre, items);

        // 2. Génération du PDF
        String pdfPath = genererReçu(idMembre, items);
        
        // 3. Confirmation à l'utilisateur
        JOptionPane.showMessageDialog(this, 
            "Prêt enregistré !\nReçu généré : " + pdfPath,
            "Succès", JOptionPane.INFORMATION_MESSAGE);
        
        // 4. Option : Ouvrir le PDF automatiquement
        Desktop.getDesktop().open(new File(pdfPath));

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this,
            "Erreur : " + e.getMessage(),
            "Erreur", JOptionPane.ERROR_MESSAGE);
    }
}

private String genererReçu(String idMembre, List<ItemPret> items) throws Exception {
    // 1. Récupérer les infos du membre (depuis la BDD)
    String[] infosMembre = getInfosMembre(idMembre); 
    
    // 2. Créer un nom de fichier unique
    String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
    String pdfPath = "pdf/Reçu_" + timestamp + ".pdf";
    
    // 3. Générer le PDF
   PdfGenerator.generatePretReceipt(idMembre, items, dateChooserPret.getDate(), pdfPath);
    
    return pdfPath;
}
    
private String[] getInfosMembre(String idMembre) {
    String[] infos = new String[4]; // [nom, âge, sexe, contact]
    
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(
             "SELECT nom, age, sexe, contact FROM membre WHERE idpers = ?")) {
        
        stmt.setString(1, idMembre);
        
        try (ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                infos[0] = rs.getString("nom");
                infos[1] = String.valueOf(rs.getInt("age"));
                infos[2] = rs.getString("sexe");
                infos[3] = rs.getString("contact");
            } else {
                throw new SQLException("Aucun membre trouvé avec l'ID: " + idMembre);
            }
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, 
            "Erreur récupération infos membre: " + e.getMessage(),
            "Erreur BD", JOptionPane.ERROR_MESSAGE);
        return null;
    }
    
    return infos;
}
    private void enregistrerPret(String idMembre, List<ItemPret> items) throws SQLException {
    Connection conn = null;
    try {
        conn = DatabaseConnection.getConnection();
        conn.setAutoCommit(false);
        
        // En-tête du prêt
        String idPret = "PRET_" + System.currentTimeMillis();
        try (PreparedStatement stmt = conn.prepareStatement(
                "INSERT INTO PRET (id_pret, id_membre, date_pret, date_retour_prevue, statut) " +
                "VALUES (?, ?, ?, ?, 'EN_COURS')")) {
            stmt.setString(1, idPret);
            stmt.setString(2, idMembre);
            stmt.setTimestamp(3, new java.sql.Timestamp(dateChooserPret.getDate().getTime()));
            stmt.setDate(4, new java.sql.Date(dateChooserRetour.getDate().getTime()));
            stmt.executeUpdate();
        }
        
        // Items du prêt et mise à jour du stock
        try (PreparedStatement stmtItem = conn.prepareStatement(
                "INSERT INTO PRET_ITEM (id_pret, id_livre, quantite) VALUES (?, ?, ?)");
             PreparedStatement stmtStock = conn.prepareStatement(
                "UPDATE LIVRE SET exemplaire = exemplaire - ? WHERE idlivre = ?")) {
            
            for (ItemPret item : items) {
                stmtItem.setString(1, idPret);
                stmtItem.setString(2, item.getIdLivre());
                stmtItem.setInt(3, item.getQuantite());
                stmtItem.addBatch();
                
                stmtStock.setInt(1, item.getQuantite());
                stmtStock.setString(2, item.getIdLivre());
                stmtStock.addBatch();
            }
            
            stmtItem.executeBatch();
            stmtStock.executeBatch();
        }
        
        conn.commit();
    } catch (SQLException e) {
        if (conn != null) conn.rollback();
        throw e;
    } finally {
        if (conn != null) conn.close();
    }
}
    
    private void resetForm() {
        panierModel.clear();
        firePanierChanged();
        chargerLivresDisponibles();
        updatePanierTotal();
        spnQuantite.setValue(1);
    }
    
    private void updateDateRetour() {
        Calendar cal = Calendar.getInstance();
        cal.setTime(dateChooserPret.getDate());
        cal.add(Calendar.DAY_OF_MONTH, 14);
        dateChooserRetour.setDate(cal.getTime());
    }

    public void marquerCommeRetourne(String idPret, boolean partiel) throws SQLException {
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(
             "UPDATE PRET SET date_retour_effectif = ?, statut = ? WHERE id_pret = ?")) {
        
        stmt.setDate(1, new java.sql.Date(new Date().getTime()));
        stmt.setString(2, partiel ? "EN_COURS" : "RETOURNE");
        stmt.setString(3, idPret);
        
        stmt.executeUpdate();
    }
}
  
    private void btnAjouterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAjouterActionPerformed
       //

    }//GEN-LAST:event_btnAjouterActionPerformed



    private void cmbLivresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbLivresActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbLivresActionPerformed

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
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblPanier;
    private javax.swing.JLabel lblStock;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JList<String> listPanier;
    private javax.swing.JSpinner spnQuantite;
    // End of variables declaration//GEN-END:variables

   
}
