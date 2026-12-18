package zaytoonah.lostfound.ui;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import zaytoonah.lostfound.model.Claim;
import zaytoonah.lostfound.model.Notification;
import zaytoonah.lostfound.model.User;
import zaytoonah.lostfound.service.DataStore;

public class UserDashboardFrame extends javax.swing.JFrame {

    public UserDashboardFrame(int initialTab) {
        initComponents();
        loadCategories();
        refreshData();
        if (initialTab >= 0 && initialTab < tabsMain.getTabCount()) {
            tabsMain.setSelectedIndex(initialTab);
        }
    }

    private void loadCategories() {
        cmbCategory.removeAllItems();
        for (String c : DataStore.getInstance().getActiveCategoryNames()) {
            cmbCategory.addItem(c);
        }
    }

    private void refreshData() {
        User u = DataStore.getInstance().getCurrentUser();
        if (u == null) return;
        DefaultTableModel cm = (DefaultTableModel) tblClaims.getModel();
        cm.setRowCount(0);
        for (Claim c : DataStore.getInstance().getClaims()) {
            if (c.getClaimantId() == u.getId()) {
                cm.addRow(new Object[]{c.getId(), c.getItemTitle(), c.getStatus(), c.getAdminNote()});
            }
        }
        DefaultTableModel nm = (DefaultTableModel) tblNotifications.getModel();
        nm.setRowCount(0);
        for (Notification n : DataStore.getInstance().getNotifications()) {
            if (n.getUserId() == u.getId()) {
                nm.addRow(new Object[]{n.getDateTime(), n.getMessage(), n.isRead() ? "Yes" : "No"});
            }
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlHeader = new javax.swing.JPanel();
        btnHome = new javax.swing.JButton();
        lblHeader = new javax.swing.JLabel();
        btnLogout = new javax.swing.JButton();
        tabsMain = new javax.swing.JTabbedPane();
        pnlReport = new javax.swing.JPanel();
        lblType = new javax.swing.JLabel();
        cmbType = new javax.swing.JComboBox();
        lblTitle = new javax.swing.JLabel();
        txtTitle = new javax.swing.JTextField();
        lblCat = new javax.swing.JLabel();
        cmbCategory = new javax.swing.JComboBox();
        lblLoc = new javax.swing.JLabel();
        txtLocation = new javax.swing.JTextField();
        lblDesc = new javax.swing.JLabel();
        txtDescription = new javax.swing.JTextField();
        btnSubmitReport = new javax.swing.JButton();
        pnlClaims = new javax.swing.JPanel();
        jScrollPaneClaims = new javax.swing.JScrollPane();
        tblClaims = new javax.swing.JTable();
        btnCancelClaim = new javax.swing.JButton();
        pnlNotifications = new javax.swing.JPanel();
        jScrollPaneNotif = new javax.swing.JScrollPane();
        tblNotifications = new javax.swing.JTable();
        btnMarkAllRead = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Zaytoonah Lost & Found - User Dashboard");

        pnlHeader.setBackground(new java.awt.Color(0, 102, 51));
        btnHome.setText("Home");
        btnHome.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHomeActionPerformed(evt);
            }
        });
        lblHeader.setForeground(new java.awt.Color(255, 255, 255));
        lblHeader.setText("3. USER DASHBOARD");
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
                .addGap(12, 12, 12)
                .addComponent(btnHome)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblHeader)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnLogout)
                .addGap(12, 12, 12))
        );
        pnlHeaderLayout.setVerticalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnHome)
                    .addComponent(lblHeader)
                    .addComponent(btnLogout))
                .addContainerGap(10, Short.MAX_VALUE))
        );

        lblType.setText("Item Type");
        cmbType.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Lost", "Found" }));
        lblTitle.setText("Title");
        lblCat.setText("Category");
        lblLoc.setText("Location");
        lblDesc.setText("Description");
        btnSubmitReport.setText("SUBMIT REPORT");
        btnSubmitReport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSubmitReportActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlReportLayout = new javax.swing.GroupLayout(pnlReport);
        pnlReport.setLayout(pnlReportLayout);
        pnlReportLayout.setHorizontalGroup(
            pnlReportLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlReportLayout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(pnlReportLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnSubmitReport, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlReportLayout.createSequentialGroup()
                        .addGroup(pnlReportLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblType)
                            .addComponent(lblTitle)
                            .addComponent(lblCat)
                            .addComponent(lblLoc)
                            .addComponent(lblDesc))
                        .addGap(24, 24, 24)
                        .addGroup(pnlReportLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cmbType, 0, 320, Short.MAX_VALUE)
                            .addComponent(txtTitle)
                            .addComponent(cmbCategory, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtLocation)
                            .addComponent(txtDescription))))
                .addContainerGap(400, Short.MAX_VALUE))
        );
        pnlReportLayout.setVerticalGroup(
            pnlReportLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlReportLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(pnlReportLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblType)
                    .addComponent(cmbType, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlReportLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTitle)
                    .addComponent(txtTitle, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlReportLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCat)
                    .addComponent(cmbCategory, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlReportLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblLoc)
                    .addComponent(txtLocation, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pnlReportLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDesc)
                    .addComponent(txtDescription, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24)
                .addComponent(btnSubmitReport, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(150, Short.MAX_VALUE))
        );

        tabsMain.addTab("REPORT ITEM", pnlReport);

        tblClaims.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] { "ID", "Item", "Status", "Note" }
        ) {
            boolean[] canEdit = new boolean [] { false, false, false, false };
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPaneClaims.setViewportView(tblClaims);
        btnCancelClaim.setText("CANCEL PENDING CLAIM");
        btnCancelClaim.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelClaimActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlClaimsLayout = new javax.swing.GroupLayout(pnlClaims);
        pnlClaims.setLayout(pnlClaimsLayout);
        pnlClaimsLayout.setHorizontalGroup(
            pnlClaimsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPaneClaims, javax.swing.GroupLayout.DEFAULT_SIZE, 847, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlClaimsLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnCancelClaim)
                .addContainerGap())
        );
        pnlClaimsLayout.setVerticalGroup(
            pnlClaimsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlClaimsLayout.createSequentialGroup()
                .addComponent(jScrollPaneClaims, javax.swing.GroupLayout.DEFAULT_SIZE, 350, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnCancelClaim, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        tabsMain.addTab("MY CLAIMS", pnlClaims);

        tblNotifications.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] { "Date", "Message", "Read" }
        ) {
            boolean[] canEdit = new boolean [] { false, false, false };
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPaneNotif.setViewportView(tblNotifications);
        btnMarkAllRead.setText("MARK ALL READ");
        btnMarkAllRead.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMarkAllReadActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlNotificationsLayout = new javax.swing.GroupLayout(pnlNotifications);
        pnlNotifications.setLayout(pnlNotificationsLayout);
        pnlNotificationsLayout.setHorizontalGroup(
            pnlNotificationsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPaneNotif, javax.swing.GroupLayout.DEFAULT_SIZE, 847, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlNotificationsLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnMarkAllRead)
                .addContainerGap())
        );
        pnlNotificationsLayout.setVerticalGroup(
            pnlNotificationsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlNotificationsLayout.createSequentialGroup()
                .addComponent(jScrollPaneNotif, javax.swing.GroupLayout.DEFAULT_SIZE, 350, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnMarkAllRead, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        tabsMain.addTab("NOTIFICATIONS", pnlNotifications);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlHeader, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(tabsMain, javax.swing.GroupLayout.DEFAULT_SIZE, 852, Short.MAX_VALUE)
                .addGap(14, 14, 14))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(tabsMain, javax.swing.GroupLayout.DEFAULT_SIZE, 440, Short.MAX_VALUE)
                .addGap(14, 14, 14))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnHomeActionPerformed(java.awt.event.ActionEvent evt) {
        new HomeFrame().setVisible(true);
        dispose();
    }

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {
        DataStore.getInstance().setCurrentUser(null);
        new LoginRegisterFrame().setVisible(true);
        dispose();
    }

    private void btnSubmitReportActionPerformed(java.awt.event.ActionEvent evt) {
        String title = txtTitle.getText().trim();
        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Title is required.");
            return;
        }
        DataStore.getInstance().addItem(title, txtDescription.getText(), (String) cmbType.getSelectedItem(),
                (String) cmbCategory.getSelectedItem(), txtLocation.getText(), DataStore.todayDate(), "",
                DataStore.getInstance().getCurrentUser());
        JOptionPane.showMessageDialog(this, "Report submitted!");
        txtTitle.setText("");
        txtLocation.setText("");
        txtDescription.setText("");
    }

    private void btnCancelClaimActionPerformed(java.awt.event.ActionEvent evt) {
        int row = tblClaims.getSelectedRow();
        if (row < 0) return;
        int id = (Integer) tblClaims.getValueAt(row, 0);
        Claim c = DataStore.getInstance().findClaimById(id);
        if (c != null && "Pending".equalsIgnoreCase(c.getStatus())) {
            DataStore.getInstance().cancelClaim(c, DataStore.getInstance().getCurrentUser());
            refreshData();
        }
    }

    private void btnMarkAllReadActionPerformed(java.awt.event.ActionEvent evt) {
        User u = DataStore.getInstance().getCurrentUser();
        if (u != null) {
            DataStore.getInstance().markAllNotificationsRead(u.getId());
            refreshData();
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancelClaim;
    private javax.swing.JButton btnHome;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnMarkAllRead;
    private javax.swing.JButton btnSubmitReport;
    private javax.swing.JComboBox cmbCategory;
    private javax.swing.JComboBox cmbType;
    private javax.swing.JScrollPane jScrollPaneClaims;
    private javax.swing.JScrollPane jScrollPaneNotif;
    private javax.swing.JLabel lblCat;
    private javax.swing.JLabel lblDesc;
    private javax.swing.JLabel lblHeader;
    private javax.swing.JLabel lblLoc;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblType;
    private javax.swing.JPanel pnlClaims;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlNotifications;
    private javax.swing.JPanel pnlReport;
    private javax.swing.JTabbedPane tabsMain;
    private javax.swing.JTable tblClaims;
    private javax.swing.JTable tblNotifications;
    private javax.swing.JTextField txtDescription;
    private javax.swing.JTextField txtLocation;
    private javax.swing.JTextField txtTitle;
    // End of variables declaration//GEN-END:variables
}
