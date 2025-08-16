/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.bibliotheque;

import com.bibliotheque.ListeLivres.ActionCellEditor;
import com.bibliotheque.ListeLivres.ActionCellRenderer;
import com.bibliotheque.utils.DatabaseConnection;
import com.bibliotheque.utils.EmailNotifier;
import com.toedter.calendar.JDateChooser;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;

public class ModernListePretsPanel extends JPanel {
    private JTable tablePrets;
    private DefaultTableModel tableModel;
    private JButton btnAjouter, btnRetardataires, btnFiltrer, btnReset;
    private JDateChooser dateDebutChooser, dateFinChooser;
    
    // Couleurs modernes
    private final Color PRIMARY_COLOR = new Color(54, 90, 90); // Teinte vert/bleu foncé
    private final Color SECONDARY_COLOR = new Color(246, 248, 252); // Fond clair
    private final Color ACCENT_COLOR = new Color(0, 150, 136); // Teinte verte
    private final Color WARNING_COLOR = new Color(220, 50, 50); // Rouge pour les retards
    private final Color TEXT_PRIMARY = new Color(60, 60, 60);
    private final Color TEXT_SECONDARY = new Color(120, 120, 120);

    public ModernListePretsPanel() {
        initUI();
        initTable();
        chargerTousLesPrets();
       

    }

    private void initUI() {
        setLayout(new BorderLayout());
        setBackground(SECONDARY_COLOR);
        setBorder(new EmptyBorder(20, 20, 20, 20));

        // Panel de contrôle supérieur
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(SECONDARY_COLOR);
        topPanel.setBorder(new EmptyBorder(0, 0, 20, 0));

        // Panel pour les boutons d'action
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        buttonPanel.setBackground(SECONDARY_COLOR);

        // Bouton Ajouter
        btnAjouter = createStyledButton("Ajouter un prêt", PRIMARY_COLOR);
        btnAjouter.addActionListener(e -> {
            JPanel contentPanel = (JPanel) getParent();
            contentPanel.removeAll();
            contentPanel.add(new ModernPretPanel());
            contentPanel.revalidate();
            contentPanel.repaint();
        });
        
        // Bouton Retardataires
        btnRetardataires = createStyledButton("NON RENDUS", WARNING_COLOR);
        btnRetardataires.addActionListener(e -> {
            JPanel contentPanel = (JPanel) getParent();
            contentPanel.removeAll();
            contentPanel.add(new ModernRetardPanel());
            contentPanel.revalidate();
            contentPanel.repaint();
        });

        buttonPanel.add(btnAjouter);
        buttonPanel.add(btnRetardataires);

        // Panel pour les filtres
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        filterPanel.setBackground(SECONDARY_COLOR);

        // Date début
        JPanel dateDebutPanel = new JPanel(new BorderLayout());
        dateDebutPanel.setBackground(SECONDARY_COLOR);
        JLabel lblDebut = new JLabel("Du:");
        lblDebut.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblDebut.setBorder(new EmptyBorder(0, 0, 5, 5));
        dateDebutPanel.add(lblDebut, BorderLayout.NORTH);
        
        dateDebutChooser = new JDateChooser();
        dateDebutChooser.setDateFormatString("dd/MM/yyyy");
        dateDebutChooser.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        dateDebutChooser.setPreferredSize(new Dimension(150, 30));
        dateDebutPanel.add(dateDebutChooser, BorderLayout.CENTER);

        // Date fin
        JPanel dateFinPanel = new JPanel(new BorderLayout());
        dateFinPanel.setBackground(SECONDARY_COLOR);
        JLabel lblFin = new JLabel("Au:");
        lblFin.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblFin.setBorder(new EmptyBorder(0, 0, 5, 5));
        dateFinPanel.add(lblFin, BorderLayout.NORTH);
        
        dateFinChooser = new JDateChooser();
        dateFinChooser.setDateFormatString("dd/MM/yyyy");
        dateFinChooser.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        dateFinChooser.setPreferredSize(new Dimension(150, 30));
        dateFinPanel.add(dateFinChooser, BorderLayout.CENTER);

        // Bouton Filtrer
        btnFiltrer = createStyledButton("Filtrer", ACCENT_COLOR);
        btnFiltrer.addActionListener(e -> filtrerPrets());

        // Bouton Reset
        btnReset = createStyledButton("Réinitialiser", TEXT_SECONDARY);
        btnReset.addActionListener(e -> chargerTousLesPrets());

        filterPanel.add(dateDebutPanel);
        filterPanel.add(dateFinPanel);
        filterPanel.add(btnFiltrer);
        filterPanel.add(btnReset);

        topPanel.add(buttonPanel, BorderLayout.WEST);
        topPanel.add(filterPanel, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

        // Tableau avec scroll pane
        JPanel tableWrapper = new JPanel(new BorderLayout());
        tableWrapper.setBackground(SECONDARY_COLOR);
        tableWrapper.setBorder(new EmptyBorder(10, 0, 0, 0));

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.setViewportBorder(BorderFactory.createEmptyBorder());
        scrollPane.setBackground(SECONDARY_COLOR);

        tablePrets = new JTable();
        tablePrets.setFillsViewportHeight(true);
        scrollPane.setViewportView(tablePrets);
        tableWrapper.add(scrollPane, BorderLayout.CENTER);

        add(tableWrapper, BorderLayout.CENTER);
    }

    private JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBorder(new EmptyBorder(10, 20, 10, 20));
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    private void initTable() {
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
        tablePrets.setRowHeight(50);
        tablePrets.setShowGrid(false);
        tablePrets.setIntercellSpacing(new Dimension(0, 0));
        tablePrets.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablePrets.setAutoResizeMode(JTable.AUTO_RESIZE_LAST_COLUMN);
        
        // Style du header
        JTableHeader header = tablePrets.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setBackground(PRIMARY_COLOR);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(header.getWidth(), 45));
        header.setReorderingAllowed(false);
        
        // Style des cellules
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        centerRenderer.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        // Alternance des couleurs de ligne et style conditionnel
        tablePrets.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, 
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, 
                        isSelected, hasFocus, row, column);
                
                c.setFont(new Font("Segoe UI", Font.PLAIN, 14));
                
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(255, 255, 255));
                }
                
                // Style conditionnel pour les retards
                if (column == 5 && "EN_RETARD".equals(value)) {
                    c.setForeground(WARNING_COLOR);
                    c.setFont(c.getFont().deriveFont(Font.BOLD));
                } else if (column == 6 && value != null && (int)value > 0) {
                    c.setForeground(WARNING_COLOR);
                    c.setFont(c.getFont().deriveFont(Font.BOLD));
                } else {
                    c.setForeground(TEXT_PRIMARY);
                }
                
                // Alignement
                if (column == 6) {
                    ((JLabel) c).setHorizontalAlignment(SwingConstants.CENTER);
                } else {
                    ((JLabel) c).setHorizontalAlignment(SwingConstants.LEFT);
                }
                
                return c;
            }
        });
        
        // Configuration des colonnes
        int[] widths = {80, 150, 150, 120, 120, 100, 80, 180};
        for (int i = 0; i < widths.length; i++) {
            tablePrets.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        }
        
        // Colonne Actions
        tablePrets.getColumnModel().getColumn(7).setCellRenderer(new ActionCellRenderer());
        tablePrets.getColumnModel().getColumn(7).setCellEditor(new ActionCellEditor());
    }

    private void filtrerPrets() {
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
        private final JButton btnNotify;
        private final JButton btnDelete;

        public ActionCellRenderer() {
            setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));
            setOpaque(true);
            
            btnNotify = new JButton("Notifier");
            btnDelete = new JButton("Supprimer");
            
            // Style des boutons
            styleButton(btnNotify, new Color(70, 130, 180)); // Bleu
            styleButton(btnDelete, new Color(220, 20, 60)); // Rouge
            
            // Rendre les boutons non cliquables dans le renderer
            btnNotify.setEnabled(true);
            btnDelete.setEnabled(true);
            
            add(btnNotify);
            add(btnDelete);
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
    
    class ActionCellEditor extends AbstractCellEditor implements TableCellEditor {
        private final JPanel panel;
        private final JButton btnNotify;
        private final JButton btnDelete;
        private String currentId;

        public ActionCellEditor() {
            panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
            panel.setOpaque(true);
            
            btnNotify = new JButton("Notifier");
            btnDelete = new JButton("Supprimer");
            
            // Style des boutons
            styleButton(btnNotify, new Color(70, 130, 180)); // Bleu
            styleButton(btnDelete, new Color(220, 20, 60)); // Rouge
            
            // Gestion des événements
            btnNotify.addActionListener(e -> {
                fireEditingStopped();
                envoyerNotification(currentId); 
            });
            
            btnDelete.addActionListener(e -> {
                fireEditingStopped();
                supprimerPret(currentId);
            });
            
            panel.add(btnNotify);
            panel.add(btnDelete);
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

    public void verifierEtNotifierPrets() {
    try (Connection conn = DatabaseConnection.getConnection()) {
        // Requête pour trouver les prêts à notifier
        String sql = "SELECT p.id_pret, m.nom, m.contact, l.designation, " +
                   "p.date_pret, p.date_retour_prevue, p.statut, " +
                   "DATEDIFF(p.date_retour_prevue, CURDATE()) AS jours_restants " +
                   "FROM PRET p " +
                   "JOIN MEMBRE m ON p.id_membre = m.idpers " +
                   "JOIN PRET_ITEM pi ON p.id_pret = pi.id_pret " +
                   "JOIN LIVRE l ON pi.id_livre = l.idlivre " +
                   "WHERE (p.statut = 'EN_COURS' AND DATEDIFF(p.date_retour_prevue, CURDATE()) <= 5 AND DATEDIFF(p.date_retour_prevue, CURDATE()) >= 0) " +
                   "OR (p.statut = 'EN_RETARD' AND (p.derniere_notification IS NULL OR DATEDIFF(CURDATE(), p.derniere_notification) >= 1))";
        
        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            
            while (rs.next()) {
                String idPret = rs.getString("id_pret");
                String nom = rs.getString("nom");
                String email = rs.getString("contact");
                String livre = rs.getString("designation");
                Date datePret = rs.getDate("date_pret");
                Date dateRetour = rs.getDate("date_retour_prevue");
                String statut = rs.getString("statut");
                int joursRestants = rs.getInt("jours_restants");
                
                // Envoyer l'email
                boolean envoye = EmailNotifier.envoyerNotificationMembre(
                    nom, email, livre, datePret, dateRetour, joursRestants);
                
                if (envoye) {
                    // Mettre à jour la date de dernière notification
                    try (PreparedStatement updateStmt = conn.prepareStatement(
                            "UPDATE PRET SET derniere_notification = CURDATE() WHERE id_pret = ?")) {
                        updateStmt.setString(1, idPret);
                        updateStmt.executeUpdate();
                    }
                    
                    System.out.println("Notification envoyée pour le prêt " + idPret + 
                                      " à " + email + " - Jours restants: " + joursRestants);
                }
            }
        }
    } catch (SQLException e) {
        System.err.println("Erreur lors de la vérification des prêts à notifier: " + e.getMessage());
        e.printStackTrace();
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

    // Classe interne pour représenter un item de prêt
    private static class ItemPret {
        private final String idLivre;
        private final String titre;
        private final int quantite;

        public ItemPret(String idLivre, String titre, int quantite) {
            this.idLivre = idLivre;
            this.titre = titre;
            this.quantite = quantite;
        }

        public String getIdLivre() {
            return idLivre;
        }

        public String getTitre() {
            return titre;
        }

        public int getQuantite() {
            return quantite;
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
