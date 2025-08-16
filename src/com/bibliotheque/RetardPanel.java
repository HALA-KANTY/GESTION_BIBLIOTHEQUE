
package com.bibliotheque;

import com.bibliotheque.utils.DatabaseConnection;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.text.SimpleDateFormat;
import javax.swing.JOptionPane;

public class RetardPanel extends javax.swing.JPanel {

 private DefaultTableModel modelRetards;


    public RetardPanel() {
      initComponents();
        initCustomComponents();
       chargerPretsEnRetard();

    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tableRetards = new javax.swing.JTable();

        tableRetards.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tableRetards);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 858, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(45, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(78, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 446, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void initCustomComponents() {
    // Initialiser le modèle avec les bonnes colonnes
    modelRetards = new DefaultTableModel(
        new Object[][]{}, 
        new String[]{"ID Membre", "Nom", "Livre(s)", "Jours de retard", "Date limite"}
    ) {
        @Override
        public Class<?> getColumnClass(int columnIndex) {
            return switch (columnIndex) {
                case 3 -> Integer.class; // Jours de retard
                default -> String.class;
            };
        }
        
        @Override
        public boolean isCellEditable(int row, int column) {
            return false; // Toutes les cellules non éditables
        }
    };
    
    tableRetards.setModel(modelRetards);
    
    // Configurer les largeurs des colonnes
    tableRetards.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
    if (tableRetards.getColumnModel().getColumnCount() >= 5) {
        tableRetards.getColumnModel().getColumn(0).setPreferredWidth(80);
        tableRetards.getColumnModel().getColumn(1).setPreferredWidth(150);
        tableRetards.getColumnModel().getColumn(2).setPreferredWidth(400);
        tableRetards.getColumnModel().getColumn(3).setPreferredWidth(100);
        tableRetards.getColumnModel().getColumn(4).setPreferredWidth(100);
    }
}

   private void chargerPretsEnRetard() {
    modelRetards.setRowCount(0); // Réinitialiser le modèle

    String sql = "SELECT m.idpers, m.nom, "
               + "GROUP_CONCAT(l.designation SEPARATOR ', ') AS livres, "
               + "DATEDIFF(CURDATE(), p.date_retour_prevue) AS jours_retard, "
               + "p.date_retour_prevue "
               + "FROM PRET p "
               + "JOIN MEMBRE m ON p.id_membre = m.idpers "
               + "JOIN PRET_ITEM pi ON p.id_pret = pi.id_pret "
               + "JOIN LIVRE l ON pi.id_livre = l.idlivre "
               + "WHERE p.statut = 'EN_RETARD' "  // Seulement les retards
               + "GROUP BY m.idpers, m.nom, p.date_retour_prevue "
               + "ORDER BY jours_retard DESC";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        while (rs.next()) {
            modelRetards.addRow(new Object[]{
                rs.getString("idpers"),
                rs.getString("nom"),
                rs.getString("livres"),
                rs.getInt("jours_retard"),
                sdf.format(rs.getDate("date_retour_prevue"))
            });
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, 
            "Erreur lors du chargement des retards : " + e.getMessage(),
            "Erreur", JOptionPane.ERROR_MESSAGE);
        e.printStackTrace();
    }
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tableRetards;
    // End of variables declaration//GEN-END:variables
}
