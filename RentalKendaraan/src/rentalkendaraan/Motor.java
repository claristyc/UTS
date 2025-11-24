package rentalkendaraan;

public class Motor extends Kendaraan {

    // --- Atribut khusus Motor ---
    private String jenisMotor;      // Sport, Matic, Trail, Maxi
    private int kapasitasMesin;     // dalam cc (contoh: 150)
    private String transmisi;       // Matic / Manual
    
    // --- Constructor berparameter ---
    public Motor(String kodeKendaraan, String merk, int tahun, double tarifPerHari,
                 String jenisMotor, int kapasitasMesin, String transmisi) {

        super(kodeKendaraan, merk, tahun, tarifPerHari);
        this.jenisMotor = jenisMotor;
        this.kapasitasMesin = kapasitasMesin;
        this.transmisi = transmisi;
    }

    // --- Getter & Setter ---
    public String getJenisMotor() {
        return jenisMotor;
    }

    public void setJenisMotor(String jenisMotor) {
        this.jenisMotor = jenisMotor;
    }

    public int getKapasitasMesin() {
        return kapasitasMesin;
    }

    public void setKapasitasMesin(int kapasitasMesin) {
        if (kapasitasMesin > 0) {
            this.kapasitasMesin = kapasitasMesin;
        } else {
            System.out.println("Kapasitas mesin tidak valid!");
        }
    }

    public String getTransmisi() {
        return transmisi;
    }

    public void setTransmisi(String transmisi) {
        this.transmisi = transmisi;
    }

    // --- Method tambahan ---
    public void infoMotor() {
        System.out.println("Jenis Motor: " + jenisMotor +
                           ", " + kapasitasMesin + "cc" +
                           ", Transmisi: " + transmisi);
    }

    // Override (opsional tapi bagus biar tampilannya konsisten)
    @Override
    public void tampilInfo() {
        super.tampilInfo();
        System.out.println("Jenis Motor: " + jenisMotor);
        System.out.println("Mesin: " + kapasitasMesin + " cc");
        System.out.println("Transmisi: " + transmisi);
    }
}

