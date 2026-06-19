package rentalapp;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * BarangPanel
 */
public class BarangPanel extends JPanel {

    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField txtNama;
    private JTextField txtHarga;

    public BarangPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel title = new JLabel("Daftar Barang");
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        add(title, BorderLayout.NORTH);

        // Tabel daftar barang
        tableModel = new DefaultTableModel(new Object[]{"Nama Barang", "Harga/Hari", "Status"}, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Form tambah data di sisi kanan
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(0, 1, 5, 5));
        formPanel.setPreferredSize(new Dimension(250, 0));
        formPanel.setBorder(BorderFactory.createTitledBorder("Tambah Data Barang"));

        formPanel.add(new JLabel("Nama Barang"));
        txtNama = new JTextField();
        formPanel.add(txtNama);

        formPanel.add(new JLabel("Harga per Hari"));
        txtHarga = new JTextField();
        formPanel.add(txtHarga);

        JButton btnTambah = new JButton("Tambah Data Barang");
        btnTambah.addActionListener(e -> tambahBarang());
        formPanel.add(btnTambah);

        add(formPanel, BorderLayout.EAST);

        refreshData();
    }

    private void tambahBarang() {
        String nama = txtNama.getText().trim();
        String hargaStr = txtHarga.getText().trim();

        if (nama.isEmpty() || hargaStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama dan Harga wajib diisi!",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            double harga = Double.parseDouble(hargaStr);
            DataStore.tambahBarang(new Barang(nama, harga, "Tersedia"));
            txtNama.setText("");
            txtHarga.setText("");
            refreshData();
            JOptionPane.showMessageDialog(this, "Data barang berhasil ditambahkan!");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Harga harus berupa angka!",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void refreshData() {
        tableModel.setRowCount(0);
        for (Barang b : DataStore.getDaftarBarang()) {
            tableModel.addRow(new Object[]{
                    b.getNamaBarang(),
                    String.format("Rp%,.0f", b.getHargaPerHari()),
                    b.getStatus()
            });
        }
    }
}
