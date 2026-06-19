package rentalapp;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;

/**
 * PeminjamanPanel
 */
public class PeminjamanPanel extends JPanel {

    private DefaultTableModel tableModel;
    private JTable table;

    private JComboBox<Barang> cmbBarang;
    private JLabel lblHarga;
    private JComboBox<Penyewa> cmbPenyewa;
    private JComboBox<Karyawan> cmbKaryawan;
    private JSpinner spinnerMulai;
    private JSpinner spinnerKembali;

    public PeminjamanPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel title = new JLabel("Daftar Peminjaman");
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        add(title, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(new Object[]{
                "Barang", "Penyewa", "Karyawan", "Tgl. Mulai", "Tgl. Kembali", "Tenggat"
        }, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        add(buildFormPanel(), BorderLayout.EAST);

        refreshData();
    }

    private JPanel buildFormPanel() {
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(0, 1, 5, 5));
        formPanel.setPreferredSize(new Dimension(280, 0));
        formPanel.setBorder(BorderFactory.createTitledBorder("Tambah Peminjaman"));

        formPanel.add(new JLabel("Barang"));
        cmbBarang = new JComboBox<>();
        cmbBarang.addActionListener(e -> updateHargaLabel());
        formPanel.add(cmbBarang);

        lblHarga = new JLabel("Harga: -");
        formPanel.add(lblHarga);

        formPanel.add(new JLabel("Penyewa"));
        cmbPenyewa = new JComboBox<>();
        formPanel.add(cmbPenyewa);

        formPanel.add(new JLabel("Karyawan"));
        cmbKaryawan = new JComboBox<>();
        formPanel.add(cmbKaryawan);

        formPanel.add(new JLabel("Tanggal Mulai"));
        spinnerMulai = new JSpinner(new SpinnerDateModel());
        spinnerMulai.setEditor(new JSpinner.DateEditor(spinnerMulai, "dd/MM/yyyy"));
        formPanel.add(spinnerMulai);

        formPanel.add(new JLabel("Tanggal Kembali"));
        spinnerKembali = new JSpinner(new SpinnerDateModel());
        spinnerKembali.setEditor(new JSpinner.DateEditor(spinnerKembali, "dd/MM/yyyy"));
        formPanel.add(spinnerKembali);

        JButton btnTambah = new JButton("Tambah Peminjaman");
        btnTambah.addActionListener(e -> tambahPeminjaman());
        formPanel.add(btnTambah);

        JButton btnKembalikan = new JButton("Kembalikan");
        btnKembalikan.addActionListener(e -> kembalikanPeminjaman());
        formPanel.add(btnKembalikan);

        return formPanel;
    }

    private void updateHargaLabel() {
        Barang selected = (Barang) cmbBarang.getSelectedItem();
        if (selected != null) {
            lblHarga.setText(String.format("Harga: Rp%,.0f/hari", selected.getHargaPerHari()));
        } else {
            lblHarga.setText("Harga: -");
        }
    }

    private void tambahPeminjaman() {
        Barang barang = (Barang) cmbBarang.getSelectedItem();
        Penyewa penyewa = (Penyewa) cmbPenyewa.getSelectedItem();
        Karyawan karyawan = (Karyawan) cmbKaryawan.getSelectedItem();

        if (barang == null || penyewa == null || karyawan == null) {
            JOptionPane.showMessageDialog(this, "Data Barang/Penyewa/Karyawan belum tersedia!",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!"Tersedia".equals(barang.getStatus())) {
            JOptionPane.showMessageDialog(this, "Barang sedang dipinjam, pilih barang lain!",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        LocalDate tglMulai = toLocalDate((java.util.Date) spinnerMulai.getValue());
        LocalDate tglKembali = toLocalDate((java.util.Date) spinnerKembali.getValue());

        if (tglKembali.isBefore(tglMulai)) {
            JOptionPane.showMessageDialog(this, "Tanggal kembali tidak boleh sebelum tanggal mulai!",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Peminjaman peminjaman = new Peminjaman(barang, penyewa, karyawan, tglMulai, tglKembali);
        DataStore.tambahPeminjaman(peminjaman);

        refreshData();
        JOptionPane.showMessageDialog(this, "Peminjaman berhasil ditambahkan!");
    }

    private void kembalikanPeminjaman() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih baris peminjaman yang ingin dikembalikan!",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Peminjaman peminjaman = DataStore.getDaftarPeminjaman().get(row);
        if (peminjaman.isSudahKembali()) {
            JOptionPane.showMessageDialog(this, "Peminjaman ini sudah dikembalikan sebelumnya.",
                    "Informasi", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        DataStore.kembalikanPeminjaman(peminjaman);
        refreshData();
        JOptionPane.showMessageDialog(this, "Barang berhasil dikembalikan!\nTotal biaya: Rp"
                + String.format("%,.0f", peminjaman.getTotalBiaya()));
    }

    private LocalDate toLocalDate(java.util.Date date) {
        return date.toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate();
    }

    public void refreshData() {
        // Refresh combo box
        cmbBarang.removeAllItems();
        for (Barang b : DataStore.getDaftarBarang()) {
            if ("Tersedia".equals(b.getStatus())) {
                cmbBarang.addItem(b);
            }
        }
        updateHargaLabel();

        cmbPenyewa.removeAllItems();
        for (Penyewa p : DataStore.getDaftarPenyewa()) {
            cmbPenyewa.addItem(p);
        }

        cmbKaryawan.removeAllItems();
        for (Karyawan k : DataStore.getDaftarKaryawan()) {
            cmbKaryawan.addItem(k);
        }

        // Refresh table
        tableModel.setRowCount(0);
        for (Peminjaman p : DataStore.getDaftarPeminjaman()) {
            tableModel.addRow(new Object[]{
                    p.getBarang().getNamaBarang(),
                    p.getPenyewa().getNama(),
                    p.getKaryawan().getNama(),
                    p.getTglMulaiStr(),
                    p.getTglKembaliStr(),
                    p.getStatusTenggat()
            });
        }
    }
}
