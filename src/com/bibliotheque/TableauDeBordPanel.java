/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.bibliotheque;

import com.bibliotheque.utils.DatabaseConnection;
import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class TableauDeBordPanel extends JPanel {
    // Couleurs modernes
    private final Color DARK_BLUE = new Color(29, 37, 57);
    private final Color LIGHT_GRAY = new Color(242, 243, 247);
    private final Color ACCENT_RED = new Color(254, 59, 50);
    private final Color TEXT_COLOR = new Color(80, 80, 80);
    private final Color WHITE = Color.WHITE;
    
    // Couleurs des cartes
    private final Color CARD_1_COLOR = new Color(63, 81, 181);
    private final Color CARD_2_COLOR = new Color(156, 39, 176);
    private final Color CARD_3_COLOR = new Color(233, 30, 99);
    private final Color CARD_4_COLOR = new Color(255, 152, 0);

    private int totalLivres = 0;
    private int totalMembres = 0;
    private int pretsEnCours = 0;
    private int pretsEnRetard = 0;
    private List<String> recentActivities = new ArrayList<>();
    private Map<String, Integer> monthlyLoans = new LinkedHashMap<>();
    private Map<String, Integer> popularBooks = new LinkedHashMap<>();

    public TableauDeBordPanel() {
        initUI();
        loadData();
    }

    private void initUI() {
        setLayout(new BorderLayout());
        setBackground(LIGHT_GRAY);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Header
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        headerPanel.setBackground(LIGHT_GRAY);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        JLabel titleLabel = new JLabel("Tableau de Bord");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titleLabel.setForeground(DARK_BLUE);
        headerPanel.add(titleLabel);
        
        add(headerPanel, BorderLayout.NORTH);
        
        // Main content
        JPanel mainContent = new JPanel();
        mainContent.setLayout(new BoxLayout(mainContent, BoxLayout.Y_AXIS));
        mainContent.setBackground(LIGHT_GRAY);
        
        // Stats cards row
        JPanel cardRow1 = new JPanel(new GridLayout(1, 4, 15, 0));
        cardRow1.setBackground(LIGHT_GRAY);
        cardRow1.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        cardRow1.add(createStatCard("Livres", String.valueOf(totalLivres), "📚", CARD_1_COLOR));
        cardRow1.add(createStatCard("Membres", String.valueOf(totalMembres), "👥", CARD_2_COLOR));
        cardRow1.add(createStatCard("Prêts en cours", String.valueOf(pretsEnCours), "📖", CARD_3_COLOR));
        cardRow1.add(createStatCard("Retards", String.valueOf(pretsEnRetard), "⏱️", CARD_4_COLOR));
        
        mainContent.add(cardRow1);
        
        // Charts row
        JPanel cardRow2 = new JPanel(new GridLayout(1, 2, 15, 0));
        cardRow2.setBackground(LIGHT_GRAY);
        
        cardRow2.add(createChartCard("Prêts par Mois", createMonthlyLoansChart()));
        cardRow2.add(createChartCard("Livres Populaires", createPopularBooksChart()));
        
        mainContent.add(cardRow2);
        
        // Recent activities
        mainContent.add(createRecentActivitiesPanel());
        
        add(mainContent, BorderLayout.CENTER);
    }

    private void loadData() {
        SwingWorker<Void, Void> worker = new SwingWorker<>() {
            @Override
            protected Void doInBackground() throws Exception {
                try (Connection conn = DatabaseConnection.getConnection()) {
                    fetchStatistics(conn);
                    fetchMonthlyLoansData(conn);
                    fetchPopularBooksData(conn);
                    fetchRecentActivities(conn);
                } catch (SQLException e) {
                    throw new RuntimeException("Erreur de connexion à la base de données: " + e.getMessage(), e);
                }
                return null;
            }

            @Override
            protected void done() {
                try {
                    get(); // Pour propager les exceptions
                    refreshUI();
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(TableauDeBordPanel.this, 
                        e.getMessage(), 
                        "Erreur", 
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        };
        worker.execute();
    }

    private void refreshUI() {
        removeAll();
        initUI();
        revalidate();
        repaint();
    }

    private void fetchStatistics(Connection conn) throws SQLException {
        // Total livres
        try (PreparedStatement stmt = conn.prepareStatement("SELECT COUNT(*) FROM livre");
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) totalLivres = rs.getInt(1);
        }
        
        // Total membres
        try (PreparedStatement stmt = conn.prepareStatement("SELECT COUNT(*) FROM membre");
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) totalMembres = rs.getInt(1);
        }
        
        // Prêts en cours
        try (PreparedStatement stmt = conn.prepareStatement(
                "SELECT COUNT(*) FROM pret WHERE statut = 'EN_COURS'");
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) pretsEnCours = rs.getInt(1);
        }
        
        // Prêts en retard
        try (PreparedStatement stmt = conn.prepareStatement(
                "SELECT COUNT(*) FROM pret WHERE statut = 'EN_RETARD' OR (statut = 'EN_COURS' AND date_retour_prevue < CURDATE())");
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) pretsEnRetard = rs.getInt(1);
        }
    }

    private void fetchMonthlyLoansData(Connection conn) throws SQLException {
        // Initialiser les 6 derniers mois
        LocalDate now = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM yyyy");
        for (int i = 5; i >= 0; i--) {
            LocalDate month = now.minusMonths(i);
            monthlyLoans.put(month.format(formatter), 0);
        }

        // Récupérer les données de la base
        try (PreparedStatement stmt = conn.prepareStatement(
                "SELECT DATE_FORMAT(date_pret, '%b %Y') AS month, COUNT(*) AS count " +
                "FROM pret " +
                "WHERE date_pret >= DATE_SUB(CURDATE(), INTERVAL 5 MONTH) " +
                "GROUP BY DATE_FORMAT(date_pret, '%b %Y') " +
                "ORDER BY date_pret");
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                String month = rs.getString("month");
                int count = rs.getInt("count");
                if (monthlyLoans.containsKey(month)) {
                    monthlyLoans.put(month, count);
                }
            }
        }
    }

    private void fetchPopularBooksData(Connection conn) throws SQLException {
        try (PreparedStatement stmt = conn.prepareStatement(
                "SELECT l.designation, COUNT(*) AS count " +
                "FROM pret_item pi " +
                "JOIN livre l ON pi.id_livre = l.idlivre " +
                "GROUP BY pi.id_livre, l.designation " +
                "ORDER BY count DESC LIMIT 5");
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                popularBooks.put(rs.getString("designation"), rs.getInt("count"));
            }
        }
    }

    private void fetchRecentActivities(Connection conn) throws SQLException {
        try (PreparedStatement stmt = conn.prepareStatement(
                "SELECT m.nom, l.designation, p.date_pret " +
                "FROM pret p " +
                "JOIN membre m ON p.id_membre = m.idpers " +
                "JOIN pret_item pi ON p.id_pret = pi.id_pret " +
                "JOIN livre l ON pi.id_livre = l.idlivre " +
                "ORDER BY p.date_pret DESC LIMIT 5");
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                recentActivities.add(rs.getString("nom") + " a emprunté '" + rs.getString("designation") + "'");
            }
        }
    }

    private JPanel createStatCard(String title, String value, String icon, Color bgColor) {
        JPanel card = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                int arc = 15;
                RoundRectangle2D roundedRectangle = new RoundRectangle2D.Float(
                    0, 0, getWidth(), getHeight(), arc, arc);
                
                g2d.setColor(bgColor);
                g2d.fill(roundedRectangle);
            }
        };
        
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        card.setPreferredSize(new Dimension(200, 120));
        
        // Icon
        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font("Segoe UI", Font.PLAIN, 24));
        iconLabel.setForeground(WHITE);
        card.add(iconLabel, BorderLayout.WEST);
        
        // Content
        JPanel contentPanel = new JPanel();
        contentPanel.setOpaque(false);
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        valueLabel.setForeground(WHITE);
        
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        titleLabel.setForeground(WHITE);
        
        contentPanel.add(valueLabel);
        contentPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        contentPanel.add(titleLabel);
        
        card.add(contentPanel, BorderLayout.CENTER);
        
        return card;
    }

    private JPanel createChartCard(String title, JPanel chartPanel) {
        JPanel card = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                int arc = 15;
                RoundRectangle2D roundedRectangle = new RoundRectangle2D.Float(
                    0, 0, getWidth(), getHeight(), arc, arc);
                
                g2d.setColor(WHITE);
                g2d.fill(roundedRectangle);
            }
        };
        
        card.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // Title
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titleLabel.setForeground(DARK_BLUE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        card.add(titleLabel, BorderLayout.NORTH);
        
        // Chart
        card.add(chartPanel, BorderLayout.CENTER);
        
        return card;
    }

    private JPanel createMonthlyLoansChart() {
        JPanel chartPanel = new JPanel(new BorderLayout());
        chartPanel.setBackground(WHITE);
        
        JPanel barChart = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                int width = getWidth();
                int height = getHeight();
                int barWidth = 40;
                int maxValue = monthlyLoans.values().stream().max(Integer::compare).orElse(1);
                
                int x = 50;
                int yBase = height - 50;
                
                // Dessiner les axes
                g2d.setColor(TEXT_COLOR);
                g2d.drawLine(40, 20, 40, yBase); // Axe Y
                g2d.drawLine(40, yBase, width - 20, yBase); // Axe X
                
                // Dessiner les barres
                for (Map.Entry<String, Integer> entry : monthlyLoans.entrySet()) {
                    int barHeight = (int) ((double) entry.getValue() / maxValue * (yBase - 40));
                    
                    // Couleur de la barre
                    Color barColor = new Color(63, 81, 181, 200);
                    g2d.setColor(barColor);
                    g2d.fillRect(x, yBase - barHeight, barWidth, barHeight);
                    
                    // Texte du mois
                    g2d.setColor(TEXT_COLOR);
                    g2d.drawString(entry.getKey(), x + barWidth/2 - 15, yBase + 15);
                    
                    // Valeur
                    g2d.drawString(entry.getValue().toString(), x + barWidth/2 - 5, yBase - barHeight - 5);
                    
                    x += barWidth + 20;
                }
            }
        };
        
        chartPanel.add(barChart, BorderLayout.CENTER);
        return chartPanel;
    }

    private JPanel createPopularBooksChart() {
        JPanel chartPanel = new JPanel(new BorderLayout());
        chartPanel.setBackground(WHITE);
        
        JPanel barChart = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                int width = getWidth();
                int height = getHeight();
                int barHeight = 20;
                int maxValue = popularBooks.values().stream().max(Integer::compare).orElse(1);
                int maxBarWidth = width - 150;
                
                int y = 40;
                
                // Dessiner les barres
                for (Map.Entry<String, Integer> entry : popularBooks.entrySet()) {
                    int barWidth = (int) ((double) entry.getValue() / maxValue * maxBarWidth);
                    
                    // Couleur de la barre
                    Color barColor = new Color(156, 39, 176, 200);
                    g2d.setColor(barColor);
                    g2d.fillRect(100, y, barWidth, barHeight);
                    
                    // Nom du livre
                    g2d.setColor(TEXT_COLOR);
                    String bookName = entry.getKey().length() > 20 ? 
                        entry.getKey().substring(0, 17) + "..." : entry.getKey();
                    g2d.drawString(bookName, 10, y + barHeight/2 + 5);
                    
                    // Valeur
                    g2d.drawString(entry.getValue().toString(), 110 + barWidth, y + barHeight/2 + 5);
                    
                    y += barHeight + 15;
                }
            }
        };
        
        chartPanel.add(barChart, BorderLayout.CENTER);
        return chartPanel;
    }

    private JPanel createRecentActivitiesPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(230, 230, 230)),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        JLabel titleLabel = new JLabel("Activités Récentes");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titleLabel.setForeground(DARK_BLUE);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(titleLabel);
        
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        if (recentActivities.isEmpty()) {
            JLabel noDataLabel = new JLabel("Aucune activité récente");
            noDataLabel.setForeground(TEXT_COLOR);
            panel.add(noDataLabel);
        } else {
            for (String activity : recentActivities) {
                JPanel activityPanel = new JPanel(new BorderLayout());
                activityPanel.setBackground(WHITE);
                activityPanel.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
                
                JLabel dotLabel = new JLabel("•");
                dotLabel.setForeground(ACCENT_RED);
                dotLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
                
                JLabel activityLabel = new JLabel(activity);
                activityLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
                activityLabel.setForeground(TEXT_COLOR);
                
                activityPanel.add(dotLabel, BorderLayout.WEST);
                activityPanel.add(activityLabel, BorderLayout.CENTER);
                
                panel.add(activityPanel);
                panel.add(Box.createRigidArea(new Dimension(0, 5)));
            }
        }
        
        return panel;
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
