/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.bibliotheque;

import com.bibliotheque.ListeLivres.ActionCellEditor;
import com.bibliotheque.ListeLivres.ActionCellRenderer;
import com.bibliotheque.utils.DatabaseConnection;
import com.bibliotheque.utils.EmailNotifier;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import com.toedter.calendar.JDateChooser;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableCellEditor;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumn;

public class ListePretsPanel extends javax.swing.JPanel {

     private DefaultTableModel tableModel;

    public ListePretsPanel() {
        initComponents();
        initCustomComponents();
         chargerTousLesPrets();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tablePrets = new javax.swing.JTable();
        btnAjouter = new javax.swing.JButton();
        dateDebutChooser = new com.toedter.calendar.JDateChooser();
        dateFinChooser = new com.toedter.calendar.JDateChooser();
        btnRetourner = new javax.swing.JButton();
        btnFiltrer = new javax.swing.JButton();
        btnAjouter1 = new javax.swing.JButton();

        tablePrets.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tablePrets);

        btnAjouter.setBackground(new java.awt.Color(54, 90, 90));
        btnAjouter.setFont(new java.awt.Font("Tw Cen MT Condensed Extra Bold", 1, 18)); // NOI18N
        btnAjouter.setForeground(new java.awt.Color(255, 255, 255));
        btnAjouter.setText("Ajouter");
        btnAjouter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAjouterActionPerformed(evt);
            }
        });

        btnRetourner.setBackground(new java.awt.Color(153, 0, 0));
        btnRetourner.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnRetourner.setForeground(new java.awt.Color(255, 255, 255));
        btnRetourner.setText("Anuler");
        btnRetourner.setToolTipText("");
        btnRetourner.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRetournerActionPerformed(evt);
            }
        });

        btnFiltrer.setBackground(new java.awt.Color(51, 102, 0));
        btnFiltrer.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        btnFiltrer.setForeground(new java.awt.Color(255, 255, 255));
        btnFiltrer.setText("Filtrer");
        btnFiltrer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFiltrerActionPerformed(evt);
            }
        });

        btnAjouter1.setBackground(new java.awt.Color(153, 0, 102));
        btnAjouter1.setFont(new java.awt.Font("Tw Cen MT Condensed Extra Bold", 1, 18)); // NOI18N
        btnAjouter1.setForeground(new java.awt.Color(255, 255, 255));
        btnAjouter1.setText("Retardataires");
        btnAjouter1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAjouter1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnAjouter, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnAjouter1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 39, Short.MAX_VALUE)
                .addComponent(dateDebutChooser, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(86, 86, 86)
                .addComponent(dateFinChooser, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36)
                .addComponent(btnFiltrer, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(42, 42, 42)
                .addComponent(btnRetourner, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18))
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnAjouter, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE)
                        .addComponent(btnAjouter1, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE))
                    .addComponent(dateDebutChooser, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(dateFinChooser, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnFiltrer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnRetourner, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 32, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 446, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    
    private void btnAjouterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAjouterActionPerformed
        javax.swing.JPanel contentPanel = (javax.swing.JPanel) this.getParent();
        contentPanel.removeAll();
        contentPanel.add(new PretPanel());
        contentPanel.revalidate();
        contentPanel.repaint();
    }//GEN-LAST:event_btnAjouterActionPerformed

    private void btnRetournerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRetournerActionPerformed
      chargerTousLesPrets();
    }//GEN-LAST:event_btnRetournerActionPerformed

    private void btnFiltrerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFiltrerActionPerformed
       filtrerPrets();
    }//GEN-LAST:event_btnFiltrerActionPerformed

    private void btnAjouter1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAjouter1ActionPerformed
         javax.swing.JPanel contentPanel = (javax.swing.JPanel) this.getParent();
        contentPanel.removeAll();
        contentPanel.add(new RetardPanel());
        contentPanel.revalidate();
        contentPanel.repaint();
    }//GEN-LAST:event_btnAjouter1ActionPerformed

private void initCustomComponents() {
    // Modèle de table avec colonnes
    tableModel = new DefaultTableModel(
        new Object[]{"ID", "Membre", "Date Prêt", "Retour Prévu", 
                   "Retour Effectif", "Statut", "Jours Retard", "Actions"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return column == 7; // Seule la colonne Actions est éditable
        }
        
        @Override
        public Class<?> getColumnClass(int columnIndex) {
            if (columnIndex == 6) return Integer.class;
            return Object.class;
        }
    };
    
    tablePrets.setModel(tableModel);
    
    // Configuration des colonnes
    int[] widths = {80, 150, 150, 120, 120, 100, 80, 180};
    for (int i = 0; i < widths.length; i++) {
        tablePrets.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
    }
    
    tablePrets.setRowHeight(35);
    tablePrets.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    tablePrets.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
    
    // Renderer personnalisé
    tablePrets.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            Component c = super.getTableCellRendererComponent(table, value, false, false, row, column);
            
            c.setBackground(Color.WHITE);
            c.setForeground(Color.BLACK);
            
            if (column == 6) {
                ((JLabel) c).setHorizontalAlignment(SwingConstants.CENTER);
            } else {
                ((JLabel) c).setHorizontalAlignment(SwingConstants.LEFT);
            }
            
            if (column == 5 && "EN_RETARD".equals(value)) {
                c.setForeground(Color.RED);
                c.setFont(c.getFont().deriveFont(Font.BOLD));
            }
            
            return c;
        }
    });
    
    // Configuration des boutons d'action
    TableColumn actionCol = tablePrets.getColumnModel().getColumn(7);
    actionCol.setCellRenderer(new ActionCellRenderer());
    actionCol.setCellEditor(new ActionCellEditor());
    
    // Style de l'en-tête
    JTableHeader header = tablePrets.getTableHeader();
    header.setBackground(new Color(54, 90, 90));
    header.setForeground(Color.WHITE);
    header.setFont(new Font("Segoe UI", Font.BOLD, 14));
}


 private void filtrerPrets() {
    // Vérification que les dates sont valides
    if (dateDebutChooser.getDate() == null) {
        JOptionPane.showMessageDialog(this, 
            "Veuillez sélectionner une date de début",
            "Erreur", JOptionPane.ERROR_MESSAGE);
        return;
    }
    
    Date dateFin = dateFinChooser.getDate() != null ? 
                 dateFinChooser.getDate() : 
                 new Date(); // Date courante si null
    
    chargerPretsEntreDates(dateDebutChooser.getDate(), dateFin);
}


private void chargerPretsEntreDates(Date dateDebut, Date dateFin) {
    tableModel.setRowCount(0);
    
    try (Connection conn = DatabaseConnection.getConnection()) {
        String sql = "SELECT p.id_pret, m.nom AS membre, " +
                   "p.date_pret, p.date_retour_prevue, p.date_retour_effectif, " +
                   "p.statut, " +
                   "CASE WHEN p.statut = 'EN_RETARD' THEN DATEDIFF(CURDATE(), p.date_retour_prevue) " +
                   "WHEN p.statut = 'EN_COURS' AND CURDATE() > p.date_retour_prevue THEN DATEDIFF(CURDATE(), p.date_retour_prevue) " +
                   "ELSE 0 END AS jours_retard " +
                   "FROM PRET p " +
                   "JOIN MEMBRE m ON p.id_membre = m.idpers " +
                   "WHERE p.date_pret BETWEEN ? AND ? " +
                   "ORDER BY p.date_pret DESC";
        
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setTimestamp(1, new java.sql.Timestamp(dateDebut.getTime()));
        stmt.setTimestamp(2, new java.sql.Timestamp(dateFin.getTime()));
        
        ResultSet rs = stmt.executeQuery();
        
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat sdfDateTime = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        
        while (rs.next()) {
            String statut = rs.getString("statut");
            int joursRetard = rs.getInt("jours_retard");
            
            // Formater les dates
            String datePret = sdfDateTime.format(rs.getTimestamp("date_pret"));
            String dateRetourPrevue = sdf.format(rs.getDate("date_retour_prevue"));
            String dateRetourEffectif = rs.getDate("date_retour_effectif") != null ? 
                                      sdf.format(rs.getDate("date_retour_effectif")) : "";
            
           tableModel.addRow(new Object[]{
    rs.getString("id_pret"),
    rs.getString("membre"),
    datePret,
    dateRetourPrevue,
    dateRetourEffectif,
    statut,
    joursRetard > 0 ? joursRetard : null,
    null // Colonne Action
});
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, 
            "Erreur lors du chargement des prêts: " + e.getMessage(),
            "Erreur", JOptionPane.ERROR_MESSAGE);
        e.printStackTrace();
    }
}

private void chargerTousLesPrets() {
    tableModel.setRowCount(0);
    
    String sql = "SELECT p.id_pret, m.nom AS membre, " +
               "p.date_pret, p.date_retour_prevue, p.date_retour_effectif, " +
               "p.statut, " +
               "CASE WHEN p.statut = 'EN_RETARD' THEN DATEDIFF(CURDATE(), p.date_retour_prevue) " +
               "WHEN p.statut = 'EN_COURS' AND CURDATE() > p.date_retour_prevue THEN DATEDIFF(CURDATE(), p.date_retour_prevue) " +
               "ELSE 0 END AS jours_retard " +
               "FROM PRET p " +
               "JOIN MEMBRE m ON p.id_membre = m.idpers " +
               "ORDER BY p.statut, p.date_retour_prevue";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {
        
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat sdfDateTime = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        
        while (rs.next()) {
            String statut = rs.getString("statut");
            int joursRetard = rs.getInt("jours_retard");
            
            // Formater les dates
            String datePret = sdfDateTime.format(rs.getTimestamp("date_pret"));
            String dateRetourPrevue = sdf.format(rs.getDate("date_retour_prevue"));
            String dateRetourEffectif = rs.getDate("date_retour_effectif") != null ? 
                                      sdf.format(rs.getDate("date_retour_effectif")) : "";
            
            tableModel.addRow(new Object[]{
    rs.getString("id_pret"),
    rs.getString("membre"),
    datePret,
    dateRetourPrevue,
    dateRetourEffectif,
    statut,
    joursRetard > 0 ? joursRetard : null,
    null // Colonne Action
});
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, 
            "Erreur lors du chargement: " + e.getMessage(),
            "Erreur", JOptionPane.ERROR_MESSAGE);
        e.printStackTrace();
    }
}


class ActionCellRenderer extends JPanel implements TableCellRenderer {
    private final JButton btnEdit;
    private final JButton btnDelete;

    public ActionCellRenderer() {
        setLayout(new FlowLayout(FlowLayout.CENTER, 5, 0));
        setOpaque(true);
        
        btnEdit = new JButton("Notifier");
        btnDelete = new JButton("Supprimer");
        
        // Style simple des boutons
        btnEdit.setBackground(new Color(70, 130, 180)); // Bleu
        btnEdit.setForeground(Color.WHITE);
        btnDelete.setBackground(new Color(220, 20, 60)); // Rouge
        btnDelete.setForeground(Color.WHITE);
        
        // Rendre les boutons non cliquables dans le renderer
        btnEdit.setEnabled(true);
        btnDelete.setEnabled(true);
        
        add(btnEdit);
        add(btnDelete);
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, 
            boolean isSelected, boolean hasFocus, int row, int column) {
        // Toujours le même fond, pas de changement pour la sélection
        setBackground(table.getBackground());
        return this;
    }
}
class ActionCellEditor extends AbstractCellEditor implements TableCellEditor {
    private final JPanel panel;
    private final JButton btnEdit;
    private final JButton btnDelete;
    private String currentId;

    public ActionCellEditor() {
        panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        panel.setOpaque(true);
        
        btnEdit = new JButton("Notifier");
        btnDelete = new JButton("Supprimer");
        
        // Style des boutons
        btnEdit.setBackground(new Color(70, 130, 180)); // Bleu
        btnEdit.setForeground(Color.WHITE);
        btnDelete.setBackground(new Color(220, 20, 60)); // Rouge
        btnDelete.setForeground(Color.WHITE);
        
       // Gestion des événements
btnEdit.addActionListener(e -> {
    fireEditingStopped();
    envoyerNotification(currentId); 
});
        
        btnDelete.addActionListener(e -> {
            fireEditingStopped();
            supprimerPret(currentId);
        });
        
        panel.add(btnEdit);
        panel.add(btnDelete);
    }

    @Override
    public Component getTableCellEditorComponent(JTable table, Object value,
            boolean isSelected, int row, int column) {
        currentId = table.getValueAt(row, 0).toString();
        panel.setBackground(table.getBackground());
        return panel;
    }

    @Override
    public Object getCellEditorValue() {
        return null;
    }
}

private void envoyerNotification(String idPret) {
    try (Connection conn = DatabaseConnection.getConnection()) {
        // 1. Récupérer les informations du prêt et du membre
        String sql = "SELECT p.id_pret, m.nom, m.contact, l.designation, " +
                   "p.date_pret, p.date_retour_prevue, " +
                   "DATEDIFF(p.date_retour_prevue, CURDATE()) AS jours_restants " +
                   "FROM PRET p " +
                   "JOIN MEMBRE m ON p.id_membre = m.idpers " +
                   "JOIN PRET_ITEM pi ON p.id_pret = pi.id_pret " +
                   "JOIN LIVRE l ON pi.id_livre = l.idlivre " +
                   "WHERE p.id_pret = ?";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, idPret);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String nom = rs.getString("nom");
                    String email = rs.getString("contact");
                    String livre = rs.getString("designation");
                    Date datePret = rs.getDate("date_pret");
                    Date dateRetour = rs.getDate("date_retour_prevue");
                    int joursRestants = rs.getInt("jours_restants");
                    
                    // 2. Envoyer l'email
                    boolean envoye = EmailNotifier.envoyerNotificationMembre(
                        nom, email, livre, datePret, dateRetour, joursRestants);
                    
                    if (envoye) {
                        JOptionPane.showMessageDialog(this,
                            "Notification envoyée avec succès à " + email,
                            "Succès", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(this,
                            "Échec de l'envoi de la notification",
                            "Erreur", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this,
            "Erreur lors de la récupération des données: " + e.getMessage(),
            "Erreur", JOptionPane.ERROR_MESSAGE);
    }
}

private void supprimerPret(String idPret) {
    Connection conn = null;
    try {
        conn = DatabaseConnection.getConnection();
        conn.setAutoCommit(false); // Démarrer une transaction

        // 1. Vérifier l'état du prêt
        String statut = getStatutPret(conn, idPret);
        
        if ("RETOURNE".equals(statut)) {
            JOptionPane.showMessageDialog(this,
                "Les prêts déjà retournés ne peuvent être supprimés.",
                "Opération impossible", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 2. Confirmation utilisateur
        int confirm = JOptionPane.showConfirmDialog(this,
            "Cette action est irréversible. Voulez-vous vraiment supprimer ce prêt?",
            "Confirmation", JOptionPane.YES_NO_OPTION);
        
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        // 3. Récupérer les items avant suppression pour restocker
        List<ItemPret> items = getItemsPret(conn, idPret);
        
        // 4. Suppression en cascade (dans l'ordre inverse de la création)
        try (PreparedStatement stmtItems = conn.prepareStatement(
                 "DELETE FROM PRET_ITEM WHERE id_pret = ?");
             PreparedStatement stmtPret = conn.prepareStatement(
                 "DELETE FROM PRET WHERE id_pret = ?")) {
            
            stmtItems.setString(1, idPret);
            stmtItems.executeUpdate();
            
            stmtPret.setString(1, idPret);
            stmtPret.executeUpdate();
        }
        
        // 5. Restocker les livres
        restockerLivres(conn, items);
        
        conn.commit(); // Valider la transaction
        
        JOptionPane.showMessageDialog(this,
            "Prêt supprimé avec succès. Les livres ont été restockés.",
            "Succès", JOptionPane.INFORMATION_MESSAGE);
            
        // 6. Rafraîchir l'affichage
        chargerTousLesPrets();
       // chargerLivresDisponibles();

    } catch (SQLException e) {
        try {
            if (conn != null) conn.rollback();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        JOptionPane.showMessageDialog(this,
            "Erreur lors de la suppression: " + e.getMessage(),
            "Erreur", JOptionPane.ERROR_MESSAGE);
    } finally {
        try {
            if (conn != null) conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

// Méthodes auxiliaires
private String getStatutPret(Connection conn, String idPret) throws SQLException {
    try (PreparedStatement stmt = conn.prepareStatement(
             "SELECT statut FROM PRET WHERE id_pret = ?")) {
        stmt.setString(1, idPret);
        ResultSet rs = stmt.executeQuery();
        return rs.next() ? rs.getString("statut") : null;
    }
}

private List<ItemPret> getItemsPret(Connection conn, String idPret) throws SQLException {
    List<ItemPret> items = new ArrayList<>();
    try (PreparedStatement stmt = conn.prepareStatement(
             "SELECT id_livre, quantite FROM PRET_ITEM WHERE id_pret = ?")) {
        stmt.setString(1, idPret);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            items.add(new ItemPret(
                rs.getString("id_livre"),
                "", // Titre non nécessaire ici
                rs.getInt("quantite")
            ));
        }
    }
    return items;
}

private void restockerLivres(Connection conn, List<ItemPret> items) throws SQLException {
    try (PreparedStatement stmt = conn.prepareStatement(
             "UPDATE LIVRE SET exemplaire = exemplaire + ? WHERE idlivre = ?")) {
        for (ItemPret item : items) {
            stmt.setInt(1, item.getQuantite());
            stmt.setString(2, item.getIdLivre());
            stmt.addBatch();
        }
        stmt.executeBatch();
    }
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAjouter;
    private javax.swing.JButton btnAjouter1;
    private javax.swing.JButton btnFiltrer;
    private javax.swing.JButton btnRetourner;
    private com.toedter.calendar.JDateChooser dateDebutChooser;
    private com.toedter.calendar.JDateChooser dateFinChooser;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tablePrets;
    // End of variables declaration//GEN-END:variables
}
