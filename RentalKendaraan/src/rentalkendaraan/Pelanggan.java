package rentalkendaraan;

public class Pelanggan {
    private String kodePelanggan;
    private String nama;
    private String alamat;
    private String nomorTelepon;
    private int umur;

    // Constructor
    public Pelanggan(String kodePelanggan, String nama, String alamat,
                     String nomorTelepon, int umur) {
        this.kodePelanggan = kodePelanggan;
        this.nama = nama;
        this.alamat = alamat;
        this.nomorTelepon = nomorTelepon;
        this.umur = umur;
    }

    // Getter & Setter
    public String getKodePelanggan() {
        return kodePelanggan;
    }

    public void setKodePelanggan(String kodePelanggan) {
        this.kodePelanggan = kodePelanggan;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getNomorTelepon() {
        return nomorTelepon;
    }

    public void setNomorTelepon(String nomorTelepon) {
        this.nomorTelepon = nomorTelepon;
    }

    public int getUmur() {
        return umur;
    }

    public void setUmur(int umur) {
        this.umur = umur;
    }

    // Method cek apakah pelanggan boleh menyewa
    public boolean dapatMenyewa() {
        return umur >= 17;
    }

    // Method tampil info
    public void tampilInfo() {
        System.out.println("=== Data Pelanggan ===");
        System.out.println("Kode Pelanggan\t: " + kodePelanggan);
        System.out.println("Nama\t\t: " + nama);
        System.out.println("Alamat\t\t: " + alamat);
        System.out.println("Nomor Telepon\t: " + nomorTelepon);
        System.out.println("Umur\t\t: " + umur);

        // Info tambahan apakah boleh sewa
        if (dapatMenyewa()) {
            System.out.println("Status Sewa\t: Bisa menyewa");
        } else {
            System.out.println("Status Sewa\t: TIDAK bisa menyewa (umur kurang)");
        }
    }
}

