package rentalapp;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 * DataStore
 */
public class DataStore {

    private static ArrayList<Barang> daftarBarang = new ArrayList<>();
    private static ArrayList<Penyewa> daftarPenyewa = new ArrayList<>();
    private static ArrayList<Karyawan> daftarKaryawan = new ArrayList<>();
    private static ArrayList<Peminjaman> daftarPeminjaman = new ArrayList<>();

    // Inisialisasi data contoh saat aplikasi pertama dijalankan
    static {
        // Data Karyawan
        daftarKaryawan.add(new Karyawan("Andi Firmansyah", "081111111111"));
        daftarKaryawan.add(new Karyawan("Rina Kusuma", "082222222222"));

        // Data Penyewa
        daftarPenyewa.add(new Penyewa("Budi Santoso", "081234567890"));
        daftarPenyewa.add(new Penyewa("Sari Dewi", "089876543210"));

        // Data Barang
        daftarBarang.add(new Barang("Kamera Lumix G7", 150000, "Tersedia"));
        daftarBarang.add(new Barang("Lighting Godox SL100D", 75000, "Tersedia"));
        daftarBarang.add(new Barang("Tripod Manfrotto", 50000, "Tersedia"));
    }

    // ===== Barang =====
    public static ArrayList<Barang> getDaftarBarang() {
        return daftarBarang;
    }

    public static void tambahBarang(Barang b) {
        daftarBarang.add(b);
    }

    // ===== Penyewa =====
    public static ArrayList<Penyewa> getDaftarPenyewa() {
        return daftarPenyewa;
    }

    public static void tambahPenyewa(Penyewa p) {
        daftarPenyewa.add(p);
    }

    // ===== Karyawan =====
    public static ArrayList<Karyawan> getDaftarKaryawan() {
        return daftarKaryawan;
    }

    public static void tambahKaryawan(Karyawan k) {
        daftarKaryawan.add(k);
    }

    // ===== Peminjaman =====
    public static ArrayList<Peminjaman> getDaftarPeminjaman() {
        return daftarPeminjaman;
    }

    public static void tambahPeminjaman(Peminjaman p) {
        daftarPeminjaman.add(p);
        p.getBarang().setStatus("Dipinjam");
    }

    /**
     * Mengembalikan barang yang dipinjam (mengubah status menjadi tersedia
     * dan menandai peminjaman selesai).
     */
    public static void kembalikanPeminjaman(Peminjaman p) {
        p.setSudahKembali(true);
        p.getBarang().setStatus("Tersedia");
    }

    public static int getTotalBarang() {
        return daftarBarang.size();
    }

    public static int getSedangDipinjam() {
        int jumlah = 0;
        for (Peminjaman p : daftarPeminjaman) {
            if (!p.isSudahKembali()) {
                jumlah++;
            }
        }
        return jumlah;
    }

    public static int getTotalTransaksi() {
        int jumlah = 0;
        for (Peminjaman p : daftarPeminjaman) {
            if (p.isSudahKembali()) {
                jumlah++;
            }
        }
        return jumlah;
    }
}
