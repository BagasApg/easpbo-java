package rentalapp;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * TransaksiPanel
 */
public class TransaksiPanel extends JPanel {

    private DefaultTableModel tableModel;
    private JTable table;

    public TransaksiPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel title = new JLabel("Riwayat Transaksi");
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        add(title, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(new Object[]{
                "Barang", "Penyewa", "Tgl. Mulai", "Tgl. Kembali", "Total Biaya", "Status"
        }, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        refreshData();
    }

    public void refreshData() {
        tableModel.setRowCount(0);
        for (Peminjaman p : DataStore.getDaftarPeminjaman()) {
            if (p.isSudahKembali()) {
                tableModel.addRow(new Object[]{
                        p.getBarang().getNamaBarang(),
                        p.getPenyewa().getNama(),
                        p.getTglMulaiStr(),
                        p.getTglKembaliStr(),
                        String.format("Rp%,.0f", p.getTotalBiaya()),
                        "Selesai"
                });
            }
        }
    }
}
