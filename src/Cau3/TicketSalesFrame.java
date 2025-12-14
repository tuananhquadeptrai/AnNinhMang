package Cau3;

import javax.swing.SwingUtilities;

public class TicketSalesFrame extends javax.swing.JFrame {

    private int syncSoldResult = 0;
    private int syncRemainingResult = 0;
    private int unsyncSoldResult = 0;
    private int unsyncRemainingResult = 0;

    public TicketSalesFrame() {
        initComponents();
        setLocationRelativeTo(null);
    }

    class TicketCounter {
        private int availableTickets;
        private int soldTickets;
        private final boolean synchronizedMode;

        public TicketCounter(int totalTickets, boolean synchronizedMode) {
            this.availableTickets = totalTickets;
            this.soldTickets = 0;
            this.synchronizedMode = synchronizedMode;
        }

        public boolean sellTicket(String threadName) {
            if (synchronizedMode) {
                return sellTicketSync(threadName);
            } else {
                return sellTicketUnsync(threadName);
            }
        }

        private synchronized boolean sellTicketSync(String threadName) {
            if (availableTickets > 0) {
                availableTickets--;
                soldTickets++;
                final String msg = threadName + " bán vé. Còn lại: " + availableTickets + "\n";
                SwingUtilities.invokeLater(() -> txtLog.append(msg));
                return true;
            }
            return false;
        }

        private boolean sellTicketUnsync(String threadName) {
            if (availableTickets > 0) {
                int temp = availableTickets;
                try {
                    Thread.sleep(0, 1);
                } catch (InterruptedException e) {}
                availableTickets = temp - 1;
                soldTickets++;
                final String msg = threadName + " bán vé. Còn lại: " + availableTickets + "\n";
                SwingUtilities.invokeLater(() -> txtLog.append(msg));
                return true;
            }
            return false;
        }

        public int getSoldTickets() {
            return soldTickets;
        }

        public int getAvailableTickets() {
            return availableTickets;
        }
    }

    class TicketSeller extends Thread {
        private final TicketCounter counter;

        public TicketSeller(String name, TicketCounter counter) {
            super(name);
            this.counter = counter;
        }

        @Override
        public void run() {
            while (counter.sellTicket(getName())) {
                try {
                    Thread.sleep(1);
                } catch (InterruptedException e) {
                    break;
                }
            }
        }
    }

    private void runSimulation(boolean synchronizedMode) {
        int totalTickets;
        int numThreads;
        try {
            totalTickets = Integer.parseInt(txtTotalTickets.getText().trim());
            numThreads = Integer.parseInt(txtNumThreads.getText().trim());
        } catch (NumberFormatException e) {
            txtLog.append("Lỗi: Vui lòng nhập số hợp lệ!\n");
            return;
        }

        String mode = synchronizedMode ? "ĐỒNG BỘ" : "KHÔNG ĐỒNG BỘ";
        txtLog.append("=== Bắt đầu chế độ " + mode + " ===\n");

        TicketCounter counter = new TicketCounter(totalTickets, synchronizedMode);
        Thread[] sellers = new Thread[numThreads];

        for (int i = 0; i < numThreads; i++) {
            sellers[i] = new TicketSeller("Thread-" + (i + 1), counter);
        }

        new Thread(() -> {
            for (Thread seller : sellers) {
                seller.start();
            }

            for (Thread seller : sellers) {
                try {
                    seller.join();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

            SwingUtilities.invokeLater(() -> {
                int sold = counter.getSoldTickets();
                int remaining = counter.getAvailableTickets();

                if (synchronizedMode) {
                    syncSoldResult = sold;
                    syncRemainingResult = remaining;
                    txtSyncSold.setText(String.valueOf(sold));
                    txtSyncRemaining.setText(String.valueOf(remaining));
                } else {
                    unsyncSoldResult = sold;
                    unsyncRemainingResult = remaining;
                    txtUnsyncSold.setText(String.valueOf(sold));
                    txtUnsyncRemaining.setText(String.valueOf(remaining));
                }

                updateDiscrepancy();
                txtLog.append("=== Kết thúc chế độ " + mode + " ===\n");
                txtLog.append("Đã bán: " + sold + ", Còn lại: " + remaining + "\n\n");

                btnRunSync.setEnabled(true);
                btnRunUnsync.setEnabled(true);
            });
        }).start();
    }

    private void updateDiscrepancy() {
        int totalTickets = Integer.parseInt(txtTotalTickets.getText().trim());
        
        if (!txtUnsyncSold.getText().isEmpty()) {
            int expectedSold = totalTickets;
            int actualSold = unsyncSoldResult;
            int remaining = unsyncRemainingResult;
            
            int discrepancySold = actualSold - expectedSold;
            int discrepancyRemaining = remaining;
            
            StringBuilder sb = new StringBuilder();
            if (discrepancySold != 0 || discrepancyRemaining != 0) {
                sb.append("Bán thừa: ").append(discrepancySold > 0 ? discrepancySold : 0);
                sb.append(" | Còn sai: ").append(discrepancyRemaining);
                sb.append(" (Race condition!)");
            } else {
                sb.append("Không có sai lệch");
            }
            txtDiscrepancy.setText(sb.toString());
            
            txtLog.append("\n*** SO SÁNH SAI LỆCH ***\n");
            txtLog.append("Tổng vé ban đầu: " + totalTickets + "\n");
            txtLog.append("Sync - Đã bán: " + syncSoldResult + ", Còn lại: " + syncRemainingResult + "\n");
            txtLog.append("Unsync - Đã bán: " + unsyncSoldResult + ", Còn lại: " + unsyncRemainingResult + "\n");
            
            if (syncSoldResult > 0) {
                if (unsyncSoldResult != syncSoldResult || unsyncRemainingResult != syncRemainingResult) {
                    txtLog.append("=> KẾT LUẬN: Chế độ KHÔNG ĐỒNG BỘ có SAI LỆCH do race condition!\n");
                    txtLog.append("   - Số vé bán chênh lệch: " + (unsyncSoldResult - syncSoldResult) + "\n");
                } else {
                    txtLog.append("=> KẾT LUẬN: Không phát hiện sai lệch lần này (thử lại với nhiều thread hơn)\n");
                }
            }
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlConfig = new javax.swing.JPanel();
        lblTotalTickets = new javax.swing.JLabel();
        txtTotalTickets = new javax.swing.JTextField();
        lblNumThreads = new javax.swing.JLabel();
        txtNumThreads = new javax.swing.JTextField();
        pnlButtons = new javax.swing.JPanel();
        btnRunSync = new javax.swing.JButton();
        btnRunUnsync = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        pnlResults = new javax.swing.JPanel();
        lblSyncSold = new javax.swing.JLabel();
        txtSyncSold = new javax.swing.JTextField();
        lblSyncRemaining = new javax.swing.JLabel();
        txtSyncRemaining = new javax.swing.JTextField();
        lblUnsyncSold = new javax.swing.JLabel();
        txtUnsyncSold = new javax.swing.JTextField();
        lblUnsyncRemaining = new javax.swing.JLabel();
        txtUnsyncRemaining = new javax.swing.JTextField();
        lblDiscrepancy = new javax.swing.JLabel();
        txtDiscrepancy = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtLog = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Demo Đồng Bộ Hóa Thread - Bán Vé");

        pnlConfig.setBorder(javax.swing.BorderFactory.createTitledBorder("Cấu hình"));

        lblTotalTickets.setText("Tổng số vé:");

        txtTotalTickets.setText("100");

        lblNumThreads.setText("Số thread:");

        txtNumThreads.setText("5");

        javax.swing.GroupLayout pnlConfigLayout = new javax.swing.GroupLayout(pnlConfig);
        pnlConfig.setLayout(pnlConfigLayout);
        pnlConfigLayout.setHorizontalGroup(
            pnlConfigLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlConfigLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTotalTickets)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtTotalTickets, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblNumThreads)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNumThreads, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        pnlConfigLayout.setVerticalGroup(
            pnlConfigLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlConfigLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlConfigLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTotalTickets)
                    .addComponent(txtTotalTickets, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNumThreads)
                    .addComponent(txtNumThreads, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        pnlButtons.setBorder(javax.swing.BorderFactory.createTitledBorder("Điều khiển"));

        btnRunSync.setText("Chạy Đồng Bộ (Synchronized)");
        btnRunSync.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRunSyncActionPerformed(evt);
            }
        });

        btnRunUnsync.setText("Chạy Không Đồng Bộ");
        btnRunUnsync.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRunUnsyncActionPerformed(evt);
            }
        });

        btnReset.setText("Reset");
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlButtonsLayout = new javax.swing.GroupLayout(pnlButtons);
        pnlButtons.setLayout(pnlButtonsLayout);
        pnlButtonsLayout.setHorizontalGroup(
            pnlButtonsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlButtonsLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnRunSync)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 30, Short.MAX_VALUE)
                .addComponent(btnRunUnsync)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 30, Short.MAX_VALUE)
                .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        pnlButtonsLayout.setVerticalGroup(
            pnlButtonsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlButtonsLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlButtonsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRunSync)
                    .addComponent(btnRunUnsync)
                    .addComponent(btnReset))
                .addContainerGap())
        );

        pnlResults.setBorder(javax.swing.BorderFactory.createTitledBorder("Kết quả"));

        lblSyncSold.setText("Sync - Đã bán:");

        txtSyncSold.setEditable(false);

        lblSyncRemaining.setText("Còn lại:");

        txtSyncRemaining.setEditable(false);

        lblUnsyncSold.setText("Unsync - Đã bán:");

        txtUnsyncSold.setEditable(false);

        lblUnsyncRemaining.setText("Còn lại:");

        txtUnsyncRemaining.setEditable(false);

        lblDiscrepancy.setText("Sai lệch:");

        txtDiscrepancy.setEditable(false);

        javax.swing.GroupLayout pnlResultsLayout = new javax.swing.GroupLayout(pnlResults);
        pnlResults.setLayout(pnlResultsLayout);
        pnlResultsLayout.setHorizontalGroup(
            pnlResultsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlResultsLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlResultsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblSyncSold)
                    .addComponent(lblUnsyncSold)
                    .addComponent(lblDiscrepancy))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlResultsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtSyncSold, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtUnsyncSold, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtDiscrepancy, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 40, Short.MAX_VALUE)
                .addGroup(pnlResultsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblSyncRemaining)
                    .addComponent(lblUnsyncRemaining))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlResultsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtSyncRemaining, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtUnsyncRemaining, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        pnlResultsLayout.setVerticalGroup(
            pnlResultsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlResultsLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlResultsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblSyncSold)
                    .addComponent(txtSyncSold, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSyncRemaining)
                    .addComponent(txtSyncRemaining, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlResultsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblUnsyncSold)
                    .addComponent(txtUnsyncSold, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblUnsyncRemaining)
                    .addComponent(txtUnsyncRemaining, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlResultsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDiscrepancy)
                    .addComponent(txtDiscrepancy, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        txtLog.setColumns(20);
        txtLog.setRows(5);
        jScrollPane1.setViewportView(txtLog);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addComponent(pnlConfig, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlButtons, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pnlResults, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlConfig, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlButtons, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlResults, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnRunSyncActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRunSyncActionPerformed
        btnRunSync.setEnabled(false);
        btnRunUnsync.setEnabled(false);
        runSimulation(true);
    }//GEN-LAST:event_btnRunSyncActionPerformed

    private void btnRunUnsyncActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRunUnsyncActionPerformed
        btnRunSync.setEnabled(false);
        btnRunUnsync.setEnabled(false);
        runSimulation(false);
    }//GEN-LAST:event_btnRunUnsyncActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        txtSyncSold.setText("");
        txtSyncRemaining.setText("");
        txtUnsyncSold.setText("");
        txtUnsyncRemaining.setText("");
        txtDiscrepancy.setText("");
        txtLog.setText("");
        syncSoldResult = 0;
        syncRemainingResult = 0;
        unsyncSoldResult = 0;
        unsyncRemainingResult = 0;
    }//GEN-LAST:event_btnResetActionPerformed

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TicketSalesFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> {
            new TicketSalesFrame().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnRunSync;
    private javax.swing.JButton btnRunUnsync;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDiscrepancy;
    private javax.swing.JLabel lblNumThreads;
    private javax.swing.JLabel lblSyncRemaining;
    private javax.swing.JLabel lblSyncSold;
    private javax.swing.JLabel lblTotalTickets;
    private javax.swing.JLabel lblUnsyncRemaining;
    private javax.swing.JLabel lblUnsyncSold;
    private javax.swing.JPanel pnlButtons;
    private javax.swing.JPanel pnlConfig;
    private javax.swing.JPanel pnlResults;
    private javax.swing.JTextField txtDiscrepancy;
    private javax.swing.JTextArea txtLog;
    private javax.swing.JTextField txtNumThreads;
    private javax.swing.JTextField txtSyncRemaining;
    private javax.swing.JTextField txtSyncSold;
    private javax.swing.JTextField txtTotalTickets;
    private javax.swing.JTextField txtUnsyncRemaining;
    private javax.swing.JTextField txtUnsyncSold;
    // End of variables declaration//GEN-END:variables
}
