package rentalapp;

/**
 * Class Penyewa
 */
public class Penyewa {
    private String nama;
    private String nomorTelp;

    public Penyewa(String nama, String nomorTelp) {
        this.nama = nama;
        this.nomorTelp = nomorTelp;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNomorTelp() {
        return nomorTelp;
    }

    public void setNomorTelp(String nomorTelp) {
        this.nomorTelp = nomorTelp;
    }

    @Override
    public String toString() {
        return nama;
    }
}
