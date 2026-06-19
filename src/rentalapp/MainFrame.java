package rentalapp;

import javax.swing.*;
import java.awt.*;

/**
 * MainFrame
 */
public class MainFrame extends JFrame {

    private JTabbedPane tabbedPane;
    private DashboardPanel dashboardPanel;
    private BarangPanel barangPanel;
    private PenyewaPanel penyewaPanel;
    private KaryawanPanel karyawanPanel;
    private PeminjamanPanel peminjamanPanel;
    private TransaksiPanel transaksiPanel;

    public MainFrame() {
        setTitle("Aplikasi Penyewaan Alat - Modul Java (NetBeans)");
        setSize(950, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        tabbedPane = new JTabbedPane();

        dashboardPanel = new DashboardPanel();
        barangPanel = new BarangPanel();
        penyewaPanel = new PenyewaPanel();
        karyawanPanel = new KaryawanPanel();
        peminjamanPanel = new PeminjamanPanel();
        transaksiPanel = new TransaksiPanel();

        tabbedPane.addTab("Dashboard", dashboardPanel);
        tabbedPane.addTab("Barang", barangPanel);
        tabbedPane.addTab("Penyewa", penyewaPanel);
        tabbedPane.addTab("Karyawan", karyawanPanel);
        tabbedPane.addTab("Peminjaman", peminjamanPanel);
        tabbedPane.addTab("Transaksi", transaksiPanel);

        // Refresh data setiap kali pindah tab, agar data antar-modul selalu sinkron
        tabbedPane.addChangeListener(e -> refreshAll());

        add(tabbedPane);
    }

    private void refreshAll() {
        dashboardPanel.refreshData();
        barangPanel.refreshData();
        penyewaPanel.refreshData();
        karyawanPanel.refreshData();
        peminjamanPanel.refreshData();
        transaksiPanel.refreshData();
    }

    public static void main(String[] args) {
        // Menjalankan GUI pada Event Dispatch Thread (sesuai standar Swing)
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
