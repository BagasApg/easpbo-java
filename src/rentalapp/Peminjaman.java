package rentalapp;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 * Class Peminjaman
 */
public class Peminjaman {
    private Barang barang;
    private Penyewa penyewa;
    private Karyawan karyawan;
    private LocalDate tglMulai;
    private LocalDate tglKembali;
    private boolean sudahKembali;

    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Peminjaman(Barang barang, Penyewa penyewa, Karyawan karyawan,
                       LocalDate tglMulai, LocalDate tglKembali) {
        this.barang = barang;
        this.penyewa = penyewa;
        this.karyawan = karyawan;
        this.tglMulai = tglMulai;
        this.tglKembali = tglKembali;
        this.sudahKembali = false;
    }

    public Barang getBarang() {
        return barang;
    }

    public Penyewa getPenyewa() {
        return penyewa;
    }

    public Karyawan getKaryawan() {
        return karyawan;
    }

    public LocalDate getTglMulai() {
        return tglMulai;
    }

    public LocalDate getTglKembali() {
        return tglKembali;
    }

    public boolean isSudahKembali() {
        return sudahKembali;
    }

    public void setSudahKembali(boolean sudahKembali) {
        this.sudahKembali = sudahKembali;
    }

    public String getTglMulaiStr() {
        return tglMulai.format(FORMAT);
    }

    public String getTglKembaliStr() {
        return tglKembali.format(FORMAT);
    }

    /**
     * Menghitung jumlah hari sewa (minimal 1 hari).
     */
    public long getJumlahHari() {
        long hari = ChronoUnit.DAYS.between(tglMulai, tglKembali);
        return hari <= 0 ? 1 : hari;
    }

    /**
     * Menghitung total biaya sewa = jumlah hari x harga per hari.
     */
    public double getTotalBiaya() {
        return getJumlahHari() * barang.getHargaPerHari();
    }

    /**
     * Menghasilkan status tenggat seperti pada tampilan Qt:
     * "Lewat X hari", "Hari ini", "X hari lagi", atau "Selesai" jika sudah dikembalikan.
     */
    public String getStatusTenggat() {
        if (sudahKembali) {
            return "Selesai";
        }
        long selisih = ChronoUnit.DAYS.between(LocalDate.now(), tglKembali);
        if (selisih == 0) {
            return "Hari ini";
        } else if (selisih < 0) {
            return "Lewat " + Math.abs(selisih) + " hari";
        } else {
            return selisih + " hari lagi";
        }
    }
}
