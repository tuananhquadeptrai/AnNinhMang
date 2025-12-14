package Cau5;

import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import javax.swing.SwingUtilities;

public class MulticastClient extends javax.swing.JFrame {

    private MulticastSocket socket;
    private InetAddress group;
    private boolean running = false;
    private Thread receiveThread;

    public MulticastClient() {
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblGroup = new javax.swing.JLabel();
        txtGroup = new javax.swing.JTextField();
        lblPort = new javax.swing.JLabel();
        txtPort = new javax.swing.JTextField();
        btnJoin = new javax.swing.JButton();
        btnLeave = new javax.swing.JButton();
        scrollMessages = new javax.swing.JScrollPane();
        txtMessages = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Multicast Client");

        lblGroup.setText("Group:");

        txtGroup.setText("230.0.0.1");

        lblPort.setText("Port:");

        txtPort.setText("5000");

        btnJoin.setText("Join");
        btnJoin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnJoinActionPerformed(evt);
            }
        });

        btnLeave.setText("Leave");
        btnLeave.setEnabled(false);
        btnLeave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLeaveActionPerformed(evt);
            }
        });

        txtMessages.setColumns(20);
        txtMessages.setRows(5);
        txtMessages.setEditable(false);
        scrollMessages.setViewportView(txtMessages);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(scrollMessages)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblGroup)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtGroup, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblPort)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtPort, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnJoin)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnLeave)
                        .addGap(0, 50, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblGroup)
                    .addComponent(txtGroup, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblPort)
                    .addComponent(txtPort, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnJoin)
                    .addComponent(btnLeave))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(scrollMessages, javax.swing.GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnJoinActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnJoinActionPerformed
        try {
            String groupAddress = txtGroup.getText().trim();
            int port = Integer.parseInt(txtPort.getText().trim());
            
            group = InetAddress.getByName(groupAddress);
            socket = new MulticastSocket(port);
            socket.joinGroup(group);
            
            running = true;
            btnJoin.setEnabled(false);
            btnLeave.setEnabled(true);
            txtGroup.setEnabled(false);
            txtPort.setEnabled(false);
            
            appendMessage("Joined multicast group: " + groupAddress + ":" + port);
            
            receiveThread = new Thread(() -> {
                byte[] buffer = new byte[1024];
                while (running) {
                    try {
                        DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                        socket.receive(packet);
                        String message = new String(packet.getData(), 0, packet.getLength());
                        String sender = packet.getAddress().getHostAddress();
                        SwingUtilities.invokeLater(() -> {
                            appendMessage("[" + sender + "]: " + message);
                        });
                    } catch (Exception e) {
                        if (running) {
                            SwingUtilities.invokeLater(() -> {
                                appendMessage("Error receiving: " + e.getMessage());
                            });
                        }
                    }
                }
            });
            receiveThread.start();
            
        } catch (Exception e) {
            appendMessage("Error joining group: " + e.getMessage());
        }
    }//GEN-LAST:event_btnJoinActionPerformed

    private void btnLeaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLeaveActionPerformed
        try {
            running = false;
            if (socket != null) {
                socket.leaveGroup(group);
                socket.close();
            }
            
            btnJoin.setEnabled(true);
            btnLeave.setEnabled(false);
            txtGroup.setEnabled(true);
            txtPort.setEnabled(true);
            
            appendMessage("Left multicast group");
            
        } catch (Exception e) {
            appendMessage("Error leaving group: " + e.getMessage());
        }
    }//GEN-LAST:event_btnLeaveActionPerformed

    private void appendMessage(String message) {
        txtMessages.append(message + "\n");
        txtMessages.setCaretPosition(txtMessages.getDocument().getLength());
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MulticastClient().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnJoin;
    private javax.swing.JButton btnLeave;
    private javax.swing.JLabel lblGroup;
    private javax.swing.JLabel lblPort;
    private javax.swing.JScrollPane scrollMessages;
    private javax.swing.JTextArea txtMessages;
    private javax.swing.JTextField txtGroup;
    private javax.swing.JTextField txtPort;
    // End of variables declaration//GEN-END:variables
}
