package CafeteriaSystem;
import javax.swing.JOptionPane;
public class Home extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Home.class.getName());

    public Home() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        MainBG = new javax.swing.JPanel();
        titleLabel = new javax.swing.JLabel();
        titleLabel1 = new javax.swing.JLabel();
        titleLabel2 = new javax.swing.JLabel();
        orderBtn = new javax.swing.JButton();
        logoutBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        MainBG.setBackground(new java.awt.Color(255, 255, 204));
        MainBG.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        titleLabel.setFont(new java.awt.Font("Segoe UI Black", 0, 60)); // NOI18N
        titleLabel.setForeground(new java.awt.Color(255, 255, 51));
        titleLabel.setText("WELCOME");
        MainBG.add(titleLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 20, 390, 120));

        titleLabel1.setFont(new java.awt.Font("Segoe UI Black", 0, 36)); // NOI18N
        titleLabel1.setForeground(new java.awt.Color(153, 51, 0));
        titleLabel1.setText("to");
        MainBG.add(titleLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 100, 110, 80));

        titleLabel2.setFont(new java.awt.Font("Segoe UI Black", 0, 50)); // NOI18N
        titleLabel2.setForeground(new java.awt.Color(255, 0, 0));
        titleLabel2.setText("Cafeteria Order System!");
        MainBG.add(titleLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 150, 600, 120));

        orderBtn.setBackground(new java.awt.Color(153, 0, 0));
        orderBtn.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        orderBtn.setForeground(new java.awt.Color(255, 255, 204));
        orderBtn.setText("Order Now!");
        orderBtn.addActionListener(this::orderBtnActionPerformed);
        MainBG.add(orderBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 440, 180, 60));

        logoutBtn.setBackground(new java.awt.Color(255, 204, 153));
        logoutBtn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        logoutBtn.setForeground(new java.awt.Color(153, 0, 0));
        logoutBtn.setText("logout");
        logoutBtn.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        logoutBtn.addActionListener(this::logoutBtnActionPerformed);
        MainBG.add(logoutBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 30, 100, 30));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(MainBG, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(MainBG, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void orderBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_orderBtnActionPerformed
    
    new CafeteriaUndoOrderSystem().setVisible(true);
    this.dispose();   
    }  

    }//GEN-LAST:event_orderBtnActionPerformed

    private void logoutBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logoutBtnActionPerformed

    int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to logout?",
            "Logout",
            JOptionPane.YES_NO_OPTION
    );

    if (choice == JOptionPane.YES_OPTION) {

        FileManager.currentUser = "";

        new login().setVisible(true);
        this.dispose();
    }

    }//GEN-LAST:event_logoutBtnActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Home().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel MainBG;
    private javax.swing.JButton logoutBtn;
    private javax.swing.JButton orderBtn;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JLabel titleLabel1;
    private javax.swing.JLabel titleLabel2;
    // End of variables declaration//GEN-END:variables
}
