package rentalkendaraan;

public class Penyewaan {
    // ======== Atribut utama ========
    private String kodeSewa;
    private Pelanggan pelanggan;      // COMPOSITION
    private Kendaraan kendaraan;      // COMPOSITION
    private int lamaHari;
    private String metodeSewa;            // lepas kunci / dengan sopir / pick & drop

    // ======== Constructor ========
    public Penyewaan(String kodeSewa, Pelanggan pelanggan, Kendaraan kendaraan,
                     int lamaHari, String metodeSewa) {
        this.kodeSewa = kodeSewa;
        this.pelanggan = pelanggan;
        this.kendaraan = kendaraan;
        this.lamaHari = lamaHari;
        this.metodeSewa = metodeSewa;
    }
    
    public String getKodeSewa() {
        return kodeSewa;
    }
    
    public void setKodeSewa(String kodeSewa) {
        this.kodeSewa = kodeSewa;
    }
    
    public Pelanggan getPelanggan() {
        return pelanggan;
    }
    
    public void setPelanggan(Pelanggan pelanggan) {
        this.pelanggan = pelanggan;
    }
    
    public Kendaraan getKendaraan() {
        return kendaraan;
    }
    
    public void setKendaraan(Kendaraan kendaraan) {
        this.kendaraan = kendaraan;
    }
    
    public int getLamaHari() {
        return lamaHari;
    }
    
    public void setLamaHari(int lamaHari) {
        this.lamaHari = lamaHari;
    }
    
    public String getMetodeSewa() {
        return metodeSewa;
    }
    
    public void setMetodeSewa(String metodeSewa) {
        this.metodeSewa = metodeSewa;
    }

    // ======== Cek umur berdasarkan metode ========
    public boolean validasiUmur() {
        if (metodeSewa.equalsIgnoreCase("Dengan Sopir")) {
            return true; // umur tidak dicek
        } else {
            return pelanggan.dapatMenyewa();
        }
    }

    // ======== Hitung total biaya ========
    public double hitungTotalBiaya() {
        double total = kendaraan.getTarifPerHari() * lamaHari;

        // Tambahan biaya untuk metode tertentu
        if (metodeSewa.equalsIgnoreCase("Dengan Sopir")) {
            total += 150000 * lamaHari; // contoh biaya sopir
        } 
        else if (metodeSewa.equalsIgnoreCase("Pick & Drop")) {
            total += 50000; // biaya sekali jalan
        }

        return total;
    }

    // ======== Tampilkan Info penyewaan ========
    public void tampilInfo() {
        System.out.println("=== DATA PENYEWAAN ===");
        System.out.println("Kode Sewa        : " + kodeSewa);

        System.out.println("\n-- Pelanggan --");
        pelanggan.tampilInfo();

        System.out.println("\n-- Kendaraan --");
        kendaraan.tampilInfo();

        System.out.println("\nMetode Sewa\t: " + metodeSewa);
        System.out.println("Durasi (hari)\t: " + lamaHari);
        System.out.println("Total Biaya\t: Rp " + hitungTotalBiaya());
    }
}

