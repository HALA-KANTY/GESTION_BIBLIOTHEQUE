/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.bibliotheque;

import com.bibliotheque.utils.DatabaseConnection;
import com.bibliotheque.utils.PdfGenerator;
import com.toedter.calendar.JDateChooser;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.event.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.io.File;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;
import java.util.Date;

public class ModernPretPanel extends JPanel {
    // Couleurs modernes
    private final Color PRIMARY_COLOR = new Color(40, 53, 85);
    private final Color SECONDARY_COLOR = new Color(246, 248, 252);
    private final Color ACCENT_COLOR = new Color(0, 150, 136);
    private final Color ERROR_COLOR = new Color(231, 76, 60);
    
    // Composants
    private JComboBox<String> cmbMembres;
    private JComboBox<String> cmbLivres;
    private JLabel lblStock;
    private JSpinner spnQuantite;
    private JDateChooser dateChooserPret;
    private JDateChooser dateChooserRetour;
    private JList<ItemPret> listPanier;
    private DefaultListModel<ItemPret> panierModel;
    private JLabel lblTotal;
    
    public ModernPretPanel() {
        initeComponents();
        initStyles();
        initData();
    }
    
    private void initeComponents() {
        setLayout(new BorderLayout());
        setBackground(SECONDARY_COLOR);
        setBorder(new EmptyBorder(20, 30, 20, 30));
        
        // Panel principal avec titre
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(SECONDARY_COLOR);
        
        // Titre
        JLabel titleLabel = new JLabel("Nouveau Prêt", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(PRIMARY_COLOR);
        titleLabel.setBorder(new EmptyBorder(0, 0, 30, 0));
        
        // Panel de contenu (formulaire + panier)
        JPanel contentPanel = new JPanel(new GridLayout(1, 2, 30, 0));
        contentPanel.setBackground(SECONDARY_COLOR);
        
        // Panel de formulaire
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(SECONDARY_COLOR);
        formPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        // Section Membre
        JPanel membrePanel = createSectionPanel("Membre");
        cmbMembres = new JComboBox<>();
        membrePanel.add(createLabel("Sélectionnez un membre :"));
        membrePanel.add(Box.createRigidArea(new Dimension(0, 5)));
        membrePanel.add(cmbMembres);
        
        // Section Livre
        JPanel livrePanel = createSectionPanel("Livre");
        cmbLivres = new JComboBox<>();
        lblStock = new JLabel("Stock disponible : 0");
        spnQuantite = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        
        JButton btnAjouter = createButton("Ajouter au panier", ACCENT_COLOR);
        btnAjouter.addActionListener(e -> ajouterLivreAuPanier());
        
        livrePanel.add(createLabel("Sélectionnez un livre :"));
        livrePanel.add(Box.createRigidArea(new Dimension(0, 5)));
        livrePanel.add(cmbLivres);
        livrePanel.add(Box.createRigidArea(new Dimension(0, 15)));
        livrePanel.add(lblStock);
        livrePanel.add(Box.createRigidArea(new Dimension(0, 15)));
        livrePanel.add(createLabel("Quantité :"));
        livrePanel.add(Box.createRigidArea(new Dimension(0, 5)));
        livrePanel.add(spnQuantite);
        livrePanel.add(Box.createRigidArea(new Dimension(0, 20)));
        livrePanel.add(btnAjouter);
        
        // Section Dates
        JPanel datePanel = createSectionPanel("Dates");
        dateChooserPret = new JDateChooser();
        dateChooserRetour = new JDateChooser();
        
        // Définir les dates par défaut
        dateChooserPret.setDate(new Date());
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, 14);
        dateChooserRetour.setDate(cal.getTime());
        
        datePanel.add(createLabel("Date de prêt :"));
        datePanel.add(Box.createRigidArea(new Dimension(0, 5)));
        datePanel.add(dateChooserPret);
        datePanel.add(Box.createRigidArea(new Dimension(0, 15)));
        datePanel.add(createLabel("Date de retour prévue :"));
        datePanel.add(Box.createRigidArea(new Dimension(0, 5)));
        datePanel.add(dateChooserRetour);
        
        // Ajout des sections au formulaire
        formPanel.add(membrePanel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        formPanel.add(livrePanel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        formPanel.add(datePanel);
        
        // Panel du panier
        JPanel panierPanel = new JPanel(new BorderLayout());
        panierPanel.setBackground(Color.WHITE);
        panierPanel.setBorder(BorderFactory.createCompoundBorder(
            new MatteBorder(1, 1, 1, 1, new Color(230, 230, 230)),
            new EmptyBorder(20, 20, 20, 20)
        ));
        
        // Titre du panier
        JLabel panierTitle = new JLabel("Panier", SwingConstants.CENTER);
        panierTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        panierTitle.setForeground(PRIMARY_COLOR);
        panierTitle.setBorder(new EmptyBorder(0, 0, 15, 0));
        
        // Liste du panier - MODIFICATION PRINCIPALE ICI
        panierModel = new DefaultListModel<>();
        listPanier = new JList<>(panierModel);
        listPanier.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, 
                    boolean isSelected, boolean cellHasFocus) {
                ItemPret item = (ItemPret) value;
                String displayText = item.getTitre() + " (x" + item.getQuantite() + ")";
                return super.getListCellRendererComponent(list, displayText, index, isSelected, cellHasFocus);
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(listPanier);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        
        // Panel des boutons du panier
        JPanel panierButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        panierButtonPanel.setBackground(Color.WHITE);
        panierButtonPanel.setBorder(new EmptyBorder(15, 0, 0, 0));
        
        JButton btnVider = createButton("Vider le panier", ERROR_COLOR);
        btnVider.addActionListener(e -> viderPanier());
        
        JButton btnValider = createButton("Valider le prêt", ACCENT_COLOR);
        btnValider.addActionListener(e -> validerPret());
        
        panierButtonPanel.add(btnVider);
        panierButtonPanel.add(btnValider);
        
        // Total
        lblTotal = new JLabel("Total : 0 livre(s)", SwingConstants.CENTER);
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTotal.setForeground(PRIMARY_COLOR);
        lblTotal.setBorder(new EmptyBorder(15, 0, 0, 0));
        
        // Assemblage du panier
        panierPanel.add(panierTitle, BorderLayout.NORTH);
        panierPanel.add(scrollPane, BorderLayout.CENTER);
        panierPanel.add(lblTotal, BorderLayout.SOUTH);
        panierPanel.add(panierButtonPanel, BorderLayout.SOUTH);
        
        // Ajout des panels au contentPanel
        contentPanel.add(formPanel);
        contentPanel.add(panierPanel);
        
        // Assemblage final
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        add(mainPanel, BorderLayout.CENTER);
    }
    
    private void initStyles() {
        // Style des combobox
        styleComboBox(cmbMembres);
        styleComboBox(cmbLivres);
        
        // Style des date chooser
        dateChooserPret.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        dateChooserRetour.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        
        // Style du spinner
        styleSpinner(spnQuantite);
        
        // Style de la liste
        listPanier.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        listPanier.setFixedCellHeight(30);
        listPanier.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }
    
    private void initData() {
        chargerMembres();
        chargerLivresDisponibles();
        
        // Écouteurs
        cmbLivres.addActionListener(e -> updateStockDisplay());
        dateChooserPret.addPropertyChangeListener("date", e -> updateDateRetour());
    }
    
    private JPanel createSectionPanel(String title) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(SECONDARY_COLOR);
        panel.setBorder(BorderFactory.createCompoundBorder(
            new TitledBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                title,
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 16),
                PRIMARY_COLOR
            ),
            new EmptyBorder(15, 15, 15, 15)
        ));
        return panel;
    }
    
    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        label.setForeground(new Color(80, 80, 80));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }
    
    private void styleComboBox(JComboBox<String> comboBox) {
        comboBox.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        comboBox.setBackground(Color.WHITE);
        comboBox.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            new EmptyBorder(5, 5, 5, 5)
        ));
        comboBox.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
    }
    
    private void styleSpinner(JSpinner spinner) {
        spinner.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        spinner.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            new EmptyBorder(5, 5, 5, 5)
        ));
        spinner.setMaximumSize(new Dimension(100, 35));
        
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
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setBorder(new EmptyBorder(8, 20, 8, 20));
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        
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
    
    // --- Méthodes de gestion des données ---
    private void chargerMembres() {
        cmbMembres.removeAllItems();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT idpers, nom FROM MEMBRE");
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                cmbMembres.addItem(rs.getString("idpers") + " - " + rs.getString("nom"));
            }
        } catch (SQLException e) {
            showError("Erreur chargement membres: " + e.getMessage());
        }
    }
    
    private void chargerLivresDisponibles() {
        cmbLivres.removeAllItems();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                 "SELECT idlivre, designation, exemplaire FROM LIVRE WHERE exemplaire > 0");
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                String item = rs.getString("idlivre") + " - " + rs.getString("designation");
                cmbLivres.addItem(item);
                cmbLivres.putClientProperty(rs.getString("idlivre"), rs.getInt("exemplaire"));
            }
            
            updateStockDisplay();
        } catch (SQLException e) {
            showError("Erreur chargement livres: " + e.getMessage());
        }
    }
    
    private void updateStockDisplay() {
        if (cmbLivres.getSelectedItem() != null) {
            String selected = (String) cmbLivres.getSelectedItem();
            String idLivre = selected.split(" - ")[0];
            Integer stock = (Integer) cmbLivres.getClientProperty(idLivre);
            lblStock.setText("Stock disponible : " + stock);
            
            SpinnerNumberModel model = (SpinnerNumberModel) spnQuantite.getModel();
            model.setMaximum(Math.max(1, stock));
        }
    }
    
    private void updateDateRetour() {
        Calendar cal = Calendar.getInstance();
        cal.setTime(dateChooserPret.getDate());
        cal.add(Calendar.DAY_OF_MONTH, 14);
        dateChooserRetour.setDate(cal.getTime());
    }
    
    // --- Gestion du panier ---
    private void ajouterLivreAuPanier() {
        if (cmbLivres.getSelectedItem() == null) return;
        
        String selected = (String) cmbLivres.getSelectedItem();
        String[] parts = selected.split(" - ");
        String idLivre = parts[0];
        String titre = parts[1];
        int quantite = (int) spnQuantite.getValue();
        int stock = (Integer) cmbLivres.getClientProperty(idLivre);
        
        if (quantite > stock) {
            showError("Stock insuffisant !");
            return;
        }
        
        // Mise à jour si existe déjà
        for (int i = 0; i < panierModel.size(); i++) {
            ItemPret item = panierModel.getElementAt(i);
            if (item.getIdLivre().equals(idLivre)) {
                item.setQuantite(item.getQuantite() + quantite);
                panierModel.set(i, item);
                mettreAJourAffichagePanier(idLivre, stock - quantite);
                return;
            }
        }
        
        // Nouvel item
        panierModel.addElement(new ItemPret(idLivre, titre, quantite));
        mettreAJourAffichagePanier(idLivre, stock - quantite);
    }
    
    private void mettreAJourAffichagePanier(String idLivre, int nouveauStock) {
        cmbLivres.putClientProperty(idLivre, nouveauStock);
        updateStockDisplay();
        firePanierChanged();
        updatePanierTotal();
    }
    
   private void firePanierChanged() {
    // Sauvegarder la sélection actuelle
    int selectedIndex = listPanier.getSelectedIndex();
    
    // Créer un modèle compatible avec JList<String>
    DefaultListModel<String> tempModel = new DefaultListModel<>();
    for (int i = 0; i < panierModel.size(); i++) {
        ItemPret item = panierModel.getElementAt(i);
        tempModel.addElement(item.getTitre() + " (x" + item.getQuantite() + ")");
    }
    
    listPanier.setModel(panierModel);
    
    // Restaurer la sélection
    if (selectedIndex >= 0 && selectedIndex < listPanier.getModel().getSize()) {
        listPanier.setSelectedIndex(selectedIndex);
    }
}
    
    private void updatePanierTotal() {
        int totalItems = panierModel.size();
        int quantiteTotale = 0;
        
        for (int i = 0; i < totalItems; i++) {
            quantiteTotale += panierModel.getElementAt(i).getQuantite();
        }
        
        lblTotal.setText("Total : " + quantiteTotale + " livre(s)");
    }
    
    private void viderPanier() {
        for (int i = 0; i < panierModel.size(); i++) {
            ItemPret item = panierModel.getElementAt(i);
            restockerLivre(item.getIdLivre(), item.getQuantite());
        }
        panierModel.clear();
        firePanierChanged();
        updatePanierTotal();
    }
    
    private void restockerLivre(String idLivre, int quantite) {
        for (int i = 0; i < cmbLivres.getItemCount(); i++) {
            String item = (String) cmbLivres.getItemAt(i);
            if (item.startsWith(idLivre + " - ")) {
                int currentStock = (Integer) cmbLivres.getClientProperty(idLivre);
                cmbLivres.putClientProperty(idLivre, currentStock + quantite);
                updateStockDisplay();
                break;
            }
        }
    }
    
    // --- Validation du prêt ---
    private void validerPret() {
        if (panierModel.isEmpty()) {
            showError("Veuillez ajouter au moins un livre au panier !");
            return;
        }
        
        if (cmbMembres.getSelectedItem() == null) {
            showError("Veuillez sélectionner un membre !");
            return;
        }
        
        try {
            // 1. Enregistrement du prêt
            String idMembre = ((String) cmbMembres.getSelectedItem()).split(" - ")[0];
            List<ItemPret> items = Collections.list(panierModel.elements());
            enregistrerPret(idMembre, items);

            // 2. Génération du PDF
            String pdfPath = genererReçu(idMembre, items);
            
            // 3. Confirmation à l'utilisateur
            JOptionPane.showMessageDialog(this, 
                "Prêt enregistré avec succès !\nReçu généré : " + pdfPath,
                "Succès", JOptionPane.INFORMATION_MESSAGE);
            
            // 4. Réinitialisation du formulaire
            panierModel.clear();
            firePanierChanged();
            updatePanierTotal();
            chargerLivresDisponibles();
            revenirListe();
            
            // 5. Option : Ouvrir le PDF automatiquement
            Desktop.getDesktop().open(new File(pdfPath));

        } catch (Exception e) {
            showError("Erreur lors de la validation du prêt : " + e.getMessage());
        }
    }
     private void revenirListe() {
        Container parent = this.getParent();
        parent.removeAll();
        parent.add(new ModernListePretsPanel()); // À remplacer par votre panel moderne de liste de livres
        parent.revalidate();
        parent.repaint();
    }
    
    private void enregistrerPret(String idMembre, List<ItemPret> items) throws SQLException {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false);
            
            // En-tête du prêt
            String idPret = "PRET_" + System.currentTimeMillis();
            try (PreparedStatement stmt = conn.prepareStatement(
                    "INSERT INTO PRET (id_pret, id_membre, date_pret, date_retour_prevue, statut) " +
                    "VALUES (?, ?, ?, ?, 'EN_COURS')")) {
                stmt.setString(1, idPret);
                stmt.setString(2, idMembre);
                stmt.setTimestamp(3, new java.sql.Timestamp(dateChooserPret.getDate().getTime()));
                stmt.setDate(4, new java.sql.Date(dateChooserRetour.getDate().getTime()));
                stmt.executeUpdate();
            }
            
            // Items du prêt et mise à jour du stock
            try (PreparedStatement stmtItem = conn.prepareStatement(
                    "INSERT INTO PRET_ITEM (id_pret, id_livre, quantite) VALUES (?, ?, ?)");
                 PreparedStatement stmtStock = conn.prepareStatement(
                    "UPDATE LIVRE SET exemplaire = exemplaire - ? WHERE idlivre = ?")) {
                
                for (ItemPret item : items) {
                    stmtItem.setString(1, idPret);
                    stmtItem.setString(2, item.getIdLivre());
                    stmtItem.setInt(3, item.getQuantite());
                    stmtItem.addBatch();
                    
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
    
    private String genererReçu(String idMembre, List<ItemPret> items) throws Exception {
        // 1. Récupérer les infos du membre
        String[] infosMembre = getInfosMembre(idMembre);
        
        // 2. Créer un nom de fichier unique
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new java.util.Date());
        String pdfPath = "pdf/Reçu_" + timestamp + ".pdf";
        
        // 3. Générer le PDF
        PdfGenerator.generatePretReceipt(idMembre, items, dateChooserPret.getDate(), pdfPath);
        
        return pdfPath;
    }
    
    private String[] getInfosMembre(String idMembre) throws SQLException {
        String[] infos = new String[4];
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(
                 "SELECT nom, age, sexe, contact FROM membre WHERE idpers = ?")) {
            
            stmt.setString(1, idMembre);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    infos[0] = rs.getString("nom");
                    infos[1] = String.valueOf(rs.getInt("age"));
                    infos[2] = rs.getString("sexe");
                    infos[3] = rs.getString("contact");
                } else {
                    throw new SQLException("Aucun membre trouvé avec l'ID: " + idMembre);
                }
            }
        }
        return infos;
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
