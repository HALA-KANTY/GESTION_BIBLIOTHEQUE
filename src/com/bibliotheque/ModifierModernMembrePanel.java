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

public class ModifierModernMembrePanel extends JPanel {
    private JTextField txtNom;
    private JComboBox<String> cbSexe;
    private JSpinner spnAge;
    private JTextField txtContact;
    private JButton btnValider;
    private JButton btnAnnuler;
    private String membreId;
    
    // Couleurs modernes
    private final Color PRIMARY_COLOR = new Color(40, 53, 85);
    private final Color SECONDARY_COLOR = new Color(246, 248, 252);
    private final Color ACCENT_COLOR = new Color(0, 150, 136);
    private final Color ERROR_COLOR = new Color(231, 76, 60);
    
    public ModifierModernMembrePanel(String membreId) {
        this.membreId = membreId;
        initeComponents();
        initStyles();
        chargerDonneesMembre();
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
        JLabel titleLabel = new JLabel("Modifier un membre");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(PRIMARY_COLOR);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setBorder(new EmptyBorder(0, 0, 30, 0));
        
        // Panel des champs de formulaire
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(4, 2, 20, 25));
        formPanel.setBackground(SECONDARY_COLOR);
        formPanel.setBorder(new EmptyBorder(20, 50, 40, 50));
        
        // Labels
        JLabel lblNom = createLabel("Nom complet :");
        JLabel lblSexe = createLabel("Sexe :");
        JLabel lblAge = createLabel("Âge :");
        JLabel lblContact = createLabel("Adresse email :");
        
        // Champs de saisie
        txtNom = createTextField();
        cbSexe = new JComboBox<>(new String[]{"Masculin", "Féminin"});
        spnAge = new JSpinner(new SpinnerNumberModel(18, 1, 120, 1));
        txtContact = createTextField();
        
        // Style des composants
        styleComboBox(cbSexe);
        styleSpinner(spnAge);
        
        // Ajout des composants au formulaire
        formPanel.add(lblNom);
        formPanel.add(txtNom);
        formPanel.add(lblSexe);
        formPanel.add(cbSexe);
        formPanel.add(lblAge);
        formPanel.add(spnAge);
        formPanel.add(lblContact);
        formPanel.add(txtContact);
        
        // Panel des boutons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 10));
        buttonPanel.setBackground(SECONDARY_COLOR);
        buttonPanel.setBorder(new EmptyBorder(20, 0, 0, 0));
        
        btnValider = createButton("Enregistrer", ACCENT_COLOR);
        btnAnnuler = createButton("Annuler", ERROR_COLOR);
        
        // Actions des boutons
        btnValider.addActionListener(e -> modifierMembre());
        btnAnnuler.addActionListener(e -> revenirListeMembres());
        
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
        txtNom.setFont(fieldFont);
        txtContact.setFont(fieldFont);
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
    
    private void styleComboBox(JComboBox<String> comboBox) {
        comboBox.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        comboBox.setBackground(Color.WHITE);
        comboBox.setBorder(new CompoundBorder(
            new MatteBorder(0, 0, 2, 0, PRIMARY_COLOR),
            new EmptyBorder(5, 5, 5, 5)
        ));
        comboBox.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, 
                    int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                setBorder(new EmptyBorder(5, 5, 5, 5));
                return this;
            }
        });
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
    
    private void chargerDonneesMembre() {
        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "SELECT nom, sexe, age, contact FROM MEMBRE WHERE idpers = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, membreId);
                try (ResultSet rs = stmt.executeQuery()) {
                    if (rs.next()) {
                        txtNom.setText(rs.getString("nom"));
                        cbSexe.setSelectedItem(rs.getString("sexe"));
                        
                        // Chargement de l'âge avec validation
                        int age = rs.getInt("age");
                        if (age < 0) age = 0; // Valeur minimale
                        
                        spnAge.setValue(age);
                        
                        // Forcer la validation de la valeur
                        try {
                            spnAge.commitEdit();
                        } catch (java.text.ParseException e) {
                            System.err.println("Erreur de validation du spinner: " + e.getMessage());
                        }
                        
                        txtContact.setText(rs.getString("contact"));
                    }
                }
            }
        } catch (SQLException e) {
            showError("Erreur de chargement des données: " + e.getMessage());
        }
    }
    
    private void modifierMembre() {
        // Récupération des valeurs
        String nom = txtNom.getText().trim();
        String sexe = (String) cbSexe.getSelectedItem();
        int age = (int) spnAge.getValue();
        String contact = txtContact.getText().trim();
        
        // Validation des champs
        if (nom.isEmpty() || contact.isEmpty()) {
            showError("Veuillez remplir tous les champs obligatoires");
            return;
        }
        
        if (!contact.contains("@") || !contact.contains(".")) {
            showError("Veuillez entrer une adresse email valide!");
            return;
        }
        
        // Connexion et requête
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(
                "UPDATE MEMBRE SET nom = ?, sexe = ?, age = ?, contact = ? WHERE idpers = ?")) {
            
            pstmt.setString(1, nom);
            pstmt.setString(2, sexe);
            pstmt.setInt(3, age);
            pstmt.setString(4, contact);
            pstmt.setString(5, membreId);
            
            int rowsUpdated = pstmt.executeUpdate();
            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(this, 
                    "Membre modifié avec succès!", 
                    "Succès", 
                    JOptionPane.INFORMATION_MESSAGE);
                revenirListeMembres();
            } else {
                showError("Aucune modification effectuée");
            }
        } catch (SQLException e) {
            showError("Erreur de base de données: " + e.getMessage());
        }
    }
    
    private void showError(String message) {
        JOptionPane.showMessageDialog(this, 
            message, 
            "Erreur", 
            JOptionPane.ERROR_MESSAGE);
    }
    
    private void revenirListeMembres() {
        Container parent = this.getParent();
        parent.removeAll();
        parent.add(new ModernMembresPanel());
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
