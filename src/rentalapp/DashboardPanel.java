package rentalapp;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * DashboardPanel
 */
public class DashboardPanel extends JPanel {

    private JLabel lblTotalBarang;
    private JLabel lblSedangDipinjam;
    private JLabel lblTotalTransaksi;
    private DefaultTableModel tableModel;
    private JTable table;

    public DashboardPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel title = new JLabel("Dashboard");
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        add(title, BorderLayout.NORTH);

        JPanel statsPanel = new JPanel(new GridLayout(1, 3, 10, 10));
        statsPanel.setBorder(BorderFactory.createEmptyBorder(40, 0, 10, 0));

        lblTotalBarang = createStatLabel();
        lblSedangDipinjam = createStatLabel();
        lblTotalTransaksi = createStatLabel();

        statsPanel.add(buildStatBox("Total Barang", lblTotalBarang));
        statsPanel.add(buildStatBox("Sedang Dipinjam", lblSedangDipinjam));
        statsPanel.add(buildStatBox("Total Transaksi", lblTotalTransaksi));

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.add(statsPanel, BorderLayout.NORTH);

        JLabel lblTabel = new JLabel("Peminjaman Terdekat");
        lblTabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 5, 0));
        centerPanel.add(lblTabel, BorderLayout.CENTER);

        tableModel = new DefaultTableModel(new Object[]{"Barang", "Penyewa", "Tenggat"}, 0);
        table = new JTable(tableModel);

        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.add(lblTabel, BorderLayout.NORTH);
        tablePanel.add(new JScrollPane(table), BorderLayout.CENTER);

        centerPanel.removeAll();
        centerPanel.add(statsPanel, BorderLayout.NORTH);
        centerPanel.add(tablePanel, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        refreshData();
    }

    private JLabel createStatLabel() {
        JLabel label = new JLabel("0", SwingConstants.CENTER);
        label.setFont(new Font("SansSerif", Font.BOLD, 24));
        return label;
    }

    private JPanel buildStatBox(String title, JLabel valueLabel) {
        JPanel box = new JPanel(new BorderLayout());
        box.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        box.add(titleLabel, BorderLayout.NORTH);
        box.add(valueLabel, BorderLayout.CENTER);
        return box;
    }

    public void refreshData() {
        lblTotalBarang.setText(String.valueOf(DataStore.getTotalBarang()));
        lblSedangDipinjam.setText(String.valueOf(DataStore.getSedangDipinjam()));
        lblTotalTransaksi.setText(String.valueOf(DataStore.getTotalTransaksi()));

        tableModel.setRowCount(0);
        for (Peminjaman p : DataStore.getDaftarPeminjaman()) {
            if (!p.isSudahKembali()) {
                tableModel.addRow(new Object[]{
                        p.getBarang().getNamaBarang(),
                        p.getPenyewa().getNama(),
                        p.getStatusTenggat()
                });
            }
        }
    }
}
