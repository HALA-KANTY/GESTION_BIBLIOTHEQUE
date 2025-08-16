
package com.bibliotheque;

import javax.swing.JPanel;


public class MainFrame extends javax.swing.JFrame {
    
    private void showPanel (JPanel panel){
    contentPanel.removeAll();
    contentPanel.add(panel);
    contentPanel.revalidate(); 
    contentPanel.repaint();

    }
   
    public MainFrame() {
        initComponents();
        btnMembres.addActionListener(e -> showPanel(new MembresPanel()));
        btnLivres.addActionListener(e -> showPanel(new ListeLivres()));
        btnpret.addActionListener(e -> showPanel(new ListePretsPanel()));
        btnretour.addActionListener(e -> showPanel(new RetourPanel()));
         btnhitso.addActionListener(e -> showPanel(new HistoriqueEmployePanel()));          

    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        btnMembres = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        btnLivres = new javax.swing.JButton();
        btnpret = new javax.swing.JButton();
        btnretour = new javax.swing.JButton();
        btnhitso = new javax.swing.JButton();
        contentPanel = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel4.setBackground(new java.awt.Color(54, 143, 147));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com.img/logo.png"))); // NOI18N
        jLabel1.setPreferredSize(new java.awt.Dimension(200, 70));

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(916, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addGap(0, 7, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jPanel3.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1110, 70));

        jPanel1.setBackground(new java.awt.Color(54, 143, 147));
        jPanel1.setPreferredSize(new java.awt.Dimension(200, 500));

        jButton1.setBackground(new java.awt.Color(54, 90, 90));
        jButton1.setFont(new java.awt.Font("Rockwell Condensed", 1, 26)); // NOI18N
        jButton1.setForeground(new java.awt.Color(244, 246, 245));
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com.img/home_26px.png"))); // NOI18N
        jButton1.setText("Acceuil");
        jButton1.setIconTextGap(15);

        btnMembres.setBackground(new java.awt.Color(54, 90, 90));
        btnMembres.setFont(new java.awt.Font("Rockwell Condensed", 1, 26)); // NOI18N
        btnMembres.setForeground(new java.awt.Color(244, 246, 245));
        btnMembres.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com.img/people_26px.png"))); // NOI18N
        btnMembres.setText("Membres");
        btnMembres.setIconTextGap(10);

        jButton3.setBackground(new java.awt.Color(102, 0, 0));
        jButton3.setFont(new java.awt.Font("Rockwell Condensed", 1, 18)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("Deconnection");

        btnLivres.setBackground(new java.awt.Color(54, 90, 90));
        btnLivres.setFont(new java.awt.Font("Rockwell Condensed", 1, 26)); // NOI18N
        btnLivres.setForeground(new java.awt.Color(244, 246, 245));
        btnLivres.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com.img/books_26px.png"))); // NOI18N
        btnLivres.setText("Livres");
        btnLivres.setIconTextGap(15);

        btnpret.setBackground(new java.awt.Color(54, 90, 90));
        btnpret.setFont(new java.awt.Font("Rockwell Condensed", 1, 26)); // NOI18N
        btnpret.setForeground(new java.awt.Color(244, 246, 245));
        btnpret.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com.img/borrow_book_26px.png"))); // NOI18N
        btnpret.setText("Prets");
        btnpret.setIconTextGap(15);

        btnretour.setBackground(new java.awt.Color(54, 90, 90));
        btnretour.setFont(new java.awt.Font("Rockwell Condensed", 1, 26)); // NOI18N
        btnretour.setForeground(new java.awt.Color(244, 246, 245));
        btnretour.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com.img/borrow_book_26px.png"))); // NOI18N
        btnretour.setText("Retour");
        btnretour.setIconTextGap(15);

        btnhitso.setBackground(new java.awt.Color(54, 90, 90));
        btnhitso.setFont(new java.awt.Font("Rockwell Condensed", 1, 26)); // NOI18N
        btnhitso.setForeground(new java.awt.Color(244, 246, 245));
        btnhitso.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com.img/books_26px.png"))); // NOI18N
        btnhitso.setText("historique");
        btnhitso.setIconTextGap(15);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnpret, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnLivres, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnMembres, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnhitso, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(btnretour, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addContainerGap()))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(54, 54, 54)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addComponent(btnMembres, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnLivres, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnhitso, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 70, Short.MAX_VALUE)
                .addComponent(btnpret, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(42, 42, 42)
                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                    .addContainerGap(319, Short.MAX_VALUE)
                    .addComponent(btnretour, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(160, 160, 160)))
        );

        jPanel3.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 170, 530));

        contentPanel.setBackground(new java.awt.Color(255, 255, 255));
        contentPanel.setLayout(new java.awt.CardLayout());
        jPanel3.add(contentPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 70, 940, 530));

        getContentPane().add(jPanel3, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MainFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLivres;
    private javax.swing.JButton btnMembres;
    private javax.swing.JButton btnhitso;
    private javax.swing.JButton btnpret;
    private javax.swing.JButton btnretour;
    private javax.swing.JPanel contentPanel;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    // End of variables declaration//GEN-END:variables
}
