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
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;

public class ModernRetardPanel extends JPanel {
    private JTable tableRetards;
    private DefaultTableModel modelRetards;
    private JButton retourButton;
    
    // Palette de couleurs modernes
    private final Color PRIMARY_COLOR = new Color(41, 128, 185);
    private final Color SECONDARY_COLOR = new Color(250, 250, 250);
    private final Color ACCENT_COLOR = new Color(231, 76, 60);
    private final Color WARNING_COLOR = new Color(241, 196, 15);
    private final Color TABLE_HEADER_COLOR = new Color(52, 73, 94);
    private final Color TABLE_ROW_COLOR = new Color(255, 255, 255);
    private final Color TABLE_ALTERNATE_ROW_COLOR = new Color(245, 245, 245);
    private final Color TEXT_PRIMARY = new Color(60, 60, 60);
    private final Color TEXT_SECONDARY = new Color(120, 120, 120);

    public ModernRetardPanel() {
        initUI();
        initTable();
        chargerPretsNonRendus();
    }

    private void initUI() {
        setLayout(new BorderLayout(0, 0));
        setBackground(SECONDARY_COLOR);
        setBorder(new EmptyBorder(15, 20, 15, 20));

        // Panel de titre
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setBackground(SECONDARY_COLOR);
        titlePanel.setBorder(new EmptyBorder(0, 0, 15, 0));
        
        JLabel titleLabel = new JLabel("Prêts non rendus (en cours et en retard)");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(PRIMARY_COLOR);
        titlePanel.add(titleLabel, BorderLayout.WEST);
        
        // Bouton Retour
        retourButton = createModernButton("Retour", PRIMARY_COLOR);
        retourButton.addActionListener(e -> {
            JPanel contentPanel = (JPanel) getParent();
            contentPanel.removeAll();
            contentPanel.add(new ModernListePretsPanel());
            contentPanel.revalidate();
            contentPanel.repaint();
        });
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(SECONDARY_COLOR);
        buttonPanel.add(retourButton);
        titlePanel.add(buttonPanel, BorderLayout.EAST);
        
        add(titlePanel, BorderLayout.NORTH);

        // Tableau
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(SECONDARY_COLOR);
        tablePanel.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(220, 220, 220), 1),
            new EmptyBorder(10, 0, 0, 0)
        ));
        
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.setViewportBorder(BorderFactory.createEmptyBorder());
        
        tableRetards = new JTable();
        customizeTableAppearance();
        scrollPane.setViewportView(tableRetards);
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        
        add(tablePanel, BorderLayout.CENTER);
        
        // Footer avec statistiques
        JPanel footerPanel = new JPanel(new BorderLayout());
        footerPanel.setBackground(SECONDARY_COLOR);
        footerPanel.setBorder(new EmptyBorder(15, 5, 5, 5));
        
        JLabel statsLabel = new JLabel();
        statsLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        statsLabel.setForeground(TEXT_SECONDARY);
        footerPanel.add(statsLabel, BorderLayout.WEST);
        
        add(footerPanel, BorderLayout.SOUTH);
        
        SwingUtilities.invokeLater(() -> updateStatsLabel(statsLabel));
    }

    private JButton createModernButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(bgColor.darker(), 1),
            new EmptyBorder(8, 15, 8, 15)
        ));
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(bgColor.brighter());
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(bgColor);
            }
        });
        
        return button;
    }

    private void customizeTableAppearance() {
        tableRetards.setFillsViewportHeight(true);
        tableRetards.setRowHeight(30);
        tableRetards.setShowGrid(false);
        tableRetards.setIntercellSpacing(new Dimension(0, 0));
        tableRetards.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        
        // Style des en-têtes
        JTableHeader header = tableRetards.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));
        header.setBackground(TABLE_HEADER_COLOR);
        header.setForeground(Color.WHITE);
        header.setBorder(BorderFactory.createEmptyBorder());
        header.setPreferredSize(new Dimension(header.getWidth(), 35));
        
        // Renderer personnalisé pour les cellules
        tableRetards.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, 
                    boolean isSelected, boolean hasFocus, int row, int column) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                
                // Alternance des couleurs de ligne
                if (row % 2 == 0) {
                    setBackground(TABLE_ROW_COLOR);
                } else {
                    setBackground(TABLE_ALTERNATE_ROW_COLOR);
                }
                
                // Centrage des colonnes
                if (column == 3 || column == 4) { // Jours de retard et Date limite
                    setHorizontalAlignment(JLabel.CENTER);
                } else {
                    setHorizontalAlignment(JLabel.LEFT);
                }
                
                // Style spécial pour les colonnes
                if (column == 3) { // Jours de retard
                    if (value != null) {
                        if (value instanceof Integer) {
                            int joursRetard = (Integer) value;
                            if (joursRetard > 0) {
                                setForeground(ACCENT_COLOR);
                                setFont(getFont().deriveFont(Font.BOLD));
                                setText(joursRetard + " jour(s)");
                            } else {
                                setForeground(TEXT_SECONDARY);
                                setText("Pas encore en retard");
                            }
                        }
                    }
                } 
                else if (column == 5) { // Statut
                    String statut = value != null ? value.toString() : "";
                    if ("RETARD".equals(statut)) {
                        setForeground(ACCENT_COLOR);
                        setFont(getFont().deriveFont(Font.BOLD));
                    } else if ("EN_COURS".equals(statut)) {
                        setForeground(WARNING_COLOR);
                    }
                    setHorizontalAlignment(JLabel.CENTER);
                } 
                else {
                    setForeground(TEXT_PRIMARY);
                }
                
                // Bordure subtile
                setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
                
                return this;
            }
        });
    }

    private void initTable() {
        String[] columnNames = {"ID Membre", "Nom", "Livre(s)", "Jours de retard", "Date limite", "Statut"};
        
        modelRetards = new DefaultTableModel(columnNames, 0) {
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 3) return Integer.class;
                if (columnIndex == 5) return String.class;
                return String.class;
            }
            
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tableRetards.setModel(modelRetards);
        
        // Ajustement des largeurs de colonnes
        TableColumnModel columnModel = tableRetards.getColumnModel();
        columnModel.getColumn(0).setPreferredWidth(80);
        columnModel.getColumn(1).setPreferredWidth(150);
        columnModel.getColumn(2).setPreferredWidth(300);
        columnModel.getColumn(3).setPreferredWidth(120);
        columnModel.getColumn(4).setPreferredWidth(100);
        columnModel.getColumn(5).setPreferredWidth(100);
    }

    private void chargerPretsNonRendus() {
        modelRetards.setRowCount(0);

        String sql = "SELECT m.idpers, m.nom, "
                   + "GROUP_CONCAT(l.designation SEPARATOR ', ') AS livres, "
                   + "DATEDIFF(CURDATE(), p.date_retour_prevue) AS jours_retard, "
                   + "p.date_retour_prevue, "
                   + "CASE WHEN p.statut = 'EN_RETARD' THEN 'RETARD' ELSE 'EN_COURS' END AS statut "
                   + "FROM PRET p "
                   + "JOIN MEMBRE m ON p.id_membre = m.idpers "
                   + "JOIN PRET_ITEM pi ON p.id_pret = pi.id_pret "
                   + "JOIN LIVRE l ON pi.id_livre = l.idlivre "
                   + "WHERE p.statut IN ('EN_COURS', 'EN_RETARD') "
                   + "GROUP BY m.idpers, m.nom, p.date_retour_prevue, p.statut "
                   + "ORDER BY jours_retard DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

            while (rs.next()) {
                int joursRetard = rs.getInt("jours_retard");
                String statut = rs.getString("statut");
                
                modelRetards.addRow(new Object[]{
                    rs.getString("idpers"),
                    rs.getString("nom"),
                    rs.getString("livres"),
                    joursRetard,
                    sdf.format(rs.getDate("date_retour_prevue")),
                    statut
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, 
                "Erreur lors du chargement des prêts non rendus : " + e.getMessage(),
                "Erreur", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
    
    private void updateStatsLabel(JLabel label) {
        int totalPrets = modelRetards.getRowCount();
        int totalEnCours = 0;
        int totalEnRetard = 0;
        int totalJoursRetard = 0;
        int maxRetard = 0;
        
        for (int i = 0; i < modelRetards.getRowCount(); i++) {
            String statut = (String) modelRetards.getValueAt(i, 5);
            if ("RETARD".equals(statut)) {
                totalEnRetard++;
                int jours = (Integer) modelRetards.getValueAt(i, 3);
                totalJoursRetard += jours;
                if (jours > maxRetard) {
                    maxRetard = jours;
                }
            } else {
                totalEnCours++;
            }
        }
        
        double moyenneRetard = totalEnRetard > 0 ? (double) totalJoursRetard / totalEnRetard : 0;
        
        String statsText = String.format(
            "<html><div style='padding:5px;'>"
            + "<span style='color:%s; font-weight:bold;'>%d prêts non rendus</span> "
            + "(<span style='color:%s;'>%d en cours</span>, "
            + "<span style='color:%s;'>%d en retard</span>) | "
            + "Moyenne retard: <span style='color:%s;'>%.1f jours</span> | "
            + "Max retard: <span style='color:%s;'>%d jours</span>"
            + "</div></html>",
            colorToHex(PRIMARY_COLOR),
            totalPrets,
            colorToHex(WARNING_COLOR),
            totalEnCours,
            colorToHex(ACCENT_COLOR),
            totalEnRetard,
            colorToHex(TEXT_SECONDARY),
            moyenneRetard,
            colorToHex(ACCENT_COLOR),
            maxRetard
        );
        
        label.setText(statsText);
    }
    
    private String colorToHex(Color color) {
        return String.format("#%02x%02x%02x", color.getRed(), color.getGreen(), color.getBlue());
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
