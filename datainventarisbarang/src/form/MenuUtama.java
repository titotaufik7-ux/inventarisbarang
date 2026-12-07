package form;

import javax.swing.JDesktopPane;
import javax.swing.JOptionPane;
import report.LaporanHelper;

/**
 * .
 */
public class MenuUtama extends javax.swing.JFrame {

    private JDesktopPane desktop;  
    private FormBarang formBarang;

    public MenuUtama() {
        initComponents();
        desktop = new JDesktopPane();
        desktop.setBackground(new java.awt.Color(225, 232, 240));
        getContentPane().add(desktop, java.awt.BorderLayout.CENTER);

        lblUser.setText("User aktif: " + Session.getNamaLengkap() + " (" + Session.getUsername() + ")");
        pnlStatus.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        setSize(920, 680);
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        menuBar = new javax.swing.JMenuBar();
        mnMaster = new javax.swing.JMenu();
        miBarang = new javax.swing.JMenuItem();
        mnLaporan = new javax.swing.JMenu();
        miLaporan = new javax.swing.JMenuItem();
        mnAkun = new javax.swing.JMenu();
        miLogout = new javax.swing.JMenuItem();
        pnlStatus = new javax.swing.JPanel();
        lblUser = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Aplikasi Inventaris Barang");


        mnMaster.setText("Master");

        miBarang.setText("Data Barang");
        miBarang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                miBarangActionPerformed(evt);
            }
        });
        mnMaster.add(miBarang);
        menuBar.add(mnMaster);

        mnLaporan.setText("Laporan");

        miLaporan.setText("Laporan Data Barang");
        miLaporan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                miLaporanActionPerformed(evt);
            }
        });
        mnLaporan.add(miLaporan);
        menuBar.add(mnLaporan);

        mnAkun.setText("Akun");

        miLogout.setText("Logout");
        miLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                miLogoutActionPerformed(evt);
            }
        });
        mnAkun.add(miLogout);
        menuBar.add(mnAkun);
        setJMenuBar(menuBar);

        pnlStatus.setLayout(new java.awt.BorderLayout());

        lblUser.setText("User aktif: -");
        pnlStatus.add(lblUser, java.awt.BorderLayout.WEST);
        getContentPane().add(pnlStatus, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void miBarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_miBarangActionPerformed
        // buka form Data Barang (hanya satu jendela)
        if (formBarang == null || formBarang.isClosed()) {
            formBarang = new FormBarang();
            desktop.add(formBarang);
            formBarang.setLocation(30, 20);
        }
        formBarang.setVisible(true);
        try {
            formBarang.setSelected(true);
        } catch (java.beans.PropertyVetoException ignored) { }
    }//GEN-LAST:event_miBarangActionPerformed

    private void miLaporanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_miLaporanActionPerformed
        LaporanHelper.tampilkan(this); 
    }//GEN-LAST:event_miLaporanActionPerformed

    private void miLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_miLogoutActionPerformed
        int pilih = JOptionPane.showConfirmDialog(this,
                "Yakin ingin logout?", "Konfirmasi Logout", JOptionPane.YES_NO_OPTION);
        if (pilih == JOptionPane.YES_OPTION) {
            Session.clear();
            dispose();
            new FormLogin().setVisible(true);
        }
    }//GEN-LAST:event_miLogoutActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblUser;
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JMenuItem miBarang;
    private javax.swing.JMenuItem miLaporan;
    private javax.swing.JMenuItem miLogout;
    private javax.swing.JMenu mnAkun;
    private javax.swing.JMenu mnLaporan;
    private javax.swing.JMenu mnMaster;
    private javax.swing.JPanel pnlStatus;
    // End of variables declaration//GEN-END:variables
}
