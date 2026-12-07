package form;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import koneksi.Koneksi;
import report.LaporanHelper;

/**
 * Form Data Barang (JInternalFrame): CRUD + Search + Navigasi + Report.
 */
public class FormBarang extends javax.swing.JInternalFrame {

    private DefaultTableModel model;
  
    private int jumlahVal;
    private BigDecimal hargaVal;
    private LocalDate tglVal;

    public FormBarang() {
        initComponents();

        pnlAtas.setBorder(javax.swing.BorderFactory.createEmptyBorder(6, 8, 0, 8));
        pnlForm.setBorder(javax.swing.BorderFactory.createTitledBorder("Form Data Barang"));
        pnlTengah.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 8, 0, 8));

        cmbKategori.setModel(new DefaultComboBoxModel<>(new String[]{
            "Elektronik", "Alat Tulis", "Furniture", "Perlengkapan", "Lainnya"}));
        txtTanggal.setText(LocalDate.now().toString());

        model = new DefaultTableModel(new String[]{
            "Kode", "Nama Barang", "Kategori", "Jumlah", "Harga", "Tgl Masuk"}, 0) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };
        tblBarang.setModel(model);
        tblBarang.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblBarang.setRowHeight(22);

        setSize(820, 560);
        loadTable("");
        setMode(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlAtas = new javax.swing.JPanel();
        pnlForm = new javax.swing.JPanel();
        lblKode = new javax.swing.JLabel();
        txtKode = new javax.swing.JTextField();
        lblNama = new javax.swing.JLabel();
        txtNama = new javax.swing.JTextField();
        lblKategori = new javax.swing.JLabel();
        cmbKategori = new javax.swing.JComboBox<>();
        lblJumlah = new javax.swing.JLabel();
        txtJumlah = new javax.swing.JTextField();
        lblHarga = new javax.swing.JLabel();
        txtHarga = new javax.swing.JTextField();
        lblTanggal = new javax.swing.JLabel();
        txtTanggal = new javax.swing.JTextField();
        pnlTombol = new javax.swing.JPanel();
        btnSimpan = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        btnCetak = new javax.swing.JButton();
        pnlTengah = new javax.swing.JPanel();
        pnlCari = new javax.swing.JPanel();
        lblCari = new javax.swing.JLabel();
        txtCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblBarang = new javax.swing.JTable();
        pnlNav = new javax.swing.JPanel();
        btnFirst = new javax.swing.JButton();
        btnPrev = new javax.swing.JButton();
        btnNext = new javax.swing.JButton();
        btnLast = new javax.swing.JButton();
        lblInfo = new javax.swing.JLabel();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);
        setTitle("Data Inventaris Barang");
        setVisible(true);

        pnlAtas.setLayout(new java.awt.BorderLayout());

        pnlForm.setLayout(new java.awt.GridLayout(3, 4, 8, 6));

        lblKode.setText("Kode Barang");
        pnlForm.add(lblKode);

        txtKode.setColumns(12);
        txtKode.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtKodeActionPerformed(evt);
            }
        });
        pnlForm.add(txtKode);

        lblNama.setText("Nama Barang");
        pnlForm.add(lblNama);

        txtNama.setColumns(16);
        txtNama.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNamaActionPerformed(evt);
            }
        });
        pnlForm.add(txtNama);

        lblKategori.setText("Kategori");
        pnlForm.add(lblKategori);

        pnlForm.add(cmbKategori);

        lblJumlah.setText("Jumlah");
        pnlForm.add(lblJumlah);

        txtJumlah.setColumns(12);
        txtJumlah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtJumlahActionPerformed(evt);
            }
        });
        pnlForm.add(txtJumlah);

        lblHarga.setText("Harga (Rp)");
        pnlForm.add(lblHarga);

        txtHarga.setColumns(16);
        txtHarga.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtHargaActionPerformed(evt);
            }
        });
        pnlForm.add(txtHarga);

        lblTanggal.setText("Tgl Masuk (yyyy-MM-dd)");
        pnlForm.add(lblTanggal);

        txtTanggal.setColumns(12);
        txtTanggal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTanggalActionPerformed(evt);
            }
        });
        pnlForm.add(txtTanggal);
        pnlAtas.add(pnlForm, java.awt.BorderLayout.CENTER);


        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });
        pnlTombol.add(btnSimpan);

        btnUbah.setText("Ubah");
        btnUbah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUbahActionPerformed(evt);
            }
        });
        pnlTombol.add(btnUbah);

        btnHapus.setText("Hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });
        pnlTombol.add(btnHapus);

        btnReset.setText("Reset");
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetActionPerformed(evt);
            }
        });
        pnlTombol.add(btnReset);

        btnCetak.setText("Cetak Laporan");
        btnCetak.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCetakActionPerformed(evt);
            }
        });
        pnlTombol.add(btnCetak);
        pnlAtas.add(pnlTombol, java.awt.BorderLayout.SOUTH);
        getContentPane().add(pnlAtas, java.awt.BorderLayout.NORTH);

        pnlTengah.setLayout(new java.awt.BorderLayout());


        lblCari.setText("Cari (kode/nama/kategori):");
        pnlCari.add(lblCari);

        txtCari.setColumns(20);
        txtCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCariActionPerformed(evt);
            }
        });
        pnlCari.add(txtCari);

        btnCari.setText("Cari");
        btnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });
        pnlCari.add(btnCari);
        pnlTengah.add(pnlCari, java.awt.BorderLayout.NORTH);


        tblBarang.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblBarangMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblBarang);
        pnlTengah.add(jScrollPane1, java.awt.BorderLayout.CENTER);
        getContentPane().add(pnlTengah, java.awt.BorderLayout.CENTER);


        btnFirst.setText("<<");
        btnFirst.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFirstActionPerformed(evt);
            }
        });
        pnlNav.add(btnFirst);

        btnPrev.setText("<");
        btnPrev.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPrevActionPerformed(evt);
            }
        });
        pnlNav.add(btnPrev);

        btnNext.setText(">");
        btnNext.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNextActionPerformed(evt);
            }
        });
        pnlNav.add(btnNext);

        btnLast.setText(">>");
        btnLast.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLastActionPerformed(evt);
            }
        });
        pnlNav.add(btnLast);

        lblInfo.setText("0 data");
        pnlNav.add(lblInfo);
        getContentPane().add(pnlNav, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtKodeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtKodeActionPerformed
        txtNama.requestFocus();
    }//GEN-LAST:event_txtKodeActionPerformed

    private void txtNamaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNamaActionPerformed
        cmbKategori.requestFocus();
    }//GEN-LAST:event_txtNamaActionPerformed

    private void txtJumlahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtJumlahActionPerformed
        txtHarga.requestFocus();
    }//GEN-LAST:event_txtJumlahActionPerformed

    private void txtHargaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtHargaActionPerformed
        txtTanggal.requestFocus();
    }//GEN-LAST:event_txtHargaActionPerformed

    private void txtTanggalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTanggalActionPerformed
        btnSimpan.requestFocus();
    }//GEN-LAST:event_txtTanggalActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        // ===== CREATE =====
        if (!validasi()) return;
        String sql = "INSERT INTO barang VALUES (?,?,?,?,?,?)";
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, txtKode.getText().trim());
            ps.setString(2, txtNama.getText().trim());
            ps.setString(3, cmbKategori.getSelectedItem().toString());
            ps.setInt(4, jumlahVal);
            ps.setBigDecimal(5, hargaVal);
            ps.setDate(6, java.sql.Date.valueOf(tglVal));
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Data berhasil disimpan.");
            resetForm();
            loadTable("");
        } catch (SQLIntegrityConstraintViolationException e) {
            error("Kode barang sudah dipakai. Gunakan kode lain.");
        } catch (SQLException e) {
            error("Gagal menyimpan data: " + e.getMessage());
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
        // ===== UPDATE (kode barang dikunci) =====
        if (txtKode.isEditable()) {
            error("Klik salah satu baris di tabel dulu untuk memilih data.");
            return;
        }
        if (!validasi()) return;
        String sql = "UPDATE barang SET nama_barang=?, kategori=?, jumlah=?, harga=?, "
                   + "tanggal_masuk=? WHERE kode_barang=?";
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, txtNama.getText().trim());
            ps.setString(2, cmbKategori.getSelectedItem().toString());
            ps.setInt(3, jumlahVal);
            ps.setBigDecimal(4, hargaVal);
            ps.setDate(5, java.sql.Date.valueOf(tglVal));
            ps.setString(6, txtKode.getText().trim());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Data berhasil diubah.");
            resetForm();
            loadTable("");
        } catch (SQLException e) {
            error("Gagal mengubah data: " + e.getMessage());
        }
    }//GEN-LAST:event_btnUbahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        // ===== DELETE (dengan konfirmasi YES_NO_OPTION) =====
        if (txtKode.isEditable()) {
            error("Klik salah satu baris di tabel dulu untuk memilih data.");
            return;
        }
        int pilih = JOptionPane.showConfirmDialog(this,
                "Yakin hapus barang " + txtKode.getText() + "?",
                "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (pilih != JOptionPane.YES_OPTION) return;

        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM barang WHERE kode_barang=?")) {
            ps.setString(1, txtKode.getText().trim());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Data berhasil dihapus.");
            resetForm();
            loadTable("");
        } catch (SQLException e) {
            error("Gagal menghapus data: " + e.getMessage());
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        resetForm(); // kosongkan form + kembali ke mode input baru
    }//GEN-LAST:event_btnResetActionPerformed

    private void btnCetakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCetakActionPerformed
        LaporanHelper.tampilkan(this); // JasperReports
    }//GEN-LAST:event_btnCetakActionPerformed

    private void txtCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCariActionPerformed
        btnCariActionPerformed(evt); // Enter di kolom cari = klik Cari
    }//GEN-LAST:event_txtCariActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        // ===== SEARCH =====
        loadTable(txtCari.getText().trim());
        if (model.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Data tidak ditemukan.");
        }
    }//GEN-LAST:event_btnCariActionPerformed

    private void tblBarangMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblBarangMouseClicked
        isiFormDariTabel(); // klik baris -> data masuk ke form
    }//GEN-LAST:event_tblBarangMouseClicked

    private void btnFirstActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFirstActionPerformed
        pindah("first");
    }//GEN-LAST:event_btnFirstActionPerformed

    private void btnPrevActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrevActionPerformed
        pindah("prev");
    }//GEN-LAST:event_btnPrevActionPerformed

    private void btnNextActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNextActionPerformed
        pindah("next");
    }//GEN-LAST:event_btnNextActionPerformed

    private void btnLastActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLastActionPerformed
        pindah("last");
    }//GEN-LAST:event_btnLastActionPerformed

    // ================= READ =================
    private void loadTable(String keyword) {
        model.setRowCount(0);
        String sql = "SELECT * FROM barang WHERE kode_barang LIKE ? OR nama_barang LIKE ? "
                   + "OR kategori LIKE ? ORDER BY kode_barang";
        try (Connection c = Koneksi.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            String k = "%" + keyword + "%";
            ps.setString(1, k);
            ps.setString(2, k);
            ps.setString(3, k);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    model.addRow(new Object[]{
                        rs.getString("kode_barang"),
                        rs.getString("nama_barang"),
                        rs.getString("kategori"),
                        rs.getInt("jumlah"),
                        rs.getBigDecimal("harga").toPlainString(),
                        rs.getString("tanggal_masuk")
                    });
                }
            }
        } catch (SQLException e) {
            error("Gagal mengambil data: " + e.getMessage());
        }
        lblInfo.setText(model.getRowCount() + " data");
        updateNav();
    }

    // ================= RESET & MODE =================
    private void resetForm() {
        txtKode.setText("");
        txtNama.setText("");
        txtJumlah.setText("");
        txtHarga.setText("");
        txtTanggal.setText(LocalDate.now().toString());
        cmbKategori.setSelectedIndex(0);
        tblBarang.clearSelection();
        setMode(false);
        updateNav();
        txtKode.requestFocus();
    }

    /** edit=true: data terpilih (kode dikunci). edit=false: mode input baru. */
    private void setMode(boolean edit) {
        txtKode.setEditable(!edit);
        btnSimpan.setEnabled(!edit);
        btnUbah.setEnabled(edit);
        btnHapus.setEnabled(edit);
    }

    private void isiFormDariTabel() {
        int r = tblBarang.getSelectedRow();
        updateNav();
        if (r < 0) return;
        txtKode.setText(model.getValueAt(r, 0).toString());
        txtNama.setText(model.getValueAt(r, 1).toString());
        cmbKategori.setSelectedItem(model.getValueAt(r, 2).toString());
        txtJumlah.setText(model.getValueAt(r, 3).toString());
        txtHarga.setText(model.getValueAt(r, 4).toString());
        txtTanggal.setText(model.getValueAt(r, 5).toString());
        setMode(true);
    }

    // ================= VALIDASI =================
    private boolean validasi() {
        String kode = txtKode.getText().trim();
        String nama = txtNama.getText().trim();
        String jml = txtJumlah.getText().trim();
        String hrg = txtHarga.getText().trim();
        String tgl = txtTanggal.getText().trim();

        if (kode.isEmpty() || nama.isEmpty() || jml.isEmpty() || hrg.isEmpty() || tgl.isEmpty()) {
            error("Semua field wajib diisi!");
            return false;
        }
        if (kode.length() > 10) {
            error("Kode barang maksimal 10 karakter.");
            return false;
        }
        try {
            jumlahVal = Integer.parseInt(jml);
            if (jumlahVal < 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            error("Jumlah harus berupa bilangan bulat (0 atau lebih).");
            txtJumlah.requestFocus();
            return false;
        }
        try {
            hargaVal = new BigDecimal(hrg);
            if (hargaVal.signum() < 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            error("Harga harus berupa angka (contoh: 7500000).");
            txtHarga.requestFocus();
            return false;
        }
        try {
            tglVal = LocalDate.parse(tgl);
        } catch (DateTimeParseException e) {
            error("Format tanggal harus yyyy-MM-dd, contoh: 2026-12-01.");
            txtTanggal.requestFocus();
            return false;
        }
        return true;
    }

    // ================= NAVIGASI =================
    private void pindah(String arah) {
        int n = tblBarang.getRowCount();
        if (n == 0) return;
        int r = tblBarang.getSelectedRow();
        switch (arah) {
            case "first": r = 0; break;
            case "last":  r = n - 1; break;
            case "prev":  r = (r <= 0) ? 0 : r - 1; break;
            case "next":  r = (r < 0) ? 0 : Math.min(r + 1, n - 1); break;
        }
        tblBarang.setRowSelectionInterval(r, r);
        tblBarang.scrollRectToVisible(tblBarang.getCellRect(r, 0, true));
        isiFormDariTabel();
    }

    private void updateNav() {
        int n = tblBarang.getRowCount();
        int r = tblBarang.getSelectedRow();
        btnFirst.setEnabled(n > 0 && r != 0);
        btnPrev.setEnabled(n > 0 && r > 0);
        btnNext.setEnabled(n > 0 && r < n - 1);
        btnLast.setEnabled(n > 0 && r != n - 1);
    }

    private void error(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Peringatan", JOptionPane.WARNING_MESSAGE);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnCetak;
    private javax.swing.JButton btnFirst;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnLast;
    private javax.swing.JButton btnNext;
    private javax.swing.JButton btnPrev;
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnUbah;
    private javax.swing.JComboBox<String> cmbKategori;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCari;
    private javax.swing.JLabel lblHarga;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JLabel lblJumlah;
    private javax.swing.JLabel lblKategori;
    private javax.swing.JLabel lblKode;
    private javax.swing.JLabel lblNama;
    private javax.swing.JLabel lblTanggal;
    private javax.swing.JPanel pnlAtas;
    private javax.swing.JPanel pnlCari;
    private javax.swing.JPanel pnlForm;
    private javax.swing.JPanel pnlNav;
    private javax.swing.JPanel pnlTengah;
    private javax.swing.JPanel pnlTombol;
    private javax.swing.JTable tblBarang;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtHarga;
    private javax.swing.JTextField txtJumlah;
    private javax.swing.JTextField txtKode;
    private javax.swing.JTextField txtNama;
    private javax.swing.JTextField txtTanggal;
    // End of variables declaration//GEN-END:variables
}
