package com.bibliotheque;

import com.bibliotheque.utils.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PretManager {
    public void creerPret(String idMembre, List<ItemPret> items) throws SQLException {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false);
            
            // 1. Créer le prêt
            String idPret = "PRET_" + System.currentTimeMillis();
            String sqlPret = "INSERT INTO PRET VALUES (?, ?, NOW(), DATE_ADD(NOW(), INTERVAL 14 DAY))";
            
            try (PreparedStatement stmt = conn.prepareStatement(sqlPret)) {
                stmt.setString(1, idPret);
                stmt.setString(2, idMembre);
                stmt.executeUpdate();
            }
            
            // 2. Ajouter les items
            String sqlItem = "INSERT INTO PRET_ITEM VALUES (?, ?, ?)";
            String sqlUpdateStock = "UPDATE LIVRE SET exemplaire = exemplaire - ? WHERE idlivre = ?";
            
            try (PreparedStatement stmtItem = conn.prepareStatement(sqlItem);
                 PreparedStatement stmtStock = conn.prepareStatement(sqlUpdateStock)) {
                
                for (ItemPret item : items) {
                    // Ajouter item
                    stmtItem.setString(1, idPret);
                    stmtItem.setString(2, item.getIdLivre());
                    stmtItem.setInt(3, item.getQuantite());
                    stmtItem.addBatch();
                    
                    // Mettre à jour stock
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
}