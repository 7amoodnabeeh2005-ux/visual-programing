package zaytoonah.lostfound.ui;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import zaytoonah.lostfound.model.Item;
import zaytoonah.lostfound.service.DataStore;

public class HomeFrame extends javax.swing.JFrame {

    public HomeFrame() {
        initComponents();
        loadCategories();
        refreshTable();
    }

    private void loadCategories() {
        cmbCategory.removeAllItems();
        cmbCategory.addItem("All");
        for (String c : DataStore.getInstance().getActiveCategoryNames()) {
            cmbCategory.addItem(c);
        }
    }

    private void refreshTable() {
        DefaultTableModel m = (DefaultTableModel) tblItems.getModel();
        m.setRowCount(0);
        String kw = txtKeyword.getText().trim().toLowerCase();
        String type = (String) cmbType.getSelectedItem();
        String cat = (String) cmbCategory.getSelectedItem();
        String loc = txtLocation.getText().trim().toLowerCase();
        String from = txtDateFrom.getText().trim();
        String to = txtDateTo.getText().trim();
        for (Item item : DataStore.getInstance().getItems()) {
            if ("Removed".equalsIgnoreCase(item.getStatus())) continue;
            if (!kw.isEmpty() && !item.getTitle().toLowerCase().contains(kw)) continue;
            if (type != null && !"All".equals(type) && !item.getType().equalsIgnoreCase(type)) continue;
            if (cat != null && !"All".equals(cat) && !item.getCategory().equalsIgnoreCase(cat)) continue;
            if (!loc.isEmpty() && !item.getLocation().toLowerCase().contains(loc)) continue;
            if (!from.isEmpty() && item.getDate().compareTo(from) < 0) continue;
            if (!to.isEmpty() && item.getDate().compareTo(to) > 0) continue;
            m.addRow(new Object[]{item.getId(), item.getTitle(), item.getType(), item.getLocation(), item.getStatus(), item.getDate()});
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlNav = new javax.swing.JPanel();
        btnHome = new javax.swing.JButton();
        btnReportItem = new javax.swing.JButton();
        btnMyClaims = new javax.swing.JButton();
        btnNotifications = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        lblSearch = new javax.swing.JLabel();
        txtKeyword = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        pnlFilters = new javax.swing.JPanel();
        lblType = new javax.swing.JLabel();
        cmbType = new javax.swing.JComboBox();
        lblCategory = new javax.swing.JLabel();
        cmbCategory = new javax.swing.JComboBox();
        lblLocation = new javax.swing.JLabel();
        txtLocation = new javax.swing.JTextField();
        lblFrom = new javax.swing.JLabel();
        txtDateFrom = new javax.swing.JTextField();
        lblTo = new javax.swing.JLabel();
        txtDateTo = new javax.swing.JTextField();
        btnApply = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblItems = new javax.swing.JTable();
        lblHint = new javax.swing.JLabel();
        btnView = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Zaytoonah Lost & Found - Home");

        pnlNav.setBackground(new java.awt.Color(0, 102, 51));

        btnHome.setText("Home");
        btnReportItem.setText("Report Item");
        btnReportItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReportItemActionPerformed(evt);
            }
        });
        btnMyClaims.setText("My Claims");
        btnMyClaims.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMyClaimsActionPerformed(evt);
            }
        });
        btnNotifications.setText("Notifications");
        btnNotifications.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNotificationsActionPerformed(evt);
            }
        });
        btnLogout.setText("Logout");
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlNavLayout = new javax.swing.GroupLayout(pnlNav);
        pnlNav.setLayout(pnlNavLayout);
        pnlNavLayout.setHorizontalGroup(
            pnlNavLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlNavLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(btnHome)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnReportItem)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnMyClaims)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnNotifications)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnLogout)
                .addGap(12, 12, 12))
        );
        pnlNavLayout.setVerticalGroup(
            pnlNavLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlNavLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(pnlNavLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnHome)
                    .addComponent(btnReportItem)
                    .addComponent(btnMyClaims)
                    .addComponent(btnNotifications)
                    .addComponent(btnLogout))
                .addContainerGap(10, Short.MAX_VALUE))
        );

        lblSearch.setText("Search by keyword");
        btnSearch.setText("Search");
        btnSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSearchActionPerformed(evt);
            }
        });

        pnlFilters.setBorder(javax.swing.BorderFactory.createTitledBorder("FILTERS"));
        lblType.setText("Type: All / Lost / Found");
        cmbType.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "All", "Lost", "Found" }));
        lblCategory.setText("Category");
        lblLocation.setText("Location");
        lblFrom.setText("Date from");
        lblTo.setText("Date to");
        btnApply.setText("Apply Filters");
        btnApply.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnApplyActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlFiltersLayout = new javax.swing.GroupLayout(pnlFilters);
        pnlFilters.setLayout(pnlFiltersLayout);
        pnlFiltersLayout.setHorizontalGroup(
            pnlFiltersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFiltersLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlFiltersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblType, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cmbType, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblCategory, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cmbCategory, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblLocation, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtLocation)
                    .addComponent(lblFrom, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtDateFrom)
                    .addComponent(lblTo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtDateTo)
                    .addComponent(btnApply, javax.swing.GroupLayout.DEFAULT_SIZE, 178, Short.MAX_VALUE))
                .addContainerGap())
        );
        pnlFiltersLayout.setVerticalGroup(
            pnlFiltersLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFiltersLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblType)
                .addComponent(cmbType, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblCategory)
                .addComponent(cmbCategory, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblLocation)
                .addComponent(txtLocation, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblFrom)
                .addComponent(txtDateFrom, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblTo)
                .addComponent(txtDateTo, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnApply, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        tblItems.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] { "ID", "Item", "Type", "Place", "Status", "Date" }
        ) {
            boolean[] canEdit = new boolean [] { false, false, false, false, false, false };
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblItems);

        lblHint.setText("Select View to open item details and claim request.");
        btnView.setText("View");
        btnView.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnViewActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlNav, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblSearch)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtKeyword)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(pnlFilters, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 690, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblHint)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnView, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGap(14, 14, 14))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlNav, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblSearch)
                    .addComponent(txtKeyword, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pnlFilters, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblHint)
                            .addComponent(btnView, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(14, 14, 14))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnReportItemActionPerformed(java.awt.event.ActionEvent evt) {
        new UserDashboardFrame(0).setVisible(true);
        dispose();
    }

    private void btnMyClaimsActionPerformed(java.awt.event.ActionEvent evt) {
        new UserDashboardFrame(1).setVisible(true);
        dispose();
    }

    private void btnNotificationsActionPerformed(java.awt.event.ActionEvent evt) {
        new UserDashboardFrame(2).setVisible(true);
        dispose();
    }

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {
        DataStore.getInstance().setCurrentUser(null);
        new LoginRegisterFrame().setVisible(true);
        dispose();
    }

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {
        refreshTable();
    }

    private void btnApplyActionPerformed(java.awt.event.ActionEvent evt) {
        refreshTable();
    }

    private void btnViewActionPerformed(java.awt.event.ActionEvent evt) {
        int row = tblItems.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select an item first.");
            return;
        }
        int id = (Integer) tblItems.getValueAt(row, 0);
        final Item item = DataStore.getInstance().findItemById(id);
        if (item == null) return;
        final JDialog d = new JDialog(this, item.getTitle(), true);
        d.setSize(420, 340);
        d.setLocationRelativeTo(this);
        JPanel p = new JPanel(new BorderLayout(8, 8));
        p.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JTextArea ta = new JTextArea("Title: " + item.getTitle() + "\nType: " + item.getType() + "\nLocation: " + item.getLocation() + "\nStatus: " + item.getStatus() + "\nDescription: " + item.getDescription());
        ta.setEditable(false);
        p.add(new JScrollPane(ta), BorderLayout.CENTER);
        JPanel claim = new JPanel(new GridLayout(3, 1, 4, 4));
        final JTextField txtProof = new JTextField();
        JButton btnSend = new JButton("Send Claim Request");
        btnSend.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (txtProof.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(d, "Proof is required.");
                    return;
                }
                DataStore.getInstance().addClaim(item, DataStore.getInstance().getCurrentUser(), "Claim request", txtProof.getText().trim());
                JOptionPane.showMessageDialog(d, "Claim submitted!");
                d.dispose();
                refreshTable();
            }
        });
        claim.add(new JLabel("Proof of ownership:"));
        claim.add(txtProof);
        claim.add(btnSend);
        p.add(claim, BorderLayout.SOUTH);
        d.setContentPane(p);
        d.setVisible(true);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnApply;
    private javax.swing.JButton btnHome;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnMyClaims;
    private javax.swing.JButton btnNotifications;
    private javax.swing.JButton btnReportItem;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnView;
    private javax.swing.JComboBox cmbCategory;
    private javax.swing.JComboBox cmbType;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCategory;
    private javax.swing.JLabel lblFrom;
    private javax.swing.JLabel lblHint;
    private javax.swing.JLabel lblLocation;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JLabel lblTo;
    private javax.swing.JLabel lblType;
    private javax.swing.JPanel pnlFilters;
    private javax.swing.JPanel pnlNav;
    private javax.swing.JTable tblItems;
    private javax.swing.JTextField txtDateFrom;
    private javax.swing.JTextField txtDateTo;
    private javax.swing.JTextField txtKeyword;
    private javax.swing.JTextField txtLocation;
    // End of variables declaration//GEN-END:variables
}
