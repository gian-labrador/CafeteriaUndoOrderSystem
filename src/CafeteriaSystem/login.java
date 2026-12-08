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
        jLabel5 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        MainBG.setBackground(new java.awt.Color(102, 0, 0));
        MainBG.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        HeaderBG.setBackground(new java.awt.Color(153, 0, 0));
        HeaderBG.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        titleLabel.setFont(new java.awt.Font("Segoe UI Black", 0, 48)); // NOI18N
        titleLabel.setForeground(new java.awt.Color(255, 255, 51));
        titleLabel.setText("Login");
        HeaderBG.add(titleLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 0, -1, 90));

        MainBG.add(HeaderBG, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 0, 530, 90));

        nameField.setBackground(new java.awt.Color(102, 0, 0));
        nameField.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        nameField.setForeground(new java.awt.Color(255, 255, 255));
        nameField.setBorder(null);
        MainBG.add(nameField, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 290, 280, 30));

        passField.setBackground(new java.awt.Color(102, 0, 0));
        passField.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        passField.setForeground(new java.awt.Color(255, 255, 255));
        passField.setBorder(null);
        passField.addActionListener(this::passFieldActionPerformed);
        MainBG.add(passField, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 370, 280, 30));

        loginBtn.setBackground(new java.awt.Color(255, 0, 0));
        loginBtn.setFont(new java.awt.Font("Segoe UI Semibold", 0, 14)); // NOI18N
        loginBtn.setForeground(new java.awt.Color(255, 255, 255));
        loginBtn.setText("login");
        loginBtn.setBorder(null);
        loginBtn.addActionListener(this::loginBtnActionPerformed);
        MainBG.add(loginBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 430, 90, 30));

        createaccBtn.setBackground(new java.awt.Color(255, 255, 204));
        createaccBtn.setFont(new java.awt.Font("Cambria", 0, 12)); // NOI18N
        createaccBtn.setForeground(new java.awt.Color(153, 0, 0));
        createaccBtn.setText("Create Account");
        createaccBtn.setBorder(null);
        createaccBtn.addActionListener(this::createaccBtnActionPerformed);
        MainBG.add(createaccBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 540, 120, 30));

        jLabel1.setFont(new java.awt.Font("Leelawadee UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(153, 0, 0));
        jLabel1.setText("Enter Password:");
        MainBG.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 340, 280, 30));

        jLabel5.setFont(new java.awt.Font("Leelawadee UI", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(153, 0, 0));
        jLabel5.setText("Enter Username:");
        MainBG.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 260, 280, 30));

        jLabel3.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        jLabel3.setText("Don't have an Account?");
        MainBG.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 520, 160, -1));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/CafeteriaSystem/CafeteriaOrderSystem.png"))); // NOI18N
        MainBG.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 0, 530, 620));

        jLabel6.setFont(new java.awt.Font("Tw Cen MT", 0, 80)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 204));
        jLabel6.setText("Cafeteria");
        MainBG.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 100, 340, 80));

        jLabel7.setFont(new java.awt.Font("Tw Cen MT", 0, 80)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 204));
        jLabel7.setText("Order");
        MainBG.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 200, 210, 80));

        jLabel8.setFont(new java.awt.Font("Tw Cen MT", 0, 80)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 204));
        jLabel8.setText("System");
        MainBG.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 310, 230, 80));

        jLabel2.setFont(new java.awt.Font("Tw Cen MT", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 204));
        jLabel2.setText("IT 20 - 21");
        MainBG.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 0, 80, -1));

        jLabel9.setFont(new java.awt.Font("Tw Cen MT", 0, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 204));
        jLabel9.setText("Gian Labrador");
        MainBG.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 550, 220, 20));

        jLabel10.setFont(new java.awt.Font("Tw Cen MT", 0, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 204));
        jLabel10.setText("Jenalyn Ojagan");
        MainBG.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 570, 220, 20));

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

    private void passFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_passFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_passFieldActionPerformed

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
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JButton loginBtn;
    private javax.swing.JTextField nameField;
    private javax.swing.JPasswordField passField;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
