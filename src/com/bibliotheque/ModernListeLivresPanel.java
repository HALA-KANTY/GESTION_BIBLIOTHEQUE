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

public class ModernListeLivresPanel extends JPanel {
    private JTable table;
    private DefaultTableModel model;
    private JTextField searchField;
    private JButton addButton;
    
    private final Color PRIMARY_COLOR = new Color(54, 90, 90); // Teinte vert/bleu foncé
    private final Color SECONDARY_COLOR = new Color(246, 248, 252);
    private final Color ACCENT_COLOR = new Color(0, 150, 136);
    private final Color TEXT_PRIMARY = new Color(60, 60, 60);
    private final Color TEXT_SECONDARY = new Color(120, 120, 120);

    public ModernListeLivresPanel() {
        initUI();
        initTable();
        loadLivres();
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
        searchField.putClientProperty("JTextField.placeholderText", "Rechercher par ID ou désignation...");
        
        searchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                filterLivres();
            }
        });

        // Bouton Ajouter
        addButton = new JButton("Ajouter un livre");
        addButton.setBackground(PRIMARY_COLOR);
        addButton.setForeground(Color.WHITE);
        addButton.setFont(new Font("Segoe UI", Font.BOLD, 16));
        addButton.setBorder(new EmptyBorder(12, 25, 12, 25));
        addButton.setFocusPainted(false);
        addButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        addButton.addActionListener(e -> {
            JPanel contentPanel = (JPanel) getParent();
            contentPanel.removeAll();
            contentPanel.add(new AjoutModernLivrePanel());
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

        // Tableau avec un wrapper panel pour mieux gérer l'espace
        JPanel tableWrapper = new JPanel(new BorderLayout());
        tableWrapper.setBackground(SECONDARY_COLOR);
        tableWrapper.setBorder(new EmptyBorder(10, 0, 0, 0));
        
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.setViewportBorder(BorderFactory.createEmptyBorder());
        scrollPane.setBackground(SECONDARY_COLOR);
        
        table = new JTable();
        table.setFillsViewportHeight(true); // Remplit tout l'espace disponible
        scrollPane.setViewportView(table);
        tableWrapper.add(scrollPane, BorderLayout.CENTER);
        
        add(tableWrapper, BorderLayout.CENTER);
    }

    private void initTable() {
        model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 3; // Seule la colonne Action est éditable
            }
        };
        
        model.addColumn("ID Livre");
        model.addColumn("Désignation");
        model.addColumn("Exemplaires");
        model.addColumn("Actions");
        
        table.setModel(model);
        table.setRowHeight(60); // Hauteur de ligne augmentée
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_LAST_COLUMN); // Redimensionne seulement la dernière colonne
        
        // Style du header
        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 16));
        header.setBackground(PRIMARY_COLOR);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(header.getWidth(), 50));
        header.setReorderingAllowed(false); // Empêche le réordonnancement des colonnes
        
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
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(240, 240, 240));
                }
                
                return c;
            }
        });
        
        // Configuration des colonnes
        table.getColumnModel().getColumn(0).setPreferredWidth(120); // ID Livre
        table.getColumnModel().getColumn(1).setPreferredWidth(400); // Désignation
        table.getColumnModel().getColumn(2).setPreferredWidth(150); // Exemplaires
        table.getColumnModel().getColumn(3).setPreferredWidth(200); // Actions
        
        // La dernière colonne prend tout l'espace restant
        table.getColumnModel().getColumn(3).setResizable(true);
        
        // Appliquer le rendu centré à toutes les colonnes sauf Actions
        for (int i = 0; i < table.getColumnCount() - 1; i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
        
        // Colonne Actions
        table.getColumnModel().getColumn(3).setCellRenderer(new ActionCellRenderer());
        table.getColumnModel().getColumn(3).setCellEditor(new ActionCellEditor());
        
        // Ajustement automatique des largeurs de colonnes
        table.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                adjustColumnWidths();
            }
        });
    }
    
    private void adjustColumnWidths() {
        // Ajuste les colonnes pour utiliser tout l'espace disponible
        int tableWidth = table.getWidth();
        int totalWidth = 0;
        
        // On calcule la largeur des 3 premières colonnes fixes
        for (int i = 0; i < 3; i++) {
            totalWidth += table.getColumnModel().getColumn(i).getPreferredWidth();
        }
        
        // On ajuste la dernière colonne pour prendre le reste de l'espace
        if (tableWidth > totalWidth) {
            table.getColumnModel().getColumn(3).setPreferredWidth(tableWidth - totalWidth);
        } else {
            // Si l'espace est insuffisant, on active le défilement horizontal
            table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        }
        
        table.revalidate();
    }

    private void loadLivres() {
        model.setRowCount(0);
        
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "SELECT * FROM LIVRE ORDER BY idlivre";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("idlivre"),
                    rs.getString("designation"),
                    rs.getInt("exemplaire"),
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
    
    private void filterLivres() {
        String searchText = searchField.getText().trim().toLowerCase();
        
        if (searchText.isEmpty() || searchText.equals("rechercher par id ou désignation...")) {
            loadLivres();
            return;
        }
        
        model.setRowCount(0);
        
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "SELECT * FROM LIVRE WHERE LOWER(idlivre) LIKE ? OR LOWER(designation) LIKE ? ORDER BY idlivre";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, "%" + searchText + "%");
            stmt.setString(2, "%" + searchText + "%");
            
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("idlivre"),
                    rs.getString("designation"),
                    rs.getInt("exemplaire"),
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
    
    private void openModification(String livreId) {
        JPanel contentPanel = (JPanel) getParent();
        contentPanel.removeAll();
        contentPanel.add(new ModernModificationLivrePanel(livreId));
        contentPanel.revalidate();
        contentPanel.repaint();
    }
    
    private void deleteLivre(String livreId) {
        int confirm = JOptionPane.showConfirmDialog(
            this, 
            "Voulez-vous vraiment supprimer ce livre?", 
            "Confirmation", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            try (Connection conn = DatabaseConnection.getConnection()) {
                String sql = "DELETE FROM LIVRE WHERE idlivre = ?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, livreId);
                stmt.executeUpdate();
                
                JOptionPane.showMessageDialog(this, 
                    "Livre supprimé avec succès", 
                    "Succès", 
                    JOptionPane.INFORMATION_MESSAGE);
                
                loadLivres();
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
            if (isSelected) {
                setBackground(table.getSelectionBackground());
            } else {
                setBackground(row % 2 == 0 ? Color.WHITE : new Color(255, 255, 255));
            }
            return this;
        }
    }
    
    // Editor pour les boutons d'action
    class ActionCellEditor extends AbstractCellEditor implements TableCellEditor {
        private JPanel panel;
        private JButton editBtn;
        private JButton deleteBtn;
        private String livreId;
        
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
                openModification(livreId);
            });
            
            deleteBtn.addActionListener(e -> {
                fireEditingStopped();
                deleteLivre(livreId);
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
            livreId = table.getValueAt(row, 0).toString();
            
            if (isSelected) {
                panel.setBackground(table.getSelectionBackground());
            } else {
                panel.setBackground(row % 2 == 0 ? Color.WHITE : new Color(240, 240, 240));
            }
            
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
