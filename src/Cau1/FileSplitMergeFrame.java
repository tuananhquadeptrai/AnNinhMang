package Cau1;

import javax.swing.*;
import java.io.*;

public class FileSplitMergeFrame extends javax.swing.JFrame {

    public FileSplitMergeFrame() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblSourceFile = new javax.swing.JLabel();
        txtSourceFile = new javax.swing.JTextField();
        btnBrowseSource = new javax.swing.JButton();
        lblPartFolder = new javax.swing.JLabel();
        txtPartFolder = new javax.swing.JTextField();
        btnBrowsePartFolder = new javax.swing.JButton();
        lblOutputFile = new javax.swing.JLabel();
        txtOutputFile = new javax.swing.JTextField();
        btnBrowseOutputFile = new javax.swing.JButton();
        btnSplit = new javax.swing.JButton();
        btnMerge = new javax.swing.JButton();
        lblLog = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtLog = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Chia Ghep File Nhi Phan");

        lblSourceFile.setText("File nguon:");

        txtSourceFile.setEditable(false);

        btnBrowseSource.setText("Chon...");
        btnBrowseSource.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBrowseSourceActionPerformed(evt);
            }
        });

        lblPartFolder.setText("Thu muc doan:");

        txtPartFolder.setEditable(false);

        btnBrowsePartFolder.setText("Chon...");
        btnBrowsePartFolder.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBrowsePartFolderActionPerformed(evt);
            }
        });

        lblOutputFile.setText("File ket qua:");

        txtOutputFile.setEditable(false);

        btnBrowseOutputFile.setText("Chon...");
        btnBrowseOutputFile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBrowseOutputFileActionPerformed(evt);
            }
        });

        btnSplit.setText("Chia File");
        btnSplit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSplitActionPerformed(evt);
            }
        });

        btnMerge.setText("Ghep File");
        btnMerge.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMergeActionPerformed(evt);
            }
        });

        lblLog.setText("Log:");

        txtLog.setColumns(20);
        txtLog.setRows(5);
        txtLog.setEditable(false);
        jScrollPane1.setViewportView(txtLog);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblSourceFile)
                            .addComponent(lblPartFolder)
                            .addComponent(lblOutputFile)
                            .addComponent(lblLog))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txtSourceFile, javax.swing.GroupLayout.DEFAULT_SIZE, 350, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnBrowseSource))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txtPartFolder)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnBrowsePartFolder))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txtOutputFile)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnBrowseOutputFile))))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnSplit, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnMerge, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblSourceFile)
                    .addComponent(txtSourceFile, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBrowseSource))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPartFolder)
                    .addComponent(txtPartFolder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBrowsePartFolder))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblOutputFile)
                    .addComponent(txtOutputFile, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBrowseOutputFile))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSplit)
                    .addComponent(btnMerge))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblLog)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnBrowseSourceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBrowseSourceActionPerformed
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            txtSourceFile.setText(chooser.getSelectedFile().getAbsolutePath());
        }
    }//GEN-LAST:event_btnBrowseSourceActionPerformed

    private void btnBrowsePartFolderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBrowsePartFolderActionPerformed
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            txtPartFolder.setText(chooser.getSelectedFile().getAbsolutePath());
        }
    }//GEN-LAST:event_btnBrowsePartFolderActionPerformed

    private void btnBrowseOutputFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBrowseOutputFileActionPerformed
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            txtOutputFile.setText(chooser.getSelectedFile().getAbsolutePath());
        }
    }//GEN-LAST:event_btnBrowseOutputFileActionPerformed

    private void btnSplitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSplitActionPerformed
        splitFile();
    }//GEN-LAST:event_btnSplitActionPerformed

    private void btnMergeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMergeActionPerformed
        mergeFiles();
    }//GEN-LAST:event_btnMergeActionPerformed

    private void log(String message) {
        txtLog.append(message + "\n");
    }

    private void splitFile() {
        String sourceFilePath = txtSourceFile.getText();
        String partFolderPath = txtPartFolder.getText();

        if (sourceFilePath.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui long chon file nguon!", "Loi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        File sourceFile = new File(sourceFilePath);
        if (!sourceFile.exists()) {
            JOptionPane.showMessageDialog(this, "File nguon khong ton tai!", "Loi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (partFolderPath.isEmpty()) {
            partFolderPath = sourceFile.getParent() + File.separator + sourceFile.getName() + "_parts";
            txtPartFolder.setText(partFolderPath);
        }

        File partFolder = new File(partFolderPath);
        if (!partFolder.exists()) {
            partFolder.mkdirs();
        }

        log("Bat dau chia file: " + sourceFilePath);
        log("Thu muc luu doan: " + partFolderPath);

        int partIndex = 1;
        long totalBytes = 0;
        byte[] buffer = new byte[100];

        try (FileInputStream fis = new FileInputStream(sourceFile)) {
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                String partFileName = String.format("part_%04d.bin", partIndex);
                File partFile = new File(partFolder, partFileName);

                try (FileOutputStream fos = new FileOutputStream(partFile)) {
                    fos.write(buffer, 0, bytesRead);
                }

                totalBytes += bytesRead;
                log("Da tao: " + partFileName + " (" + bytesRead + " byte)");
                partIndex++;
            }

            log("=== HOAN THANH CHIA FILE ===");
            log("So doan: " + (partIndex - 1));
            log("Tong so byte xu ly: " + totalBytes);

        } catch (IOException e) {
            log("Loi khi chia file: " + e.getMessage());
            JOptionPane.showMessageDialog(this, "Loi: " + e.getMessage(), "Loi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void mergeFiles() {
        String partFolderPath = txtPartFolder.getText();
        String outputFilePath = txtOutputFile.getText();

        if (partFolderPath.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui long chon thu muc chua cac doan!", "Loi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (outputFilePath.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui long chon file ket qua!", "Loi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        File partFolder = new File(partFolderPath);
        if (!partFolder.exists() || !partFolder.isDirectory()) {
            JOptionPane.showMessageDialog(this, "Thu muc doan khong ton tai!", "Loi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        File[] partFiles = partFolder.listFiles((dir, name) -> name.startsWith("part_") && name.endsWith(".bin"));
        if (partFiles == null || partFiles.length == 0) {
            JOptionPane.showMessageDialog(this, "Khong tim thay file doan trong thu muc!", "Loi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        java.util.Arrays.sort(partFiles, (f1, f2) -> f1.getName().compareTo(f2.getName()));

        log("Bat dau ghep file...");
        log("Thu muc doan: " + partFolderPath);
        log("File ket qua: " + outputFilePath);
        log("So doan tim thay: " + partFiles.length);

        long totalBytes = 0;

        try (FileOutputStream fos = new FileOutputStream(outputFilePath)) {
            byte[] buffer = new byte[1024];

            for (File partFile : partFiles) {
                try (FileInputStream fis = new FileInputStream(partFile)) {
                    int bytesRead;
                    while ((bytesRead = fis.read(buffer)) != -1) {
                        fos.write(buffer, 0, bytesRead);
                        totalBytes += bytesRead;
                    }
                }
                log("Da ghep: " + partFile.getName());
            }

            log("=== HOAN THANH GHEP FILE ===");
            log("So doan da ghep: " + partFiles.length);
            log("Tong so byte xu ly: " + totalBytes);
            log("File ket qua: " + outputFilePath);

        } catch (IOException e) {
            log("Loi khi ghep file: " + e.getMessage());
            JOptionPane.showMessageDialog(this, "Loi: " + e.getMessage(), "Loi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FileSplitMergeFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBrowseOutputFile;
    private javax.swing.JButton btnBrowsePartFolder;
    private javax.swing.JButton btnBrowseSource;
    private javax.swing.JButton btnMerge;
    private javax.swing.JButton btnSplit;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblLog;
    private javax.swing.JLabel lblOutputFile;
    private javax.swing.JLabel lblPartFolder;
    private javax.swing.JLabel lblSourceFile;
    private javax.swing.JTextArea txtLog;
    private javax.swing.JTextField txtOutputFile;
    private javax.swing.JTextField txtPartFolder;
    private javax.swing.JTextField txtSourceFile;
    // End of variables declaration//GEN-END:variables
}
