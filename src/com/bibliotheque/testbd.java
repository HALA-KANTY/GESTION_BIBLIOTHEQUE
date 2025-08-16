
package com.bibliotheque;
import com.bibliotheque.utils.DatabaseConnection;
import java.sql.Connection;


public class testbd {
    public static void main(String[] args) {
        try {
            Connection conn = DatabaseConnection.getConnection();
            System.out.println("✅ Connexion à la BD réussie !");
            conn.close();
        } catch (Exception e) {
            System.err.println("❌ Échec de la connexion : " + e.getMessage());
        }
    }

}
