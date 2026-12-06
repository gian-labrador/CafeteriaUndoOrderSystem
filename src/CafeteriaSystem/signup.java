package CafeteriaSystem;
import javax.swing.JOptionPane;
public class signup extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(signup.class.getName());

    public signup() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        MainBG = new javax.swing.JPanel();
        HeaderBG = new javax.swing.JPanel();
        titleLabel = new javax.swing.JLabel();
        usernameField = new javax.swing.JTextField();
        passwordField = new javax.swing.JPasswordField();
        confirmpasswordField = new javax.swing.JPasswordField();
        createBtn = new javax.swing.JButton();
        loginBtn = new javax.swing.JButton();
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
        titleLabel.setText("Sign up");
        HeaderBG.add(titleLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 0, -1, 80));

        MainBG.add(HeaderBG, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1090, 90));
        MainBG.add(usernameField, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 240, 260, 30));
        MainBG.add(passwordField, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 300, 260, 30));
        MainBG.add(confirmpasswordField, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 360, 260, 30));

        createBtn.setText("Create");
        createBtn.addActionListener(this::createBtnActionPerformed);
        MainBG.add(createBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 430, 90, 30));

        loginBtn.setText("login");
        loginBtn.addActionListener(this::loginBtnActionPerformed);
        MainBG.add(loginBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 530, 110, 30));

        jLabel1.setText("Username:");
        MainBG.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 210, 150, 30));

        jLabel2.setText("Password:");
        MainBG.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 280, 210, -1));

        jLabel3.setText("Confirm Password:");
        MainBG.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 340, 260, -1));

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

    private void createBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_createBtnActionPerformed
    
    String username = usernameField.getText().trim();
    String password = new String(passwordField.getPassword());
    String confirm = new String(confirmpasswordField.getPassword());

    // Check empty fields
    if (username.isEmpty() || password.isEmpty() || confirm.isEmpty()) {

        JOptionPane.showMessageDialog(this,
                "Please fill in all fields.");
        
    } 
    // Check password confirmation
    else if (!password.equals(confirm)) {

        JOptionPane.showMessageDialog(this,
                "Passwords do not match.");

    }
    // Check existing username
    else if (FileManager.usernameExists(username)) {

        JOptionPane.showMessageDialog(this,
                "Username already exists.");

    }
    // Save account
    else if (FileManager.saveUser(username, password)) {

        JOptionPane.showMessageDialog(this,
                "Account created successfully!");

        new login().setVisible(true);
        this.dispose();

    } else {

        JOptionPane.showMessageDialog(this,
                "Unable to save account. Please try again.");
    }  
    }//GEN-LAST:event_createBtnActionPerformed

    private void loginBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loginBtnActionPerformed
    
    new login().setVisible(true);
    this.dispose();
    
    }//GEN-LAST:event_loginBtnActionPerformed

   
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
        java.awt.EventQueue.invokeLater(() -> new signup().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel HeaderBG;
    private javax.swing.JPanel MainBG;
    private javax.swing.JPasswordField confirmpasswordField;
    private javax.swing.JButton createBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JButton loginBtn;
    private javax.swing.JPasswordField passwordField;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JTextField usernameField;
    // End of variables declaration//GEN-END:variables
}
