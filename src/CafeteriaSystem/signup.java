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
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        MainBG.setBackground(new java.awt.Color(102, 0, 0));
        MainBG.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        HeaderBG.setBackground(new java.awt.Color(153, 0, 0));
        HeaderBG.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        titleLabel.setFont(new java.awt.Font("Segoe UI Black", 0, 48)); // NOI18N
        titleLabel.setForeground(new java.awt.Color(255, 255, 51));
        titleLabel.setText("Sign up");
        HeaderBG.add(titleLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 0, -1, 90));

        MainBG.add(HeaderBG, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 0, 570, 90));

        usernameField.setBackground(new java.awt.Color(102, 0, 0));
        usernameField.setForeground(new java.awt.Color(255, 255, 255));
        usernameField.setBorder(null);
        MainBG.add(usernameField, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 240, 280, 30));

        passwordField.setBackground(new java.awt.Color(102, 0, 0));
        passwordField.setForeground(new java.awt.Color(255, 255, 255));
        passwordField.setBorder(null);
        passwordField.addActionListener(this::passwordFieldActionPerformed);
        MainBG.add(passwordField, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 300, 280, 30));

        confirmpasswordField.setBackground(new java.awt.Color(102, 0, 0));
        confirmpasswordField.setForeground(new java.awt.Color(255, 255, 255));
        confirmpasswordField.setBorder(null);
        MainBG.add(confirmpasswordField, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 370, 280, 30));

        createBtn.setBackground(new java.awt.Color(255, 0, 0));
        createBtn.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        createBtn.setForeground(new java.awt.Color(255, 255, 255));
        createBtn.setText("Create");
        createBtn.setBorder(null);
        createBtn.addActionListener(this::createBtnActionPerformed);
        MainBG.add(createBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 430, 90, 30));

        loginBtn.setBackground(new java.awt.Color(255, 255, 204));
        loginBtn.setFont(new java.awt.Font("Cambria", 0, 12)); // NOI18N
        loginBtn.setForeground(new java.awt.Color(204, 0, 0));
        loginBtn.setText("login");
        loginBtn.setBorder(null);
        loginBtn.addActionListener(this::loginBtnActionPerformed);
        MainBG.add(loginBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 540, 110, 30));

        jLabel6.setFont(new java.awt.Font("Leelawadee UI", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(153, 0, 0));
        jLabel6.setText("Password:");
        MainBG.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 270, 260, 30));

        jLabel7.setFont(new java.awt.Font("Leelawadee UI", 1, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(153, 0, 0));
        jLabel7.setText("Username:");
        MainBG.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 210, 260, 30));

        jLabel8.setFont(new java.awt.Font("Leelawadee UI", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(153, 0, 0));
        jLabel8.setText("Confirm Password:");
        MainBG.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 340, 260, 30));

        jLabel3.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        jLabel3.setText("Already have an Account?");
        MainBG.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 520, 160, -1));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/CafeteriaSystem/CafeteriaOrderSystem.png"))); // NOI18N
        MainBG.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 0, 530, 620));

        jLabel9.setFont(new java.awt.Font("Tw Cen MT", 0, 80)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 204));
        jLabel9.setText("Cafeteria");
        MainBG.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 100, 340, 80));

        jLabel10.setFont(new java.awt.Font("Tw Cen MT", 0, 80)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 204));
        jLabel10.setText("Order");
        MainBG.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 200, 210, 80));

        jLabel11.setFont(new java.awt.Font("Tw Cen MT", 0, 80)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 204));
        jLabel11.setText("System");
        MainBG.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 310, 230, 80));

        jLabel12.setFont(new java.awt.Font("Tw Cen MT", 0, 18)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 204));
        jLabel12.setText("Gian Labrador");
        MainBG.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 550, 220, 20));

        jLabel13.setFont(new java.awt.Font("Tw Cen MT", 0, 18)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 204));
        jLabel13.setText("Jenalyn Ojagan");
        MainBG.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 570, 220, 20));

        jLabel2.setFont(new java.awt.Font("Tw Cen MT", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 204));
        jLabel2.setText("IT 20 - 21");
        MainBG.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 0, 80, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(MainBG, javax.swing.GroupLayout.PREFERRED_SIZE, 1050, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(MainBG, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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

    private void passwordFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_passwordFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_passwordFieldActionPerformed

   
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
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JButton loginBtn;
    private javax.swing.JPasswordField passwordField;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JTextField usernameField;
    // End of variables declaration//GEN-END:variables
}
