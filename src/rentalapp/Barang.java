package rentalapp;

/**
 * Class Barang
 */
public class Barang {
    private String namaBarang;
    private double hargaPerHari;
    private String status; // "Tersedia" atau "Dipinjam"

    public Barang(String namaBarang, double hargaPerHari, String status) {
        this.namaBarang = namaBarang;
        this.hargaPerHari = hargaPerHari;
        this.status = status;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public void setNamaBarang(String namaBarang) {
        this.namaBarang = namaBarang;
    }

    public double getHargaPerHari() {
        return hargaPerHari;
    }

    public void setHargaPerHari(double hargaPerHari) {
        this.hargaPerHari = hargaPerHari;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        // Digunakan agar tampil rapi di JComboBox
        return namaBarang;
    }
}
