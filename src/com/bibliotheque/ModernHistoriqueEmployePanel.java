/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.bibliotheque;

import com.bibliotheque.utils.DatabaseConnection;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;

public class ModernHistoriqueEmployePanel extends JPanel {
    private JTable tableEncours;
    private JTable tableRetournes;
    private DefaultTableModel modelEnCours;
    private DefaultTableModel modelRetournes;
    private JComboBox<String> cmbMembres;
    private Map<String, String> membreIds = new HashMap<>();
    
    // Couleurs modernes
    private final Color PRIMARY_COLOR = new Color(54, 90, 90);
    private final Color SECONDARY_COLOR = new Color(246, 248, 252);
    private final Color ACCENT_COLOR = new Color(0, 150, 136);
    private final Color TEXT_PRIMARY = new Color(60, 60, 60);
    private final Color TEXT_SECONDARY = new Color(120, 120, 120);
    private final Color WARNING_COLOR = new Color(231, 76, 60);
    private final Color SUCCESS_COLOR = new Color(46, 204, 113);

    public ModernHistoriqueEmployePanel() {
        initUI();
        initCustomComponents();
        chargerMembres();
    }

    private void initUI() {
        setLayout(new BorderLayout());
        setBackground(SECONDARY_COLOR);
        setBorder(new EmptyBorder(20, 20, 20, 20));

        // Panel de titre et sélection
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(SECONDARY_COLOR);
        topPanel.setBorder(new EmptyBorder(0, 0, 30, 0));

        // Titre
        JLabel titleLabel = new JLabel("Historique des Prêts");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(PRIMARY_COLOR);
        titleLabel.setBorder(new EmptyBorder(0, 0, 15, 0));
        
        // Combo box des membres avec style moderne
        cmbMembres = new JComboBox<>();
        cmbMembres.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        cmbMembres.setForeground(TEXT_PRIMARY);
        cmbMembres.setBackground(Color.WHITE);
        cmbMembres.setBorder(new CompoundBorder(
            new MatteBorder(0, 0, 2, 0, PRIMARY_COLOR),
            new EmptyBorder(8, 15, 8, 15)
        ));
        cmbMembres.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                setFont(new Font("Segoe UI", Font.PLAIN, 16));
                return this;
            }
        });
        cmbMembres.addActionListener(e -> {
            String selected = (String) cmbMembres.getSelectedItem();
            if (selected != null && !selected.equals("Sélectionnez un membre")) {
                String idMembre = membreIds.get(selected);
                if (idMembre != null && !idMembre.isEmpty()) {
                    chargerHistoriqueMembre(idMembre);
                }
            } else {
                modelEnCours.setRowCount(0);
                modelRetournes.setRowCount(0);
            }
        });

        // Organisation du haut de page
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        titlePanel.setBackground(SECONDARY_COLOR);
        titlePanel.add(titleLabel);
        
        JPanel comboPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        comboPanel.setBackground(SECONDARY_COLOR);
        comboPanel.add(new JLabel("Membre: "));
        comboPanel.add(cmbMembres);
        
        topPanel.add(titlePanel, BorderLayout.NORTH);
        topPanel.add(comboPanel, BorderLayout.CENTER);
        add(topPanel, BorderLayout.NORTH);

        // Panel principal avec les deux tableaux
        JPanel mainPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        mainPanel.setBackground(SECONDARY_COLOR);
        mainPanel.setBorder(new EmptyBorder(10, 0, 0, 0));

        // Panel pour les prêts en cours
        JPanel encoursPanel = createTablePanel("Prêts en cours", true);
        tableEncours = (JTable) ((JScrollPane) encoursPanel.getComponent(1)).getViewport().getView();
        
        // Panel pour les prêts retournés
        JPanel retournesPanel = createTablePanel("Prêts retournés", false);
        tableRetournes = (JTable) ((JScrollPane) retournesPanel.getComponent(1)).getViewport().getView();

        mainPanel.add(encoursPanel);
        mainPanel.add(retournesPanel);
        
        add(mainPanel, BorderLayout.CENTER);
    }

    private JPanel createTablePanel(String title, boolean isEnCours) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(SECONDARY_COLOR);
        panel.setBorder(new EmptyBorder(0, 0, 0, 0));

        // Titre du tableau
        JLabel tableTitle = new JLabel(title);
        tableTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        tableTitle.setForeground(PRIMARY_COLOR);
        tableTitle.setBorder(new EmptyBorder(0, 0, 15, 0));
        panel.add(tableTitle, BorderLayout.NORTH);

        // Tableau avec scroll
        JTable table = new JTable();
        table.setFillsViewportHeight(true);
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.setViewportBorder(BorderFactory.createEmptyBorder());
        scrollPane.setBackground(SECONDARY_COLOR);
        
        // Style du tableau
        if (isEnCours) {
            configureTable(table, new String[]{"Date prêt", "Retour prévu", "Nombre de livres", "Retard"}, true);
        } else {
            configureTable(table, new String[]{"Date prêt", "Retour effectif", "Nombre de livres", "Retard"}, false);
        }
        
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }

    private void configureTable(JTable table, String[] columns, boolean isEnCours) {
        DefaultTableModel model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
            
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                return String.class;
            }
        };
        
        for (String column : columns) {
            model.addColumn(column);
        }
        
        table.setModel(model);
        table.setRowHeight(40);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Style du header
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 16));
        header.setBackground(PRIMARY_COLOR);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(header.getWidth(), 45));
        
        // Style des cellules avec rendu personnalisé pour la colonne Retard
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, 
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, 
                        isSelected, hasFocus, row, column);
                
                c.setFont(new Font("Segoe UI", Font.PLAIN, 14));
                
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(240, 240, 240));
                }
                
                // Mise en forme spéciale pour la colonne Retard
                if (column == 3 && value != null) {
                    String retard = value.toString();
                    if (retard.contains("jours") && !retard.equals("0 jours")) {
                        c.setForeground(WARNING_COLOR);
                        c.setFont(c.getFont().deriveFont(Font.BOLD));
                    } else if (retard.equals("À temps")) {
                        c.setForeground(SUCCESS_COLOR);
                        c.setFont(c.getFont().deriveFont(Font.BOLD));
                    } else {
                        c.setForeground(TEXT_PRIMARY);
                    }
                } else {
                    c.setForeground(TEXT_PRIMARY);
                }
                
                return c;
            }
        });
        
        // Centrer le texte dans toutes les colonnes
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        centerRenderer.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
        
        // Ajustement des largeurs de colonnes
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        if (isEnCours) {
            table.getColumnModel().getColumn(0).setPreferredWidth(150); // Date prêt
            table.getColumnModel().getColumn(1).setPreferredWidth(150); // Retour prévu
            table.getColumnModel().getColumn(2).setPreferredWidth(150); // Nombre de livres
            table.getColumnModel().getColumn(3).setPreferredWidth(120); // Retard
        } else {
            table.getColumnModel().getColumn(0).setPreferredWidth(150); // Date prêt
            table.getColumnModel().getColumn(1).setPreferredWidth(150); // Retour effectif
            table.getColumnModel().getColumn(2).setPreferredWidth(150); // Nombre de livres
            table.getColumnModel().getColumn(3).setPreferredWidth(120); // Retard
        }
    }

    private void initCustomComponents() {
        // Modèle pour les prêts en cours
        modelEnCours = (DefaultTableModel) tableEncours.getModel();
        
        // Modèle pour les prêts retournés
        modelRetournes = (DefaultTableModel) tableRetournes.getModel();
    }

    private void chargerMembres() {
        cmbMembres.removeAllItems();
        membreIds.clear();
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT idpers, nom FROM MEMBRE ORDER BY nom")) {
            
            // Ajout de l'élément par défaut
            cmbMembres.addItem("Sélectionnez un membre");
            membreIds.put("Sélectionnez un membre", "");
            
            while (rs.next()) {
                String id = rs.getString("idpers");
                String nom = rs.getString("nom");
                String displayText = id + " - " + nom;
                
                cmbMembres.addItem(displayText);
                membreIds.put(displayText, id);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, 
                "Erreur lors du chargement des membres: " + e.getMessage(),
                "Erreur", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void chargerHistoriqueMembre(String idMembre) {
        modelEnCours.setRowCount(0);
        modelRetournes.setRowCount(0);
        
        SimpleDateFormat sdfDate = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat sdfDateTime = new SimpleDateFormat("dd/MM/yyyy HH:mm");

        try (Connection conn = DatabaseConnection.getConnection()) {
            // 1. Chargement des prêts en cours ET en retard
            String sqlEnCours = "SELECT p.date_pret, p.date_retour_prevue, " +
                             "DATEDIFF(CURDATE(), p.date_retour_prevue) AS retard, " +
                             "COUNT(pi.id_livre) AS nombre_livres, " +
                             "CASE WHEN CURDATE() > p.date_retour_prevue THEN 'EN_RETARD' ELSE 'EN_COURS' END AS statut_retard " +
                             "FROM PRET p " +
                             "JOIN PRET_ITEM pi ON p.id_pret = pi.id_pret " +
                             "WHERE p.id_membre = ? AND (p.statut = 'EN_COURS' OR p.statut = 'EN_RETARD') " +
                             "GROUP BY p.id_pret";

            try (PreparedStatement stmt = conn.prepareStatement(sqlEnCours)) {
                stmt.setString(1, idMembre);
                ResultSet rs = stmt.executeQuery();

                while (rs.next()) {
                    modelEnCours.addRow(new Object[]{
                        sdfDateTime.format(rs.getTimestamp("date_pret")),
                        sdfDate.format(rs.getDate("date_retour_prevue")),
                        rs.getInt("nombre_livres") + " livre(s)",
                        rs.getInt("retard") > 0 ? rs.getInt("retard") + " jours" : "0"
                    });
                }
            }

            // 2. Chargement des prêts retournés
            String sqlRetournes = "SELECT p.date_pret, p.date_retour_effectif, " +
                               "DATEDIFF(p.date_retour_effectif, p.date_retour_prevue) AS retard, " +
                               "COUNT(pi.id_livre) AS nombre_livres " +
                               "FROM PRET p " +
                               "JOIN PRET_ITEM pi ON p.id_pret = pi.id_pret " +
                               "WHERE p.id_membre = ? AND p.statut = 'RETOURNE' " +
                               "GROUP BY p.id_pret";

            try (PreparedStatement stmt = conn.prepareStatement(sqlRetournes)) {
                stmt.setString(1, idMembre);
                ResultSet rs = stmt.executeQuery();

                while (rs.next()) {
                    modelRetournes.addRow(new Object[]{
                        sdfDateTime.format(rs.getTimestamp("date_pret")),
                        sdfDate.format(rs.getDate("date_retour_effectif")),
                        rs.getInt("nombre_livres") + " livre(s)",
                        rs.getInt("retard") > 0 ? rs.getInt("retard") + " jours" : "À temps"
                    });
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                "Erreur lors du chargement de l'historique: " + ex.getMessage(),
                "Erreur", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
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
