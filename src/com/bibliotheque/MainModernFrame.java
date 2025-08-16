/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.bibliotheque;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MainModernFrame extends javax.swing.JFrame {
    
    // Palette de couleurs
    private final Color PRIMARY_COLOR = new Color(40, 53, 85);
    private final Color SECONDARY_COLOR = new Color(246, 248, 252);
    private final Color ACCENT_COLOR = new Color(0, 150, 136);
    private final Color TEXT_PRIMARY = new Color(60, 60, 60);
    private final Color TEXT_SECONDARY = new Color(120, 120, 120);
    
    private JPanel contentPanel;
    private JLabel currentTitleLabel;
    
    // Boutons de la sidebar
    private JButton btnDashboard;
    private JButton btnMembres;
    private JButton btnLivres;
    private JButton btnPret;
    private JButton btnRetour;
    private JButton btnHistorique;
    private JButton btnDeconnexion;

    public MainModernFrame() {
        configureFrame();
        initUI();
        setupButtonActions();
        showPanel(new TableauDeBordPanel(), "Tableau de bord");
    }

    private void configureFrame() {
        setTitle("Bibliothèque - Système de gestion");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setMinimumSize(new Dimension(1024, 768));
        setLocationRelativeTo(null);
    }

    private void initUI() {
        // Panel principal
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(SECONDARY_COLOR);
        
        // En-tête
        mainPanel.add(createHeaderPanel(), BorderLayout.NORTH);
        
        // Corps
        JPanel bodyPanel = new JPanel(new BorderLayout());
        
        // Sidebar
        bodyPanel.add(createSidebarPanel(), BorderLayout.WEST);
        
        // Contenu principal
        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(Color.WHITE);
        
        JPanel contentContainer = new JPanel(new BorderLayout());
        contentContainer.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        currentTitleLabel = new JLabel("", JLabel.LEFT);
        currentTitleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        currentTitleLabel.setForeground(TEXT_PRIMARY);
        contentContainer.add(currentTitleLabel, BorderLayout.NORTH);
        contentContainer.add(contentPanel, BorderLayout.CENTER);
        
        JPanel shadowPanel = new JPanel(new BorderLayout());
        shadowPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        shadowPanel.setBackground(SECONDARY_COLOR);
        shadowPanel.add(contentContainer);
        
        bodyPanel.add(shadowPanel, BorderLayout.CENTER);
        mainPanel.add(bodyPanel, BorderLayout.CENTER);
        
        add(mainPanel);
    }

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(PRIMARY_COLOR);
        panel.setPreferredSize(new Dimension(100, 70));
        panel.setBorder(BorderFactory.createEmptyBorder(0, 25, 0, 25));
        
        JLabel titleLabel = new JLabel("BIBLIOTECH", JLabel.LEFT);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titleLabel.setForeground(Color.WHITE);
        
        JLabel userLabel = new JLabel("Admin  ⚙", JLabel.RIGHT);
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        userLabel.setForeground(Color.WHITE);
        userLabel.setIconTextGap(10);
        
        panel.add(titleLabel, BorderLayout.WEST);
        panel.add(userLabel, BorderLayout.EAST);
        
        return panel;
    }

    private JPanel createSidebarPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(248, 250, 252));
        panel.setPreferredSize(new Dimension(260, 100));
        panel.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, new Color(230, 235, 240)));
        
        // En-tête
        JLabel appTitle = new JLabel("Menu Principal");
        appTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        appTitle.setForeground(PRIMARY_COLOR);
        appTitle.setBorder(BorderFactory.createEmptyBorder(20, 15, 30, 15));
        appTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(appTitle);
        
        // Conteneur boutons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setBackground(new Color(248, 250, 252));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
        
        // Boutons
        btnDashboard = createModernButton("Tableau de bord", true);
        buttonPanel.add(btnDashboard);
        buttonPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        
        btnMembres = createModernButton("Membres", false);
        buttonPanel.add(btnMembres);
        buttonPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        
        btnLivres = createModernButton("Livres", false);
        buttonPanel.add(btnLivres);
        buttonPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        
        btnPret = createModernButton("Prêts", false);
        buttonPanel.add(btnPret);
        buttonPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        
        btnRetour = createModernButton("Retours", false);
        buttonPanel.add(btnRetour);
        buttonPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        
        btnHistorique = createModernButton("Historique", false);
        buttonPanel.add(btnHistorique);
        
        panel.add(buttonPanel);
        panel.add(Box.createVerticalGlue());
        
        // Bouton déconnexion
        btnDeconnexion = createModernButton("Déconnexion", false);
        btnDeconnexion.setForeground(new Color(200, 75, 75));
        btnDeconnexion.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnDeconnexion.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(230, 235, 240)),
            BorderFactory.createEmptyBorder(15, 25, 15, 25)
        ));
        panel.add(btnDeconnexion);
        
        return panel;
    }

    private JButton createModernButton(String text, boolean active) {
        JButton button = new JButton(text);
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setForeground(active ? PRIMARY_COLOR : TEXT_SECONDARY);
        button.setBackground(active ? new Color(235, 241, 255) : new Color(248, 250, 252));
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(10, 20, 10, 20),
            BorderFactory.createEmptyBorder(0, 0, 0, 0)
        ));
        button.setHorizontalAlignment(SwingConstants.LEFT);
        button.setFocusPainted(false);
        
        // Effets survol
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (!button.getBackground().equals(new Color(235, 241, 255))) {
                    button.setBackground(new Color(240, 243, 250));
                    button.setForeground(TEXT_PRIMARY);
                }
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                if (!button.getBackground().equals(new Color(235, 241, 255))) {
                    button.setBackground(new Color(248, 250, 252));
                    button.setForeground(TEXT_SECONDARY);
                }
            }
        });
        
        return button;
    }

    private void setupButtonActions() {
        btnDashboard.addActionListener(e -> showPanel(new TableauDeBordPanel(), ""));
        btnMembres.addActionListener(e -> showPanel(new ModernMembresPanel(), ""));
        btnLivres.addActionListener(e -> showPanel(new ModernListeLivresPanel(), ""));
        btnPret.addActionListener(e -> showPanel(new ModernListePretsPanel(), "Gestion des prêts"));
        btnRetour.addActionListener(e -> showPanel(new ModernRetourPanel(), ""));
        btnHistorique.addActionListener(e -> showPanel(new ModernHistoriqueEmployePanel(), ""));
        
        btnDeconnexion.addActionListener(e -> {
            int response = JOptionPane.showConfirmDialog(
                this, 
                "Êtes-vous sûr de vouloir vous déconnecter?", 
                "Confirmation de déconnexion", 
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
            );
            
            if (response == JOptionPane.YES_OPTION) {
                dispose();
                EventQueue.invokeLater(() -> {
                    LoginModernForm login = new LoginModernForm();
                    login.setVisible(true);
                });
            }
        });
    }

    private void showPanel(JPanel panel, String title) {
        if (panel == null) {
            panel = new JPanel();
            panel.add(new JLabel("Panel non disponible"));
        }
        
        contentPanel.removeAll();
        contentPanel.add(panel, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
        currentTitleLabel.setText(title);
        updateSidebarButtons(title);
    }

    private void updateSidebarButtons(String title) {
        JButton[] buttons = {btnDashboard, btnMembres, btnLivres, btnPret, btnRetour, btnHistorique};
        
        for (JButton button : buttons) {
            boolean active = title.contains(button.getText()) || 
                          (title.equals("Tableau de bord") && button == btnDashboard);
            
            button.setForeground(active ? PRIMARY_COLOR : TEXT_SECONDARY);
            button.setBackground(active ? new Color(235, 241, 255) : new Color(248, 250, 252));
        }
    }

    public static void main(String[] args) {
        // Configuration FlatLaf
        FlatLightLaf.setup();
        UIManager.put("Button.arc", 8);
        UIManager.put("Component.focusWidth", 0);
        UIManager.put("TextComponent.arc", 5);
        
        EventQueue.invokeLater(() -> {
            MainModernFrame frame = new MainModernFrame();
            frame.setVisible(true);
        });
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

  

   


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
