package CafeteriaSystem;
import javax.swing.JOptionPane;
public class login extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(login.class.getName());

    public login() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        MainBG = new javax.swing.JPanel();
        HeaderBG = new javax.swing.JPanel();
        titleLabel = new javax.swing.JLabel();
        nameField = new javax.swing.JTextField();
        passField = new javax.swing.JPasswordField();
        loginBtn = new javax.swing.JButton();
        createaccBtn = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        MainBG.setBackground(new java.awt.Color(255, 255, 204));
        MainBG.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        HeaderBG.setBackground(new java.awt.Color(153, 0, 0));
        HeaderBG.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        titleLabel.setFont(new java.awt.Font("Segoe UI Black", 0, 48)); // NOI18N
        titleLabel.setForeground(new java.awt.Color(255, 255, 51));
        titleLabel.setText("Login");
        HeaderBG.add(titleLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 0, -1, 80));

        MainBG.add(HeaderBG, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1090, 90));

        nameField.setBorder(null);
        MainBG.add(nameField, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 280, 280, 30));

        passField.setBorder(null);
        MainBG.add(passField, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 340, 280, 30));

        loginBtn.setText("login");
        loginBtn.addActionListener(this::loginBtnActionPerformed);
        MainBG.add(loginBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 420, 90, 30));

        createaccBtn.setText("Create Account");
        createaccBtn.addActionListener(this::createaccBtnActionPerformed);
        MainBG.add(createaccBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 540, 150, 30));

        jLabel1.setText("Enter Username:");
        MainBG.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 260, 260, -1));

        jLabel2.setText("Enter Password:");
        MainBG.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 320, 260, -1));

        jLabel3.setText("Doesn't have an Account?");
        MainBG.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 510, 140, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(MainBG, javax.swing.GroupLayout.PREFERRED_SIZE, 1084, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(MainBG, javax.swing.GroupLayout.DEFAULT_SIZE, 620, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void loginBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loginBtnActionPerformed

    String username = nameField.getText().trim();
    String password = new String(passField.getPassword());

    if (username.isEmpty() || password.isEmpty()) {

        JOptionPane.showMessageDialog(this,
                "Please enter your username and password.");

    } else if (FileManager.checkLogin(username, password)) {

        // Remember the logged-in user
        FileManager.currentUser = username;

        JOptionPane.showMessageDialog(this,
                "Login successful! Welcome " + username + ".");

        new Home().setVisible(true);
        this.dispose();

    } else {

        JOptionPane.showMessageDialog(this,
                "Incorrect username or password.");

    }
        
    }//GEN-LAST:event_loginBtnActionPerformed

    private void createaccBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_createaccBtnActionPerformed

    new signup().setVisible(true);
    this.dispose();
        
    }//GEN-LAST:event_createaccBtnActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new login().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel HeaderBG;
    private javax.swing.JPanel MainBG;
    private javax.swing.JButton createaccBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JButton loginBtn;
    private javax.swing.JTextField nameField;
    private javax.swing.JPasswordField passField;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
