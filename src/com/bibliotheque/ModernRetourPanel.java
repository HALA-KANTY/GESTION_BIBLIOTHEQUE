/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.bibliotheque;

import com.bibliotheque.utils.DatabaseConnection;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import com.toedter.calendar.JDateChooser;

public class ModernRetourPanel extends JPanel {
    private JComboBox<String> cmbPretsEnCours;
    private JList<String> listLivresPretes;
    private JLabel lblDetailsPret;
    private JDateChooser dateRetour;
    private JButton btnValiderRetour;
    
    // Couleurs modernes
    private final Color PRIMARY_COLOR = new Color(54, 90, 90);
    private final Color SECONDARY_COLOR = new Color(246, 248, 252);
    private final Color ACCENT_COLOR = new Color(0, 150, 136);
    private final Color WARNING_COLOR = new Color(220, 50, 50);
    private final Color TEXT_PRIMARY = new Color(60, 60, 60);
    private final Color TEXT_SECONDARY = new Color(120, 120, 120);

    public ModernRetourPanel() {
        initUI();
        configurerComposants();
        chargerPretsEnCours();
    }

    private void initUI() {
        setLayout(new BorderLayout());
        setBackground(SECONDARY_COLOR);
        setBorder(new EmptyBorder(20, 20, 20, 20));

        // Panel de titre
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        titlePanel.setBackground(SECONDARY_COLOR);
        
        JLabel titleLabel = new JLabel("Rendre un livre");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titleLabel.setForeground(PRIMARY_COLOR);
        titlePanel.add(titleLabel);
        
        add(titlePanel, BorderLayout.NORTH);

        // Panel principal avec les composants
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(SECONDARY_COLOR);
        mainPanel.setBorder(new EmptyBorder(20, 0, 0, 0));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Combo box des prêts en cours
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        JLabel lblPrets = new JLabel("Prêts en cours:");
        lblPrets.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblPrets.setForeground(TEXT_PRIMARY);
        mainPanel.add(lblPrets, gbc);

        gbc.gridy = 1;
        cmbPretsEnCours = new JComboBox<>();
        cmbPretsEnCours.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        cmbPretsEnCours.setPreferredSize(new Dimension(400, 35));
        mainPanel.add(cmbPretsEnCours, gbc);

        // Détails du prêt
        gbc.gridy = 2;
        lblDetailsPret = new JLabel();
        lblDetailsPret.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblDetailsPret.setForeground(TEXT_SECONDARY);
        lblDetailsPret.setBorder(new EmptyBorder(5, 5, 5, 5));
        mainPanel.add(lblDetailsPret, gbc);

        // Date de retour
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        JLabel lblDateRetour = new JLabel("Date de retour:");
        lblDateRetour.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblDateRetour.setForeground(TEXT_PRIMARY);
        mainPanel.add(lblDateRetour, gbc);

        gbc.gridx = 1;
        dateRetour = new JDateChooser();
        dateRetour.setDateFormatString("dd/MM/yyyy");
        dateRetour.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        dateRetour.setPreferredSize(new Dimension(150, 35));
        dateRetour.setDate(new Date());
        mainPanel.add(dateRetour, gbc);

        // Bouton Valider
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        btnValiderRetour = new JButton("Valider le retour");
        btnValiderRetour.setBackground(ACCENT_COLOR);
        btnValiderRetour.setForeground(Color.WHITE);
        btnValiderRetour.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnValiderRetour.setBorder(new EmptyBorder(10, 30, 10, 30));
        btnValiderRetour.setFocusPainted(false);
        btnValiderRetour.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        mainPanel.add(btnValiderRetour, gbc);

        // Panel pour la liste des livres
        JPanel listPanel = new JPanel(new BorderLayout());
        listPanel.setBackground(SECONDARY_COLOR);
        listPanel.setBorder(new EmptyBorder(0, 20, 0, 0));

        JLabel lblListeLivres = new JLabel("Livres empruntés");
        lblListeLivres.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblListeLivres.setForeground(TEXT_PRIMARY);
        lblListeLivres.setBorder(new EmptyBorder(0, 0, 10, 0));
        listPanel.add(lblListeLivres, BorderLayout.NORTH);

        listLivresPretes = new JList<>();
        listLivresPretes.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        listLivresPretes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane scrollPane = new JScrollPane(listLivresPretes);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.setPreferredSize(new Dimension(300, 400));
        listPanel.add(scrollPane, BorderLayout.CENTER);

        // Ajout des panels principaux
        JPanel contentPanel = new JPanel(new BorderLayout(30, 0));
        contentPanel.setBackground(SECONDARY_COLOR);
        contentPanel.add(mainPanel, BorderLayout.CENTER);
        contentPanel.add(listPanel, BorderLayout.EAST);

        add(contentPanel, BorderLayout.CENTER);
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
        
        btnValiderRetour.addActionListener(e -> {
            if (!validerSelections()) return;
            
            int confirm = JOptionPane.showConfirmDialog(this,
                "Confirmez-vous le retour de tous les livres de ce prêt?",
                "Confirmation", JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                enregistrerRetour();
            }
        });
    }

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
                    "<html><b>Date prêt:</b> %s<br><b>Retour prévu:</b> %s<br><b>Statut:</b> %s%s</html>",
                    sdf.format(rs.getDate("date_pret")),
                    sdf.format(rs.getDate("date_retour_prevue")),
                    rs.getString("statut"),
                    rs.getInt("jours_retard") > 0 ? 
                        String.format(" <font color='#DC3232'>(Retard: +%d jours)</font>", rs.getInt("jours_retard")) : ""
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
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
