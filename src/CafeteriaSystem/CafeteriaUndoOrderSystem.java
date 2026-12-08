package CafeteriaSystem;

import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;

public class CafeteriaUndoOrderSystem extends javax.swing.JFrame {
    
    
    private manageOrder manager = new manageOrder();

    private DefaultListModel<String> menuModel;
    private DefaultListModel<String> orderModel;

    public CafeteriaUndoOrderSystem() {
        
        initComponents();
        setupScreen();
        refreshMenuList();
        refreshOrderList();
    }

    private void setupScreen() {

        // Create models for the existing NetBeans JLists
        menuModel = new DefaultListModel<>();
        orderModel = new DefaultListModel<>();

        // Use the JLists already created in Design
        menulist1.setModel(menuModel);
        orderlist1.setModel(orderModel);

        // Set fonts
        menulist1.setFont(new java.awt.Font("Nirmala UI", 0, 14));
        orderlist1.setFont(new java.awt.Font("Nirmala UI", 0, 14));

        // Allow only one selection
        menulist1.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        orderlist1.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        // Display selected menu item
        menulist1.addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int index = menulist1.getSelectedIndex();

                if (index != -1) {

                    OrderItem item = manager.getMenuItem(index);

                    if (item != null) {
                        nameField.setText(item.getName());
                        priceField.setText(
                            String.format("%.2f", item.getPrice())
                        );
                    }
                }
            }
        });

        statusLabel.setText("Ready.");
    }

    // Display available menu items
    private void refreshMenuList() {

        menuModel.clear();

        for (int i = 0; i < manager.getMenuCount(); i++) {

            OrderItem item = manager.getMenuItem(i);

            if (item != null) {

                menuModel.addElement(
                    item.getName() + " - ₱" +
                    String.format("%.2f", item.getPrice())
                );
            }
        }
    }

    // Display customer orders
    private void refreshOrderList() {

        javax.swing.DefaultListModel<String> model =
            new javax.swing.DefaultListModel<>();

            for (int i = 0; i < manager.getOrderCount(); i++) {

            OrderItem item = manager.getOrder(i);

            model.addElement(
                item.getName() + " - ₱" +
                String.format("%.2f", item.getPrice())
            );
        }

    orderlist1.setModel(model);

    totalLabel.setText(
        String.format("Total: ₱%.2f", manager.getTotal())
    );
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        MainBG = new javax.swing.JPanel();
        addButton = new javax.swing.JButton();
        removeButton = new javax.swing.JButton();
        undoButton = new javax.swing.JButton();
        nameField = new javax.swing.JTextField();
        priceField = new javax.swing.JTextField();
        nameLabel = new javax.swing.JLabel();
        priceLabel = new javax.swing.JLabel();
        totalLabel = new javax.swing.JLabel();
        statusLabel = new javax.swing.JLabel();
        menuScroll = new javax.swing.JScrollPane();
        menulist1 = new javax.swing.JList<>();
        orderScroll = new javax.swing.JScrollPane();
        orderlist1 = new javax.swing.JList<>();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        HeaderBG = new javax.swing.JPanel();
        titleLabel = new javax.swing.JLabel();
        searchField = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        searchLabel = new javax.swing.JLabel();
        searchButton = new javax.swing.JButton();
        homeBtn = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        MainBG.setBackground(new java.awt.Color(255, 255, 204));
        MainBG.setMinimumSize(new java.awt.Dimension(1050, 620));
        MainBG.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        addButton.setBackground(new java.awt.Color(0, 204, 0));
        addButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        addButton.setForeground(new java.awt.Color(204, 255, 204));
        addButton.setText("Add");
        addButton.setBorder(null);
        addButton.addActionListener(this::addButtonActionPerformed);
        MainBG.add(addButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 560, 70, 30));

        removeButton.setBackground(new java.awt.Color(255, 0, 0));
        removeButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        removeButton.setForeground(new java.awt.Color(255, 204, 204));
        removeButton.setText("Remove");
        removeButton.setBorder(null);
        removeButton.addActionListener(this::removeButtonActionPerformed);
        MainBG.add(removeButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(840, 560, 70, 30));

        undoButton.setBackground(new java.awt.Color(0, 153, 255));
        undoButton.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        undoButton.setForeground(new java.awt.Color(204, 255, 255));
        undoButton.setText("Undo");
        undoButton.setBorder(null);
        undoButton.addActionListener(this::undoButtonActionPerformed);
        MainBG.add(undoButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 560, 70, 30));

        nameField.setEditable(false);
        nameField.setBackground(new java.awt.Color(255, 255, 204));
        nameField.setBorder(null);
        nameField.addActionListener(this::nameFieldActionPerformed);
        MainBG.add(nameField, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 180, 190, 20));

        priceField.setEditable(false);
        priceField.setBackground(new java.awt.Color(255, 255, 204));
        priceField.setBorder(null);
        priceField.addActionListener(this::priceFieldActionPerformed);
        MainBG.add(priceField, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 220, 190, 20));

        nameLabel.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        nameLabel.setForeground(new java.awt.Color(102, 51, 0));
        nameLabel.setText("Item:");
        MainBG.add(nameLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 180, 60, -1));

        priceLabel.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        priceLabel.setForeground(new java.awt.Color(102, 51, 0));
        priceLabel.setText("Price:");
        MainBG.add(priceLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 220, 70, -1));

        totalLabel.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 25)); // NOI18N
        totalLabel.setForeground(new java.awt.Color(102, 51, 0));
        totalLabel.setText("Total: ₱0.00");
        MainBG.add(totalLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 450, 180, 40));

        statusLabel.setFont(new java.awt.Font("Yu Gothic UI Semibold", 0, 14)); // NOI18N
        statusLabel.setForeground(new java.awt.Color(102, 51, 0));
        statusLabel.setText("Ready.");
        MainBG.add(statusLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 530, 290, 30));

        menulist1.setBorder(null);
        menulist1.setFont(new java.awt.Font("Nirmala UI", 0, 18)); // NOI18N
        menulist1.setForeground(new java.awt.Color(51, 0, 0));
        menulist1.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Rice, 15.00", "Fried Chicken, 45.00", "Adobo, 30.00", "Pancit Bihon, 25.00", "Lumpia, 10.00", "Hotdog, 10.00", "Nuggets, 15.00", "Egg, 10.00", "Sisig, 35.00", "Siomai, 20.00", "Burger, 30.00", " ", "Buko Juice, 25.00", "Buko Pandan, 10.00", "Gulaman Drink, 15.00", "Juicy Lemon, 25.00", "Coca Cola, 25.00", "Pineapple Juice, 25.00", "Lemonade, 25.00", "Chuckie, 20.00", "Minute Maid, 20.00", "Mango Shake, 20.00", "Water, 10.00" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        menuScroll.setViewportView(menulist1);

        MainBG.add(menuScroll, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 180, 390, 390));

        orderlist1.setBorder(null);
        orderlist1.setFont(new java.awt.Font("Nirmala UI Semilight", 0, 14)); // NOI18N
        orderlist1.setForeground(new java.awt.Color(51, 0, 0));
        orderScroll.setViewportView(orderlist1);

        MainBG.add(orderScroll, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 180, 270, 340));

        jLabel2.setFont(new java.awt.Font("Comic Sans MS", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 51, 0));
        jLabel2.setText("your order is Here!");
        MainBG.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 140, 230, 30));

        jLabel4.setFont(new java.awt.Font("Cambria", 1, 36)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 51));
        jLabel4.setText("Menu");
        MainBG.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 130, 100, 40));

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/CafeteriaSystem/download1.jpg"))); // NOI18N
        jLabel5.setText("jLabel5");
        MainBG.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 110, 430, 480));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/CafeteriaSystem/download.jpg"))); // NOI18N
        jLabel6.setText("jLabel5");
        MainBG.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 120, 290, 410));

        HeaderBG.setBackground(new java.awt.Color(153, 0, 0));
        HeaderBG.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        titleLabel.setFont(new java.awt.Font("Segoe UI Black", 0, 48)); // NOI18N
        titleLabel.setForeground(new java.awt.Color(255, 255, 51));
        titleLabel.setText("Cafeteria Order System");
        HeaderBG.add(titleLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 0, -1, 90));

        searchField.setBackground(new java.awt.Color(153, 0, 0));
        searchField.setForeground(new java.awt.Color(255, 255, 255));
        searchField.setBorder(null);
        searchField.addActionListener(this::searchFieldActionPerformed);
        HeaderBG.add(searchField, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 30, 250, 20));

        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("____________________________________________________");
        HeaderBG.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 30, 280, 30));

        searchLabel.setFont(new java.awt.Font("Cambria", 1, 12)); // NOI18N
        searchLabel.setForeground(new java.awt.Color(255, 255, 255));
        searchLabel.setText("Search :");
        HeaderBG.add(searchLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 30, 60, 20));

        searchButton.setBackground(new java.awt.Color(255, 51, 0));
        searchButton.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        searchButton.setForeground(new java.awt.Color(255, 255, 255));
        searchButton.setText("Search");
        searchButton.setBorder(null);
        searchButton.addActionListener(this::searchButtonActionPerformed);
        HeaderBG.add(searchButton, new org.netbeans.lib.awtextra.AbsoluteConstraints(980, 30, 60, 30));

        homeBtn.setBackground(new java.awt.Color(153, 0, 0));
        homeBtn.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        homeBtn.setForeground(new java.awt.Color(255, 255, 204));
        homeBtn.setText("<");
        homeBtn.setBorder(null);
        homeBtn.addActionListener(this::homeBtnActionPerformed);
        HeaderBG.add(homeBtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 40, 30));

        MainBG.add(HeaderBG, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1050, 90));
        MainBG.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(-2, -4, 1050, 630));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(MainBG, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(MainBG, javax.swing.GroupLayout.DEFAULT_SIZE, 620, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void searchButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchButtonActionPerformed

        String keyword = searchField.getText().trim();

    if (keyword.isEmpty()) {
        JOptionPane.showMessageDialog(this,
            "Please enter an item name.");
        return;
    }

    int index = manager.searchMenu(keyword);

    if (index != -1) {

        menulist1.setSelectedIndex(index);
        menulist1.ensureIndexIsVisible(index);

        OrderItem item = manager.getMenuItem(index);

        nameField.setText(item.getName());
        priceField.setText(
            String.format("%.2f", item.getPrice())
        );

        statusLabel.setText("Menu item found: " + item.getName());

    } else {

        menulist1.clearSelection();
        nameField.setText("");
        priceField.setText("");

        statusLabel.setText("Menu item not found.");

        JOptionPane.showMessageDialog(this,
            "Item not found in available menu.");
    }

    }//GEN-LAST:event_searchButtonActionPerformed

    private void searchFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_searchFieldActionPerformed

    private void undoButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_undoButtonActionPerformed

    boolean success = manager.undo();

    if (success) {

        refreshOrderList();

        statusLabel.setText(
            "Last operation successfully undone."
        );

    } else {

        JOptionPane.showMessageDialog(this,
            "There are no changes to undo.");
    }

    }//GEN-LAST:event_undoButtonActionPerformed

    private void removeButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_removeButtonActionPerformed

    int selectedIndex = orderlist1.getSelectedIndex();

    if (selectedIndex == -1) {
        JOptionPane.showMessageDialog(this,
            "Please select an order to remove.");
        return;
    }

    boolean success = manager.removeOrder(selectedIndex);

    if (success) {

        refreshOrderList();

        statusLabel.setText("Order removed successfully.");

    } else {

        JOptionPane.showMessageDialog(this,
            "Unable to remove order.");
    }

    }//GEN-LAST:event_removeButtonActionPerformed

    private void addButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addButtonActionPerformed
    
    int selectedIndex = menulist1.getSelectedIndex();

    if (selectedIndex == -1) {
        JOptionPane.showMessageDialog(this,
            "Please select a product from the menu.");
        return;
    }

    OrderItem item = manager.getMenuItem(selectedIndex);

    if (item == null) {
        JOptionPane.showMessageDialog(this,
            "Invalid menu selection.");
        return;
    }

    // Pass the OrderItem object instead of three separate values
    boolean success = manager.addOrder(item);

    if (success) {

        refreshOrderList();

        nameField.setText("");
        priceField.setText("");
        searchField.setText("");

        menulist1.clearSelection();

        statusLabel.setText(
            "Successfully added: " + item.getName()
        );

    } else {

        JOptionPane.showMessageDialog(this,
            "Order list or undo history is full.");
    }
    
    }//GEN-LAST:event_addButtonActionPerformed

    private void priceFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_priceFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_priceFieldActionPerformed

    private void nameFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nameFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nameFieldActionPerformed

    private void homeBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_homeBtnActionPerformed

    Home home = new Home();
    home.setLocationRelativeTo(null);
    home.setVisible(true);

    this.dispose();
    }//GEN-LAST:event_homeBtnActionPerformed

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
        for (javax.swing.UIManager.LookAndFeelInfo info :
                javax.swing.UIManager.getInstalledLookAndFeels()) {

            if ("Nimbus".equals(info.getName())) {
                javax.swing.UIManager.setLookAndFeel(info.getClassName());
                break;
            }
        }

    } catch (Exception ex) {
        ex.printStackTrace();
    }

    java.awt.EventQueue.invokeLater(() -> {
        CafeteriaUndoOrderSystem frame = new CafeteriaUndoOrderSystem();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    });
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel HeaderBG;
    private javax.swing.JPanel MainBG;
    private javax.swing.JButton addButton;
    private javax.swing.JButton homeBtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane menuScroll;
    private javax.swing.JList<String> menulist1;
    private javax.swing.JTextField nameField;
    private javax.swing.JLabel nameLabel;
    private javax.swing.JScrollPane orderScroll;
    private javax.swing.JList<String> orderlist1;
    private javax.swing.JTextField priceField;
    private javax.swing.JLabel priceLabel;
    private javax.swing.JButton removeButton;
    private javax.swing.JButton searchButton;
    private javax.swing.JTextField searchField;
    private javax.swing.JLabel searchLabel;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JLabel totalLabel;
    private javax.swing.JButton undoButton;
    // End of variables declaration//GEN-END:variables
}
