 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.bibliotheque;

import com.bibliotheque.utils.DatabaseConnection;
import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.*;

public class LoginModernForm extends javax.swing.JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;

    // Couleurs de la palette
    private final Color DARK_BLUE = new Color(29, 37, 57);   // #1d2539
    private final Color LIGHT_GRAY = new Color(242, 243, 247); // #f2f3f7
    private final Color ACCENT_RED = new Color(254, 59, 50);  // #fe3b32
    private final Color TEXT_COLOR = new Color(80, 80, 80);    // #505050

    public LoginModernForm() {
        configureFrame();
        initUI();
    }

    private void configureFrame() {
        setTitle("Connexion - Bibliothèque");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setMinimumSize(new Dimension(400, 500));
        setLocationRelativeTo(null);
    }

    private void initUI() {
        // Panel principal avec fond clair
        JPanel mainPanel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(LIGHT_GRAY);
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Panel de contenu centré avec ombre
        JPanel contentPanel = new JPanel(new GridBagLayout());
        contentPanel.setOpaque(false);

        // Panel de formulaire avec fond blanc et ombre
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 1, 1, 1, new Color(230, 230, 230)),
            BorderFactory.createEmptyBorder(30, 30, 30, 30)
        ));
        formPanel.setPreferredSize(new Dimension(400, 500));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 0, 10, 0);
        gbc.weightx = 1.0;

        // Titre
        JLabel titleLabel = new JLabel("CONNEXION", JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(DARK_BLUE);
        gbc.insets = new Insets(0, 0, 20, 0);
        formPanel.add(titleLabel, gbc);

        // Sous-titre
        JLabel subtitleLabel = new JLabel("Accédez à votre espace personnel", JLabel.CENTER);
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(TEXT_COLOR);
        gbc.insets = new Insets(0, 0, 30, 0);
        formPanel.add(subtitleLabel, gbc);

        // Label et champ utilisateur
        JLabel userLabel = new JLabel("Nom d'utilisateur");
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        userLabel.setForeground(TEXT_COLOR);
        userLabel.setHorizontalAlignment(JLabel.LEFT);
        gbc.insets = new Insets(0, 0, 5, 0);
        formPanel.add(userLabel, gbc);

        txtUsername = createModernTextField();
        gbc.insets = new Insets(0, 0, 15, 0);
        formPanel.add(txtUsername, gbc);

        // Label et champ mot de passe
        JLabel passLabel = new JLabel("Mot de passe");
        passLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passLabel.setForeground(TEXT_COLOR);
        passLabel.setHorizontalAlignment(JLabel.LEFT);
        gbc.insets = new Insets(0, 0, 5, 0);
        formPanel.add(passLabel, gbc);

        txtPassword = createModernPasswordField();
        gbc.insets = new Insets(0, 0, 20, 0);
        formPanel.add(txtPassword, gbc);

        // Bouton de connexion
        JButton loginButton = createModernButton("SE CONNECTER");
        loginButton.addActionListener(e -> performLogin());
        gbc.insets = new Insets(20, 0, 15, 0);
        formPanel.add(loginButton, gbc);

        // Lien mot de passe oublié
        JLabel forgotPassword = new JLabel("Mot de passe oublié ?", JLabel.CENTER);
        forgotPassword.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        forgotPassword.setForeground(TEXT_COLOR);
        forgotPassword.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        forgotPassword.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                JOptionPane.showMessageDialog(LoginModernForm.this, 
                    "Contactez l'administrateur pour réinitialiser votre mot de passe", 
                    "Mot de passe oublié", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
            
            @Override
            public void mouseEntered(MouseEvent e) {
                forgotPassword.setForeground(ACCENT_RED);
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                forgotPassword.setForeground(TEXT_COLOR);
            }
        });
        gbc.insets = new Insets(5, 0, 0, 0);
        formPanel.add(forgotPassword, gbc);

        contentPanel.add(formPanel);
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        add(mainPanel);
    }

    private JTextField createModernTextField() {
        JTextField field = new JTextField();
        field.setPreferredSize(new Dimension(300, 40));
        field.setMinimumSize(new Dimension(200, 40));
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 1, 1, 1, new Color(220, 220, 220)),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        return field;
    }

    private JPasswordField createModernPasswordField() {
        JPasswordField field = new JPasswordField();
        field.setPreferredSize(new Dimension(300, 40));
        field.setMinimumSize(new Dimension(200, 40));
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(1, 1, 1, 1, new Color(220, 220, 220)),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));
        return field;
    }

    private JButton createModernButton(String text) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(300, 45));
        button.setMinimumSize(new Dimension(200, 45));
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setForeground(Color.WHITE);
        button.setBackground(DARK_BLUE);
        button.setBorder(BorderFactory.createEmptyBorder());
        button.setFocusPainted(false);
        
        // Effet hover
        button.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(20, 30, 50));
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(DARK_BLUE);
            }
        });
        
        return button;
    }

    private void performLogin() {
        String username = txtUsername.getText();
        String password = new String(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            showError("Veuillez remplir tous les champs");
            return;
        }

        try (Connection conn = DatabaseConnection.getConnection()) {
            String sql = "SELECT password FROM UTILISATEUR WHERE username = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                String dbPassword = rs.getString("password");
                if (password.equals(dbPassword)) {
                    JOptionPane.showMessageDialog(this, "Connexion réussie !");
                    new MainModernFrame().setVisible(true);
                    this.dispose();
                } else {
                    showError("Mot de passe incorrect");
                }
            } else {
                showError("Utilisateur inconnu");
            }
        } catch (SQLException e) {
            showError("Erreur de connexion à la base de données");
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, 
            message, 
            "Erreur", 
            JOptionPane.ERROR_MESSAGE);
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

    /**
     * @param args the command line arguments
     */
   public static void main(String[] args) {
        FlatLightLaf.setup();
        
        // Configuration FlatLaf
        UIManager.put("Button.arc", 8);
        UIManager.put("TextComponent.arc", 8);
        UIManager.put("Component.focusWidth", 0);
        UIManager.put("Component.innerFocusWidth", 0);
        
        SwingUtilities.invokeLater(() -> {
            new LoginModernForm().setVisible(true);
        });
    }



    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
