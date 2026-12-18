package zaytoonah.lostfound.ui;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import zaytoonah.lostfound.model.Category;
import zaytoonah.lostfound.model.Claim;
import zaytoonah.lostfound.model.Item;
import zaytoonah.lostfound.model.User;
import zaytoonah.lostfound.service.DataStore;

public class AdminDashboardFrame extends javax.swing.JFrame {

    public AdminDashboardFrame() {
        initComponents();
        refreshAll();
    }

    private void refreshAll() {
        DefaultTableModel cm = (DefaultTableModel) tblClaims.getModel();
        cm.setRowCount(0);
        for (Claim c : DataStore.getInstance().getClaims()) {
            cm.addRow(new Object[]{c.getId(), c.getItemTitle(), c.getClaimantName(), c.getProof(), c.getStatus()});
        }
        DefaultTableModel im = new DefaultTableModel(new String[]{"ID", "Title", "Type", "Location", "Status"}, 0);
        for (Item i : DataStore.getInstance().getItems()) {
            im.addRow(new Object[]{i.getId(), i.getTitle(), i.getType(), i.getLocation(), i.getStatus()});
        }
        tblPosts.setModel(im);

        DefaultTableModel um = new DefaultTableModel(new String[]{"ID", "Name", "Email", "Role", "Active"}, 0);
        for (User u : DataStore.getInstance().getUsers()) {
            um.addRow(new Object[]{u.getId(), u.getName(), u.getEmail(), u.getRole(), u.isActive()});
        }
        tblUsers.setModel(um);

        DefaultTableModel catm = new DefaultTableModel(new String[]{"ID", "Name", "Active"}, 0);
        for (Category c : DataStore.getInstance().getCategories()) {
            catm.addRow(new Object[]{c.getId(), c.getName(), c.isActive()});
        }
        tblCategories.setModel(catm);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlHeader = new javax.swing.JPanel();
        lblHeader = new javax.swing.JLabel();
        btnLogout = new javax.swing.JButton();
        tabsAdmin = new javax.swing.JTabbedPane();
        pnlClaims = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblClaims = new javax.swing.JTable();
        btnApprove = new javax.swing.JButton();
        btnReject = new javax.swing.JButton();
        pnlPosts = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblPosts = new javax.swing.JTable();
        pnlUsers = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblUsers = new javax.swing.JTable();
        pnlCategories = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        tblCategories = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Zaytoonah Lost & Found - Admin Dashboard");

        pnlHeader.setBackground(new java.awt.Color(0, 102, 51));
        lblHeader.setForeground(new java.awt.Color(255, 255, 255));
        lblHeader.setText("4. ADMIN DASHBOARD");
        btnLogout.setText("Logout");
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlHeaderLayout = new javax.swing.GroupLayout(pnlHeader);
        pnlHeader.setLayout(pnlHeaderLayout);
        pnlHeaderLayout.setHorizontalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblHeader)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnLogout)
                .addGap(14, 14, 14))
        );
        pnlHeaderLayout.setVerticalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblHeader)
                    .addComponent(btnLogout))
                .addContainerGap(10, Short.MAX_VALUE))
        );

        tblClaims.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] { "ID", "Item", "Claimant", "Proof", "Status" }
        ) {
            boolean[] canEdit = new boolean [] { false, false, false, false, false };
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblClaims);
        btnApprove.setText("Approve");
        btnApprove.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnApproveActionPerformed(evt);
            }
        });
        btnReject.setText("Reject");
        btnReject.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRejectActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlClaimsLayout = new javax.swing.GroupLayout(pnlClaims);
        pnlClaims.setLayout(pnlClaimsLayout);
        pnlClaimsLayout.setHorizontalGroup(
            pnlClaimsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 887, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlClaimsLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnApprove)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnReject)
                .addContainerGap())
        );
        pnlClaimsLayout.setVerticalGroup(
            pnlClaimsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlClaimsLayout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 375, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlClaimsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnApprove, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnReject, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        tabsAdmin.addTab("Claims Approval", pnlClaims);

        jScrollPane2.setViewportView(tblPosts);
        javax.swing.GroupLayout pnlPostsLayout = new javax.swing.GroupLayout(pnlPosts);
        pnlPosts.setLayout(pnlPostsLayout);
        pnlPostsLayout.setHorizontalGroup(pnlPostsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 887, Short.MAX_VALUE));
        pnlPostsLayout.setVerticalGroup(pnlPostsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 422, Short.MAX_VALUE));
        tabsAdmin.addTab("Post Moderation", pnlPosts);

        jScrollPane3.setViewportView(tblUsers);
        javax.swing.GroupLayout pnlUsersLayout = new javax.swing.GroupLayout(pnlUsers);
        pnlUsers.setLayout(pnlUsersLayout);
        pnlUsersLayout.setHorizontalGroup(pnlUsersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 887, Short.MAX_VALUE));
        pnlUsersLayout.setVerticalGroup(pnlUsersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 422, Short.MAX_VALUE));
        tabsAdmin.addTab("User Management", pnlUsers);

        jScrollPane4.setViewportView(tblCategories);
        javax.swing.GroupLayout pnlCategoriesLayout = new javax.swing.GroupLayout(pnlCategories);
        pnlCategories.setLayout(pnlCategoriesLayout);
        pnlCategoriesLayout.setHorizontalGroup(pnlCategoriesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 887, Short.MAX_VALUE));
        pnlCategoriesLayout.setVerticalGroup(pnlCategoriesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 422, Short.MAX_VALUE));
        tabsAdmin.addTab("Category Management", pnlCategories);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlHeader, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(tabsAdmin, javax.swing.GroupLayout.DEFAULT_SIZE, 892, Short.MAX_VALUE)
                .addGap(14, 14, 14))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(tabsAdmin, javax.swing.GroupLayout.DEFAULT_SIZE, 460, Short.MAX_VALUE)
                .addGap(14, 14, 14))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {
        DataStore.getInstance().setCurrentUser(null);
        new LoginRegisterFrame().setVisible(true);
        dispose();
    }

    private void btnApproveActionPerformed(java.awt.event.ActionEvent evt) {
        int row = tblClaims.getSelectedRow();
        if (row < 0) return;
        int id = (Integer) tblClaims.getValueAt(row, 0);
        Claim c = DataStore.getInstance().findClaimById(id);
        if (c != null && "Pending".equalsIgnoreCase(c.getStatus())) {
            DataStore.getInstance().approveClaim(c, "Approved", DataStore.getInstance().getCurrentUser());
            refreshAll();
        }
    }

    private void btnRejectActionPerformed(java.awt.event.ActionEvent evt) {
        int row = tblClaims.getSelectedRow();
        if (row < 0) return;
        int id = (Integer) tblClaims.getValueAt(row, 0);
        Claim c = DataStore.getInstance().findClaimById(id);
        if (c != null && "Pending".equalsIgnoreCase(c.getStatus())) {
            String reason = JOptionPane.showInputDialog(this, "Reason for rejection:");
            if (reason != null && !reason.trim().isEmpty()) {
                DataStore.getInstance().rejectClaim(c, reason.trim(), DataStore.getInstance().getCurrentUser());
                refreshAll();
            }
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnApprove;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnReject;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JPanel pnlCategories;
    private javax.swing.JPanel pnlClaims;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlPosts;
    private javax.swing.JPanel pnlUsers;
    private javax.swing.JTabbedPane tabsAdmin;
    private javax.swing.JTable tblCategories;
    private javax.swing.JTable tblClaims;
    private javax.swing.JTable tblPosts;
    private javax.swing.JTable tblUsers;
    // End of variables declaration//GEN-END:variables
}
