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

public class ModernModificationLivrePanel extends JPanel {
    private JTextField txtDesignation;
    private JSpinner spnExemplaires;
    private JButton btnValider;
    private JButton btnAnnuler;
    private String idLivre;
    
    // Couleurs modernes
    private final Color PRIMARY_COLOR = new Color(40, 53, 85);
    private final Color SECONDARY_COLOR = new Color(246, 248, 252);
    private final Color ACCENT_COLOR = new Color(0, 150, 136);
    private final Color ERROR_COLOR = new Color(231, 76, 60);
    
    public ModernModificationLivrePanel(String idLivre) {
        this.idLivre = idLivre;
        initeComponents();
        initStyles();
        chargerDonneesLivre();
    }
    
    private void initeComponents() {
        setLayout(new BorderLayout());
        setBackground(SECONDARY_COLOR);
        setBorder(new EmptyBorder(30, 50, 30, 50));
        
        // Panel principal
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(SECONDARY_COLOR);
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Titre
        JLabel titleLabel = new JLabel("Modifier le livre");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(PRIMARY_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setBorder(new EmptyBorder(0, 0, 30, 0));
        
        // Panel des champs de formulaire
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(2, 2, 20, 25));
        formPanel.setBackground(SECONDARY_COLOR);
        formPanel.setBorder(new EmptyBorder(20, 50, 40, 50));
        
        // Labels
        JLabel lblDesignation = createLabel("Désignation :");
        JLabel lblExemplaires = createLabel("Nombre d'exemplaires :");
        
        // Champs de saisie
        txtDesignation = createTextField();
        spnExemplaires = new JSpinner(new SpinnerNumberModel(1, 1, 1000, 1));
        
        // Style des composants
        styleSpinner(spnExemplaires);
        
        // Ajout des composants au formulaire
        formPanel.add(lblDesignation);
        formPanel.add(txtDesignation);
        formPanel.add(lblExemplaires);
        formPanel.add(spnExemplaires);
        
        // Panel des boutons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 10));
        buttonPanel.setBackground(SECONDARY_COLOR);
        buttonPanel.setBorder(new EmptyBorder(20, 0, 0, 0));
        
        btnValider = createButton("Enregistrer", ACCENT_COLOR);
        btnAnnuler = createButton("Annuler", ERROR_COLOR);
        
        // Actions des boutons
        btnValider.addActionListener(e -> modifierLivre());
        btnAnnuler.addActionListener(e -> revenirListeLivres());
        
        buttonPanel.add(btnValider);
        buttonPanel.add(btnAnnuler);
        
        // Assemblage des composants
        mainPanel.add(titleLabel);
        mainPanel.add(formPanel);
        mainPanel.add(buttonPanel);
        
        add(mainPanel, BorderLayout.CENTER);
    }
    
    private void initStyles() {
        // Style global pour les champs
        Font fieldFont = new Font("Segoe UI", Font.PLAIN, 16);
        txtDesignation.setFont(fieldFont);
    }
    
    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        label.setForeground(PRIMARY_COLOR);
        return label;
    }
    
    private JTextField createTextField() {
        JTextField textField = new JTextField();
        textField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        textField.setBorder(new CompoundBorder(
            new MatteBorder(0, 0, 2, 0, PRIMARY_COLOR),
            new EmptyBorder(5, 5, 5, 5)
        ));
        textField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        return textField;
    }
    
    private void styleSpinner(JSpinner spinner) {
        spinner.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        spinner.setBorder(new CompoundBorder(
            new MatteBorder(0, 0, 2, 0, PRIMARY_COLOR),
            new EmptyBorder(5, 5, 5, 5)
        ));
        
        // Style du champ de texte du spinner
        JComponent editor = spinner.getEditor();
        if (editor instanceof JSpinner.DefaultEditor) {
            JTextField tf = ((JSpinner.DefaultEditor)editor).getTextField();
            tf.setBackground(Color.WHITE);
            tf.setBorder(null);
        }
    }
    
    private JButton createButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setBorder(new EmptyBorder(12, 30, 12, 30));
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        
        // Effet hover
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(bgColor.darker());
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(bgColor);
            }
        });
        
        return button;
    }
    
    private void chargerDonneesLivre() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "SELECT designation, exemplaire FROM LIVRE WHERE idlivre = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, idLivre);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        txtDesignation.setText(rs.getString("designation"));
                        
                        int exemplaires = rs.getInt("exemplaire");
                        if (exemplaires < 1) exemplaires = 1;
                        
                        spnExemplaires.setValue(exemplaires);
                        
                        try {
                            spnExemplaires.commitEdit();
                        } catch (java.text.ParseException e) {
                            System.err.println("Erreur de validation du spinner: " + e.getMessage());
                        }
                    }
                }
            }
        } catch (SQLException e) {
            showError("Erreur de chargement: " + e.getMessage());
        }
    }
    
    private void modifierLivre() {
        String designation = txtDesignation.getText().trim();
        int exemplaires;
        
        try {
            exemplaires = (Integer)spnExemplaires.getValue();
        } catch (Exception e) {
            exemplaires = 1;
        }

        if (designation.isEmpty()) {
            showError("La désignation est obligatoire");
            return;
        }

        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);
            
            String sql = "UPDATE LIVRE SET designation = ?, exemplaire = ? WHERE idlivre = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, designation);
                stmt.setInt(2, exemplaires);
                stmt.setString(3, idLivre);
                
                int rowsUpdated = stmt.executeUpdate();
                
                if (rowsUpdated > 0) {
                    conn.commit();
                    JOptionPane.showMessageDialog(this, 
                        "Livre modifié avec succès", 
                        "Succès", 
                        JOptionPane.INFORMATION_MESSAGE);
                    
                    revenirListeLivres();
                } else {
                    conn.rollback();
                    showError("Aucune modification effectuée");
                }
            }
        } catch (SQLException e) {
            showError("Erreur de modification: " + e.getMessage());
        }
    }
    
    private void showError(String message) {
        JOptionPane.showMessageDialog(this, 
            message, 
            "Erreur", 
            JOptionPane.ERROR_MESSAGE);
    }
    
    private void revenirListeLivres() {
        Container parent = this.getParent();
        parent.removeAll();
        parent.add(new ModernListeLivresPanel()); // À remplacer par votre panel moderne de liste de livres
        parent.revalidate();
        parent.repaint();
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
