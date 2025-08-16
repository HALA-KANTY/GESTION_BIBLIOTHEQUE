/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.bibliotheque;

import com.bibliotheque.utils.DatabaseConnection;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;

public class ModernMembresPanel extends JPanel {
    private JTable table;
    private DefaultTableModel model;
    private JTextField searchField;
    private JButton addButton;
    
    private final Color PRIMARY_COLOR = new Color(40, 53, 85);
    private final Color SECONDARY_COLOR = new Color(246, 248, 252);
    private final Color ACCENT_COLOR = new Color(0, 150, 136);
    private final Color TEXT_PRIMARY = new Color(60, 60, 60);
    private final Color TEXT_SECONDARY = new Color(120, 120, 120);

    public ModernMembresPanel() {
        initUI();
        initTable();
        loadMembres();
    }

    private void initUI() {
        setLayout(new BorderLayout());
        setBackground(SECONDARY_COLOR);
        setBorder(new EmptyBorder(20, 20, 20, 20));

        // Panel de contrôle (recherche + bouton ajouter)
        JPanel controlPanel = new JPanel(new BorderLayout());
        controlPanel.setBackground(SECONDARY_COLOR);
        controlPanel.setBorder(new EmptyBorder(0, 0, 20, 0));

        // Champ de recherche
        searchField = new JTextField();
        searchField.setPreferredSize(new Dimension(300, 45));
        searchField.setBorder(new CompoundBorder(
            new MatteBorder(0, 0, 2, 0, PRIMARY_COLOR),
            new EmptyBorder(10, 15, 10, 15)
        ));
        searchField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        searchField.setForeground(TEXT_PRIMARY);
        searchField.putClientProperty("JTextField.placeholderText", "Rechercher un membre...");
        
        searchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                filterMembers();
            }
        });

        // Bouton Ajouter
        addButton = new JButton("Ajouter un membre");
        addButton.setBackground(new Color(54, 90, 90));
        addButton.setForeground(Color.WHITE);
        addButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        addButton.setBorder(new EmptyBorder(12, 25, 12, 25));
        addButton.setFocusPainted(false);
        addButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        addButton.addActionListener(e -> {
            JPanel contentPanel = (JPanel) getParent();
            contentPanel.removeAll();
            contentPanel.add(new AjoutModernMembrePanel());
            contentPanel.revalidate();
            contentPanel.repaint();
        });

        // Organisation des composants
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBackground(SECONDARY_COLOR);
        searchPanel.add(searchField);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(SECONDARY_COLOR);
        buttonPanel.add(addButton);
        
        controlPanel.add(searchPanel, BorderLayout.WEST);
        controlPanel.add(buttonPanel, BorderLayout.EAST);
        add(controlPanel, BorderLayout.NORTH);

        // Tableau
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBorder(new EmptyBorder(10, 0, 0, 0));
        scrollPane.setViewportBorder(null);
        
        table = new JTable();
        scrollPane.setViewportView(table);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void initTable() {
        model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 5; // Seule la colonne Action est éditable
            }
        };
        
        model.addColumn("ID");
        model.addColumn("Nom");
        model.addColumn("Sexe");
        model.addColumn("Age");
        model.addColumn("Contact");
        model.addColumn("Actions");
        
        table.setModel(model);
        table.setRowHeight(60); // Hauteur de ligne augmentée
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        
        // Style du header
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 16));
        header.setBackground(new Color(54, 90, 90));
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(header.getWidth(), 50));
        
        // Style des cellules
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        centerRenderer.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        // Alternance des couleurs de ligne
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, 
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, 
                        isSelected, hasFocus, row, column);
                
                c.setFont(new Font("Segoe UI", Font.PLAIN, 14));
                c.setForeground(TEXT_PRIMARY);
                
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(255, 255, 255));
                }
                
                return c;
            }
        });
        
        // Configuration des colonnes
        int[] columnWidths = {120, 300, 150, 100, 290, 205}; // Largeurs augmentées
        for (int i = 0; i < columnWidths.length; i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(columnWidths[i]);
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
        
        // Colonne Actions
        table.getColumnModel().getColumn(5).setCellRenderer(new ActionCellRenderer());
        table.getColumnModel().getColumn(5).setCellEditor(new ActionCellEditor());
    }

    private void loadMembres() {
        model.setRowCount(0);
        
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "SELECT * FROM MEMBRE ORDER BY idpers";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("idpers"),
                    rs.getString("nom"),
                    rs.getString("sexe"),
                    rs.getInt("age"),
                    rs.getString("contact"),
                    null // Pour la colonne Actions
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, 
                "Erreur de chargement : " + e.getMessage(), 
                "Erreur", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void filterMembers() {
        String searchText = searchField.getText().trim().toLowerCase();
        
        if (searchText.isEmpty()) {
            loadMembres();
            return;
        }
        
        model.setRowCount(0);
        
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "SELECT * FROM MEMBRE WHERE LOWER(idpers) LIKE ? OR LOWER(nom) LIKE ? ORDER BY idpers";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, "%" + searchText + "%");
            stmt.setString(2, "%" + searchText + "%");
            
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("idpers"),
                    rs.getString("nom"),
                    rs.getString("sexe"),
                    rs.getInt("age"),
                    rs.getString("contact"),
                    null
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, 
                "Erreur de recherche : " + e.getMessage(), 
                "Erreur", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void openModification(String membreId) {
        JPanel contentPanel = (JPanel) getParent();
        contentPanel.removeAll();
        contentPanel.add(new ModifierModernMembrePanel(membreId));
        contentPanel.revalidate();
        contentPanel.repaint();
    }
    
    private void deleteMember(String membreId) {
        int confirm = JOptionPane.showConfirmDialog(
            this, 
            "Voulez-vous vraiment supprimer ce membre?", 
            "Confirmation", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            try (Connection conn = DatabaseConnection.getConnection()) {
                String sql = "DELETE FROM MEMBRE WHERE idpers = ?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, membreId);
                stmt.executeUpdate();
                
                JOptionPane.showMessageDialog(this, 
                    "Membre supprimé avec succès", 
                    "Succès", 
                    JOptionPane.INFORMATION_MESSAGE);
                
                loadMembres();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, 
                    "Erreur de suppression : " + e.getMessage(), 
                    "Erreur", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    // Renderer pour les boutons d'action
    class ActionCellRenderer extends JPanel implements TableCellRenderer {
        private JButton editBtn;
        private JButton deleteBtn;
        
        public ActionCellRenderer() {
            setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));
            setOpaque(true);
            
            editBtn = new JButton("Modifier");
            deleteBtn = new JButton("Supprimer");
            
            // Style des boutons
            styleButton(editBtn, new Color(52, 152, 219));
            styleButton(deleteBtn, new Color(200, 50, 50));
            
            add(editBtn);
            add(deleteBtn);
        }
        
        private void styleButton(JButton button, Color bgColor) {
            button.setBackground(bgColor);
            button.setForeground(Color.WHITE);
            button.setFont(new Font("Segoe UI", Font.BOLD, 12));
            button.setBorder(new EmptyBorder(8, 15, 8, 15));
            button.setFocusPainted(false);
            button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        }
        
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, 
                boolean isSelected, boolean hasFocus, int row, int column) {
            return this;
        }
    }
    
    // Editor pour les boutons d'action
    class ActionCellEditor extends AbstractCellEditor implements TableCellEditor {
        private JPanel panel;
        private JButton editBtn;
        private JButton deleteBtn;
        private String membreId;
        
        public ActionCellEditor() {
            panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
            panel.setOpaque(true);
            
            editBtn = new JButton("Modifier");
            deleteBtn = new JButton("Supprimer");
            
            // Style identique au renderer
            styleButton(editBtn, new Color(52, 152, 219));
            styleButton(deleteBtn, new Color(200, 50, 50));
            
            // Actions
            editBtn.addActionListener(e -> {
                fireEditingStopped();
                openModification(membreId);
            });
            
            deleteBtn.addActionListener(e -> {
                fireEditingStopped();
                deleteMember(membreId);
            });
            
            panel.add(editBtn);
            panel.add(deleteBtn);
        }
        
        private void styleButton(JButton button, Color bgColor) {
            button.setBackground(bgColor);
            button.setForeground(Color.WHITE);
            button.setFont(new Font("Segoe UI", Font.BOLD, 12));
            button.setBorder(new EmptyBorder(8, 15, 8, 15));
            button.setFocusPainted(false);
            button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        }
        
        @Override
        public Component getTableCellEditorComponent(JTable table, Object value, 
                boolean isSelected, int row, int column) {
            membreId = table.getValueAt(row, 0).toString();
            return panel;
        }
        
        @Override
        public Object getCellEditorValue() {
            return null;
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
