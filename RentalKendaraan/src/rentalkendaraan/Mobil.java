package rentalkendaraan;

public class Mobil extends Kendaraan {

    private String jenisMobil;
    private int jumlahKursi;
    private String metodePenyewaan;

    private double tarifSupir = 150000;
    private double tarifPickDrop = 80000;

    public Mobil(String kodeKendaraan, String merk, int tahun, double tarifPerHari,
                 String jenisMobil, int jumlahKursi) {

        super(kodeKendaraan, merk, tahun, tarifPerHari);
        this.jenisMobil = jenisMobil;
        this.jumlahKursi = jumlahKursi;
    }

    public double hitungHargaSewa(int lamaHari) {
        double total = getTarifPerHari() * lamaHari;

        if (metodePenyewaan == null) {
            return total;
        }

        switch (metodePenyewaan.toLowerCase()) {
            case "dengan supir":
                total += tarifSupir * lamaHari;
                break;

            case "pick & drop":
                total += tarifPickDrop;
                break;
        }

        return total;
    }
    
    public String getJenisMobil() {
        return jenisMobil;
    }
    
    public void setJenisMobil(String jenisMobil) {
        this.jenisMobil = jenisMobil;
    }
    
    public int getJumlahKursi() {
        return jumlahKursi;
    }
    
    public void setJumlahKursi(int jumlahKursi) {
        this.jumlahKursi = jumlahKursi;
    }
    
    public String getMetodePenyewaan() {
        return metodePenyewaan;
    }
    
    public void setMetodePenyewaan(String metodePenyewaan) {
        this.metodePenyewaan = metodePenyewaan;
    }
    
    public double getTarifSupir() {
        return tarifSupir;
    }
    
    public double getTarifPickDrop() {
        return tarifPickDrop;
    }
    
    @Override
    public void tampilInfo() {
        super.tampilInfo();
        System.out.println("Jenis Mobil\t: " + jenisMobil);
        System.out.println("Jumlah Kursi\t: " + jumlahKursi);
    }
}

