package rentalapp;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * KaryawanPanel
 */
public class KaryawanPanel extends JPanel {

    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField txtNama;
    private JTextField txtTelp;

    public KaryawanPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel title = new JLabel("Daftar Karyawan");
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        add(title, BorderLayout.NORTH);

        tableModel = new DefaultTableModel(new Object[]{"Nama Karyawan", "Nomor Telp."}, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(0, 1, 5, 5));
        formPanel.setPreferredSize(new Dimension(250, 0));
        formPanel.setBorder(BorderFactory.createTitledBorder("Tambah Data Karyawan"));

        formPanel.add(new JLabel("Nama Karyawan"));
        txtNama = new JTextField();
        formPanel.add(txtNama);

        formPanel.add(new JLabel("Nomor Telp. Karyawan"));
        txtTelp = new JTextField();
        formPanel.add(txtTelp);

        JButton btnTambah = new JButton("Tambah Data Karyawan");
        btnTambah.addActionListener(e -> tambahKaryawan());
        formPanel.add(btnTambah);

        add(formPanel, BorderLayout.EAST);

        refreshData();
    }

    private void tambahKaryawan() {
        String nama = txtNama.getText().trim();
        String telp = txtTelp.getText().trim();

        if (nama.isEmpty() || telp.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama dan Nomor Telp wajib diisi!",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        DataStore.tambahKaryawan(new Karyawan(nama, telp));
        txtNama.setText("");
        txtTelp.setText("");
        refreshData();
        JOptionPane.showMessageDialog(this, "Data karyawan berhasil ditambahkan!");
    }

    public void refreshData() {
        tableModel.setRowCount(0);
        for (Karyawan k : DataStore.getDaftarKaryawan()) {
            tableModel.addRow(new Object[]{k.getNama(), k.getNomorTelp()});
        }
    }
}
