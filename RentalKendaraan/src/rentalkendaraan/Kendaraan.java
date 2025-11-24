package rentalkendaraan;

// Superclass: Kendaraan
// Menjadi dasar untuk Mobil dan Motor
public class Kendaraan {

    // =======================
    //  Atribut (private)
    // =======================
    private String kode;          // Kode unik kendaraan (misal: K001)
    private String merk;          // Merek kendaraan
    private int tahun;            // Tahun keluaran
    private double tarifPerHari;  // Harga sewa per hari
    private boolean tersedia;     // Status apakah kendaraan sedang tersedia

    // =======================
    //  Constructor berparameter
    // =======================
    public Kendaraan(String kode, String merk, int tahun, double tarifPerHari) {
        this.kode = kode;
        this.merk = merk;
        this.tahun = tahun;
        this.tarifPerHari = tarifPerHari;
        this.tersedia = true;   // Default: kendaraan baru dimasukkan → tersedia
    }

    // =======================
    //        Getter & Setter
    // =======================
    public String getKode() {
        return kode;
    }

    public void setKode(String kode) {
        if (kode != null && !kode.isEmpty()) {
            this.kode = kode;
        }
    }

    public String getMerk() {
        return merk;
    }

    public void setMerk(String merk) {
        if (merk != null && !merk.isEmpty()) {
            this.merk = merk;
        }
    }

    public int getTahun() {
        return tahun;
    }

    public void setTahun(int tahun) {
        if (tahun > 1900) {
            this.tahun = tahun;
        }
    }

    public double getTarifPerHari() {
        return tarifPerHari;
    }

    public void setTarifPerHari(double tarifPerHari) {
        if (tarifPerHari >= 0) {
            this.tarifPerHari = tarifPerHari;
        }
    }

    public boolean isTersedia() {
        return tersedia;
    }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }

    // =======================
    //   Method Tambahan 1:
    //   Menampilkan info kendaraan
    // =======================
    public void tampilInfo() {
        System.out.println("Kode      : " + kode);
        System.out.println("Merk      : " + merk);
        System.out.println("Tahun     : " + tahun);
        System.out.println("Tarif/Hari: Rp " + tarifPerHari);
        System.out.println("Status    : " + (tersedia ? "Tersedia" : "Sedang Disewa"));
    }

    // =======================
    //   Method Tambahan 2:
    //   Menghitung biaya sewa berdasarkan lama hari
    // =======================
    public double hitungBiaya(int hari) {
        return tarifPerHari * hari;
    }
}

