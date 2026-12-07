package report;

import java.awt.Component;
import java.io.InputStream;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.view.JasperViewer;
import form.Session;
import koneksi.Koneksi;

public class LaporanHelper {

    public static void tampilkan(Component parent) {
        try (Connection conn = Koneksi.getConnection()) {
            JasperReport laporan;

            // pakai .jasper kalau ada, kalau tidak kompilasi dari .jrxml
            InputStream jasper = LaporanHelper.class.getResourceAsStream("/report/laporan_barang.jasper");
            if (jasper != null) {
                laporan = (JasperReport) JRLoader.loadObject(jasper);
            } else {
                InputStream jrxml = LaporanHelper.class.getResourceAsStream("/report/laporan_barang.jrxml");
                if (jrxml == null) {
                    throw new IllegalStateException("File laporan_barang.jrxml tidak ditemukan di classpath.\n"
                            + "Lakukan Clean and Build, pastikan file ada di package report.");
                }
                laporan = JasperCompileManager.compileReport(jrxml);
            }

            Map<String, Object> param = new HashMap<>();
            param.put("PENCETAK", Session.getUsername());

            JasperPrint print = JasperFillManager.fillReport(laporan, param, conn);

            // false = menutup preview TIDAK menutup aplikasi utama
            JasperViewer viewer = new JasperViewer(print, false);
            viewer.setTitle("Laporan Data Barang");
            viewer.setVisible(true);
        } catch (Exception e) {
            e.printStackTrace(); // detail lengkap muncul di panel Output NetBeans
            JOptionPane.showMessageDialog(parent,
                    "Gagal menampilkan laporan:\n" + e.getMessage(),
                    "Error Report", JOptionPane.ERROR_MESSAGE);
        }
    }
}