/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.bibliotheque;

import com.bibliotheque.utils.DatabaseConnection;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import javax.swing.AbstractCellEditor;
import javax.swing.DefaultCellEditor;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableCellEditor;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumn;
import javax.swing.table.TableColumnModel;

public class MembresPanel extends javax.swing.JPanel {

   private DefaultTableModel model;

    public MembresPanel() {
        initComponents();
          txtSearch.setForeground(Color.GRAY);
    txtSearch.setText("Rechercher par nom ou ID...");
    
    txtSearch.addFocusListener(new java.awt.event.FocusAdapter() {
        @Override
        public void focusGained(java.awt.event.FocusEvent evt) {
            if (txtSearch.getText().equals("Rechercher par nom ou ID...")) {
                txtSearch.setText("");
                txtSearch.setForeground(Color.BLACK);
            }
        }
        @Override
        public void focusLost(java.awt.event.FocusEvent evt) {
            if (txtSearch.getText().isEmpty()) {
                txtSearch.setForeground(Color.GRAY);
                txtSearch.setText("Rechercher par nom ou ID...");
            }
        }
    });

         initTable(); // Initialiser la table
           loadMembres();  
           configTable();         

    }
   private void configTable() {
    // Configuration de base du tableau
    tblMembres.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
    tblMembres.setRowHeight(30);
    tblMembres.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    tblMembres.setIntercellSpacing(new Dimension(0, 0));
    tblMembres.setShowGrid(false);
    tblMembres.setShowHorizontalLines(true);
    tblMembres.setGridColor(new Color(230, 230, 230));
    
    // Rendre le tableau non éditable
    tblMembres.setDefaultEditor(Object.class, null); // Désactive l'édition
    tblMembres.setFocusable(false); // Empêche la prise de focus
    tblMembres.setRowSelectionAllowed(false); // Désactive la sélection de ligne

    // Configuration des colonnes
   // int[] columnWidths = {100, 300, 100, 50, 300};
    int[] columnWidths = {100, 250, 100, 80, 200, 193};
    // Création d'un renderer centré pour toutes les cellules
    DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
    centerRenderer.setHorizontalAlignment(JLabel.CENTER);
    
    TableColumnModel columnModel = tblMembres.getColumnModel();
    for (int i = 0; i < columnModel.getColumnCount(); i++) {
        TableColumn column = columnModel.getColumn(i);
        column.setPreferredWidth(columnWidths[i]);
        column.setCellRenderer(centerRenderer); // Application du centrage à toutes les colonnes
    }

    // Style du header
    JTableHeader header = tblMembres.getTableHeader();
    header.setFont(new Font("Segoe UI", Font.BOLD, 18));
    header.setBackground(new Color(54, 90, 90)); 
    header.setForeground(Color.WHITE);
    header.setPreferredSize(new Dimension(header.getWidth(), 35));
    
    tblMembres.setAutoCreateRowSorter(false);

    // Alternance des couleurs des lignes
    tblMembres.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, 
                boolean isSelected, boolean hasFocus, int row, int column) {
            Component c = super.getTableCellRendererComponent(table, value, 
                    isSelected, hasFocus, row, column);
            
            c.setForeground(Color.BLACK); // Couleur du texte
            
            if (!isSelected) {
                c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(240, 240, 240));
            } else {
                c.setBackground(new Color(200, 200, 255)); // Couleur si sélectionné malgré tout
            }
            
            return c;
        }
    });
      TableColumn actionColumn = tblMembres.getColumnModel().getColumn(5);
    actionColumn.setCellRenderer(new ActionCellRenderer());
    actionColumn.setCellEditor(new ActionCellEditor());


// Ajout de l'écouteur pour gérer les clics sur les boutons
tblMembres.addMouseListener(new MouseAdapter() {
    @Override
    public void mouseClicked(MouseEvent e) {
        int column = tblMembres.getColumnModel().getColumnIndexAtX(e.getX());
        int row = e.getY() / tblMembres.getRowHeight();
        
        if (row < tblMembres.getRowCount() && row >= 0 && 
            column < tblMembres.getColumnCount() && column >= 0) {
            
            Object value = tblMembres.getValueAt(row, column);
            if (value instanceof String) {
                String action = (String)value;
                String membreId = tblMembres.getValueAt(row, 0).toString();
                
                if (action.contains("Modifier")) {
                    // Ouvrir le panneau de modification
                    javax.swing.JPanel contentPanel = (javax.swing.JPanel) getParent();
                    contentPanel.removeAll();
                    contentPanel.add(new ModifierMembrePanel( membreId));
                    contentPanel.revalidate();
                    contentPanel.repaint();
                } else if (action.contains("Supprimer")) {
                    // Confirmer et supprimer
                    int confirm = JOptionPane.showConfirmDialog(
                        MembresPanel.this, 
                        "Voulez-vous vraiment supprimer ce membre?", 
                        "Confirmation", 
                        JOptionPane.YES_NO_OPTION);
                    
                    if (confirm == JOptionPane.YES_OPTION) {
                        supprimerMembre(membreId);
                        loadMembres(); // Recharger les données
                    }
                }
            }
        }
    }
});
}

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnAjouter = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblMembres = new javax.swing.JTable();
        txtSearch = new javax.swing.JTextField();

        setBackground(new java.awt.Color(255, 255, 255));

        btnAjouter.setBackground(new java.awt.Color(54, 90, 90));
        btnAjouter.setFont(new java.awt.Font("Tw Cen MT Condensed Extra Bold", 1, 18)); // NOI18N
        btnAjouter.setForeground(new java.awt.Color(255, 255, 255));
        btnAjouter.setText("Ajouter");
        btnAjouter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAjouterActionPerformed(evt);
            }
        });

        jScrollPane1.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane1.setMaximumSize(new java.awt.Dimension(850, 32767));
        jScrollPane1.setMinimumSize(new java.awt.Dimension(850, 20));
        jScrollPane1.setPreferredSize(new java.awt.Dimension(850, 402));

        tblMembres.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblMembres.setRowHeight(40);
        tblMembres.setRowSelectionAllowed(false);
        jScrollPane1.setViewportView(tblMembres);
        if (tblMembres.getColumnModel().getColumnCount() > 0) {
            tblMembres.getColumnModel().getColumn(0).setResizable(false);
            tblMembres.getColumnModel().getColumn(1).setResizable(false);
            tblMembres.getColumnModel().getColumn(2).setResizable(false);
            tblMembres.getColumnModel().getColumn(3).setResizable(false);
        }

        txtSearch.setFont(new java.awt.Font("SansSerif", 0, 14)); // NOI18N
        txtSearch.setForeground(new java.awt.Color(0, 0, 0));
        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtSearchKeyReleased(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(btnAjouter, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(354, 354, 354)
                        .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 291, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 929, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(27, 27, 27))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnAjouter, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 470, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnAjouterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAjouterActionPerformed
          javax.swing.JPanel contentPanel = (javax.swing.JPanel) this.getParent();
    contentPanel.removeAll();
    contentPanel.add(new AjoutMembrePanel()); 
    contentPanel.revalidate();
    contentPanel.repaint();

    }//GEN-LAST:event_btnAjouterActionPerformed

    private void txtSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchKeyReleased
        String searchText = txtSearch.getText().trim().toLowerCase();
      if (searchText.equals("Rechercher par nom ou ID...") || searchText.trim().isEmpty()) {
        loadMembres();
        return;
    }
    if (searchText.isEmpty()) {
        loadMembres(); // Si le champ est vide, recharge tous les membres
        return;
    }
    
    // Filtrer les données existantes
    DefaultTableModel model = (DefaultTableModel) tblMembres.getModel();
    model.setRowCount(0); // Vide la table
    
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

    }//GEN-LAST:event_txtSearchKeyReleased

     private void initTable() {
    model = new DefaultTableModel() {
        @Override
        public boolean isCellEditable(int row, int column) {
            // Seule la colonne Action (index 5) est éditable
            return column == 5;
        }
    };
    model.addColumn("ID");
    model.addColumn("Nom");
    model.addColumn("Sexe");
    model.addColumn("Age");
    model.addColumn("Adresse E-mail");
    model.addColumn("Action"); // Nouvelle colonne
    tblMembres.setModel(model);
}

   private void loadMembres() {
    DefaultTableModel model = (DefaultTableModel) tblMembres.getModel();
    model.setRowCount(0); // Vide la table avant de recharger
    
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
                null
            });
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, 
            "Erreur de chargement : " + e.getMessage(), 
            "Erreur", 
            JOptionPane.ERROR_MESSAGE);
    }
}
    // Classe pour le rendu des boutons
// Classe pour l'édition des boutons

private void ouvrirModification(String membreId) {
    javax.swing.JPanel contentPanel = (javax.swing.JPanel) getParent();
    contentPanel.removeAll();
    contentPanel.add(new ModifierMembrePanel(membreId));
    contentPanel.revalidate();
    contentPanel.repaint();
}

private void supprimerMembre(String membreId) {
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
                "Membre supprimer avec succès", 
                "Succès", 
                JOptionPane.INFORMATION_MESSAGE);
            loadMembres(); // Recharger les données
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, 
                "Erreur de suppression : " + e.getMessage(), 
                "Erreur", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
}

class ActionCellRenderer extends JPanel implements TableCellRenderer {
    private JButton btnEdit;
    private JButton btnDelete;

    public ActionCellRenderer() {
        setLayout(new FlowLayout(FlowLayout.CENTER, 5, 0));
        setOpaque(true);
        
        btnEdit = new JButton("Modifier");
        btnDelete = new JButton("Supprimer");
        
        // Style des boutons
        btnEdit.setBackground(new Color(54, 90, 90));
        btnEdit.setForeground(Color.WHITE);
        btnEdit.setFocusPainted(false);
        
        btnDelete.setBackground(new Color(200, 50, 50));
        btnDelete.setForeground(Color.WHITE);
        btnDelete.setFocusPainted(false);
        
        add(btnEdit);
        add(btnDelete);
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, 
            boolean isSelected, boolean hasFocus, int row, int column) {
        return this;
    }
}

class ActionCellEditor extends AbstractCellEditor implements TableCellEditor {
    private JPanel panel;
    private JButton btnEdit;
    private JButton btnDelete;
    private String membreId;

    public ActionCellEditor() {
        panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        
        btnEdit = new JButton("Modifier");
        btnDelete = new JButton("Supprimer");
        
        // Style identique au renderer
        btnEdit.setBackground(new Color(54, 90, 90));
        btnEdit.setForeground(Color.WHITE);
        btnEdit.setFocusPainted(false);
        
        btnDelete.setBackground(new Color(200, 50, 50));
        btnDelete.setForeground(Color.WHITE);
        btnDelete.setFocusPainted(false);
        
        // Ajout des écouteurs
        btnEdit.addActionListener(e -> {
            fireEditingStopped();
            ouvrirModification(membreId);
        });
        
        btnDelete.addActionListener(e -> {
            fireEditingStopped();
            supprimerMembre(membreId);
        });
        
        panel.add(btnEdit);
        panel.add(btnDelete);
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
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAjouter;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblMembres;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
