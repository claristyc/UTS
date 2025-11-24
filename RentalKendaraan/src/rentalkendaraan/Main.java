package rentalkendaraan;

import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    // Scanner hanya 1 agar tidak bentrok
    private Scanner scan = new Scanner(System.in);

    // daftar kendaraan (aggregation)
    private ArrayList<Kendaraan> daftarKendaraan = new ArrayList<>();
    private int jumlahKendaraan = 0;

    // daftar penyewaan
    private ArrayList<Penyewaan> daftarPenyewaan = new ArrayList<>();
    private int jumlahPenyewaan = 0;

    // daftar pelanggan opsional (kalau mau disimpan terpisah)
    // private Pelanggan[] daftarPelanggan = new Pelanggan[50];
    // private int jumlahPelanggan = 0;


    // =====================================================
    //  METHOD MENU UTAMA
    // =====================================================
    public void menuUtama() {
        int pilihan = 0;

        do {
            System.out.println("====================================");
            System.out.println("         RENTAL KENDARAAN");
            System.out.println("====================================");
            System.out.println("1. Tambah Kendaraan");
            System.out.println("2. Tampilkan Kendaraan");
            System.out.println("3. Cari Kendaraan");
            System.out.println("4. Edit Kendaraan");
            System.out.println("5. Cek Status Kendaraan");
            System.out.println("6. Tambah Penyewaan");
            System.out.println("7. Tampilkan Penyewaan");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = scan.nextInt();
            scan.nextLine(); // clear buffer

            switch (pilihan) {
                case 1: tambahKendaraan(); break;
                case 2: tampilkanKendaraan(); break;
                case 3: cariKendaraan();break;
                case 4: ubahKendaraan(); break;
                case 5: cekStatusKendaraan(); break;
                case 6: tambahPenyewaan(); break;
                case 7: tampilkanPenyewaan(); break;
                case 0: System.out.println("Program selesai."); break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 0);
    }


    // ============================================
    //  KERANGKA METHOD-METHOD MENU
    //  (belum diisi, nanti isi pelan2 bareng)
    // ============================================

    private void tambahKendaraan() {
        System.out.println("\n=== Tambah Kendaraan ===");
        System.out.println("1. Mobil");
        System.out.println("2. Motor");
        System.out.print("Pilih jenis kendaraan: ");
        int pilih = scan.nextInt();
        scan.nextLine(); // clear buffer

        // Input data umum kendaraan
        System.out.print("Kode Kendaraan (contoh: K001): ");
        String kode = scan.nextLine();

        System.out.print("Merk: ");
        String merk = scan.nextLine();

        System.out.print("Tahun Keluaran: ");
        int tahun = scan.nextInt();
        scan.nextLine();

        System.out.print("Tarif per Hari: ");
        double tarif = scan.nextDouble();
        scan.nextLine();
        
        System.out.println("Transmisi: ");
        String transmisi = scan.nextLine();

        Kendaraan baru = null; // tempat menampung objek baru

        if (pilih == 1) {
            // =============== INPUT UNTUK MOBIL ===============
            System.out.print("Jenis Mobil (MPV/SUV/Sedan): ");
            String jenisMobil = scan.nextLine();

            System.out.print("Jumlah Kursi: ");
            int jumlahKursi = scan.nextInt();
            scan.nextLine();

            baru = new Mobil(kode, merk, tahun, tarif, jenisMobil, jumlahKursi);
        } else if (pilih == 2) {
            // =============== INPUT UNTUK MOTOR ===============
            System.out.print("Jenis Motor (Matic/Bebek/Sport): ");
            String jenisMotor = scan.nextLine();

            System.out.print("Kapasitas Mesin (cc): ");
            int cc = scan.nextInt();
            scan.nextLine();

            baru = new Motor(kode, merk, tahun, tarif, jenisMotor, cc, transmisi);
        } else {
            System.out.println("Pilihan tidak valid!");
            return;
        }

        // SIMPAN KE ARRAYLIST
        daftarKendaraan.add(baru);

        System.out.println("Kendaraan berhasil ditambahkan!\n");
    }


    private void tampilkanKendaraan() {
    System.out.println("\n=== Daftar Kendaraan ===");

    if (daftarKendaraan.isEmpty()) {
        System.out.println("Belum ada kendaraan yang terdaftar.\n");
        return;
    }

    for (int i = 0; i < daftarKendaraan.size(); i++) {
        System.out.println((i + 1) + ". =============================");
        daftarKendaraan.get(i).tampilInfo();
        System.out.println();
    }
}

    
    private void cariKendaraan() {
        scan.nextLine(); 

        System.out.print("Masukkan kode kendaraan yang ingin dicari: ");
        String kode = scan.nextLine();

        Kendaraan hasil = null;

        // Cari kendaraan berdasarkan kode
        for (Kendaraan k : daftarKendaraan) {
            if (k.getKode().equalsIgnoreCase(kode)) {
                hasil = k;
                break;
            }
        }

        if (hasil == null) {
            System.out.println("❌ Kendaraan dengan kode tersebut tidak ditemukan.");
        } else {
            System.out.println("\n=== Data Kendaraan Ditemukan ===");
            hasil.tampilInfo();
        }
    }

    
    private void ubahKendaraan() {
        scan.nextLine(); // buang newline
        System.out.print("Masukkan kode kendaraan yang ingin diubah: ");
        String kode = scan.nextLine();

        Kendaraan target = null;

        // Cari kendaraan
        for (Kendaraan k : daftarKendaraan) {
            if (k.getKode().equalsIgnoreCase(kode)) {
                target = k;
                break;
            }
        }

        if (target == null) {
            System.out.println("❌ Kendaraan dengan kode tersebut tidak ditemukan.");
            return;
        }

        // Tampilkan info sebelum diubah
        System.out.println("\n=== Data Kendaraan Saat Ini ===");
        target.tampilInfo();

        System.out.println("\nApa yang ingin diubah?");
        System.out.println("1. Merk");
        System.out.println("2. Tahun");
        System.out.println("3. Tarif Per Hari");
        System.out.println("4. Khusus Atribut Subclass (Mobil/Motor)");
        System.out.println("5. Batal");
        System.out.print("Pilih: ");
        int pilihan = scan.nextInt();
        scan.nextLine(); // buang newline

        switch (pilihan) {
            case 1:
                System.out.print("Merk baru: ");
                String merkBaru = scan.nextLine();
                target.setMerk(merkBaru);
                System.out.println("✔ Merk berhasil diubah!");
                break;

            case 2:
                System.out.print("Tahun baru: ");
                int tahunBaru = scan.nextInt();
                target.setTahun(tahunBaru);
                System.out.println("✔ Tahun berhasil diubah!");
                break;

            case 3:
                System.out.print("Tarif baru per hari: ");
                double tarifBaru = scan.nextDouble();
                target.setTarifPerHari(tarifBaru);
                System.out.println("✔ Tarif berhasil diubah!");
                break;

            case 4:
                if (target instanceof Mobil) {
                    ubahMobil((Mobil) target);
                } else if (target instanceof Motor) {
                    ubahMotor((Motor) target);
                } else {
                    System.out.println("Kendaraan ini tidak memiliki atribut khusus.");
                }
                break;

            default:
                System.out.println("Batal mengubah data.");
        }

        System.out.println("\n=== Data Setelah Diubah ===");
        target.tampilInfo();
    }
    
    private void ubahMobil(Mobil mobil) {
        System.out.println("\n=== Ubah Data Mobil ===");
        System.out.println("1. Jenis Mobil");
        System.out.println("2. Jumlah Kursi");
        System.out.print("Pilih: ");
        int p = scan.nextInt();
        scan.nextLine();

        switch (p) {
            case 1:
                System.out.print("Jenis mobil baru: ");
                String jm = scan.nextLine();
                mobil.setJenisMobil(jm);
                System.out.println("✔ Jenis mobil berhasil diubah!");
                break;

            case 2:
                System.out.print("Jumlah kursi baru: ");
                int kursi = scan.nextInt();
                mobil.setJumlahKursi(kursi);
                System.out.println("✔ Jumlah kursi berhasil diubah!");
                break;

            default:
                System.out.println("Pilihan tidak valid.");
        }
    }
    
    private void ubahMotor(Motor motor) {
        System.out.println("\n=== Ubah Data Motor ===");
        System.out.println("1. Jenis Motor");
        System.out.println("2. Transmisi");
        System.out.print("Pilih: ");
        int p = scan.nextInt();
        scan.nextLine();

        switch (p) {
            case 1:
                System.out.print("Jenis motor baru: ");
                String jm = scan.nextLine();
                motor.setJenisMotor(jm);
                System.out.println("✔ Jenis motor berhasil diubah!");
                break;

            case 2:
                System.out.print("Transmisi baru (Manual/Matic): ");
                String tr = scan.nextLine();
                motor.setTransmisi(tr);
                System.out.println("✔ Transmisi berhasil diubah!");
                break;

            default:
                System.out.println("Pilihan tidak valid.");
        }
    }
    
    private void cekStatusKendaraan() {
        scan.nextLine(); // buang newline

        System.out.print("Masukkan kode kendaraan: ");
        String kode = scan.nextLine();

        Kendaraan hasil = null;

        for (Kendaraan k : daftarKendaraan) {
            if (k.getKode().equalsIgnoreCase(kode)) {
                hasil = k;
                break;
            }
        }

        if (hasil == null) {
            System.out.println("❌ Kendaraan tidak ditemukan.");
        } else {
            System.out.println("\n=== Status Kendaraan ===");
            System.out.println("Kode Kendaraan : " + hasil.getKode());
            System.out.println("Merk           : " + hasil.getMerk());
            System.out.println("Status         : " +
                    (hasil.isTersedia() ? "Tersedia" : "Sedang Disewa"));
        }
    }

    private void tambahPenyewaan() {
        System.out.println("\n=== Tambah Penyewaan ===");
        // input pelanggan
        System.out.print("Kode Pelanggan: "); String kodeP = scan.nextLine();
        System.out.print("Nama Pelanggan: "); String nama = scan.nextLine();
        System.out.print("Alamat: "); String alamat = scan.nextLine();
        System.out.print("No. Telepon: "); String telp = scan.nextLine();
        System.out.print("Umur: "); int umur = scan.nextInt(); scan.nextLine();

        // pilih kendaraan dari daftar (pakai ArrayList)
        if (daftarKendaraan.isEmpty()) {
            System.out.println("Belum ada kendaraan di sistem.");
            return;
        }
        System.out.println("Pilih kendaraan (masukkan nomor):");
        for (int i = 0; i < daftarKendaraan.size(); i++) {
            Kendaraan k = daftarKendaraan.get(i);
            System.out.println((i+1) + ". " + k.getKode() + " - " + k.getMerk()
                + (k.isTersedia() ? " (Tersedia)" : " (Sedang Disewa)"));
        }
        int pilih = scan.nextInt(); scan.nextLine();
        if (pilih < 1 || pilih > daftarKendaraan.size()) { System.out.println("Pilihan tidak valid"); return; }
        Kendaraan kendaraanDipilih = daftarKendaraan.get(pilih-1);

        if (!kendaraanDipilih.isTersedia()) {
            System.out.println("Kendaraan sedang disewa, pilih yang lain.");
            return;
        }

        // input durasi & metode
        System.out.print("Lama hari sewa: "); int lama = scan.nextInt(); scan.nextLine();
        System.out.print("Metode (Lepas Kunci / Dengan Sopir / Pick & Drop): ");
        String metode = scan.nextLine();

        // buat objek Pelanggan & Penyewaan
        Pelanggan pelanggan = new Pelanggan(kodeP, nama, alamat, telp, umur);
        String kodeSewa = "S" + (daftarPenyewaan.size() + 1); 
        Penyewaan sewa = new Penyewaan(kodeSewa, pelanggan, kendaraanDipilih, lama, metode);

        // simpan dan tandai kendaraan tidak tersedia
        daftarPenyewaan.add(sewa);
        kendaraanDipilih.setTersedia(false);

        System.out.println("Penyewaan dibuat, kode sewa: " + kodeSewa);
    }

    public void tampilkanPenyewaan() {
        System.out.println("\n===== DAFTAR PENYEWAAN =====");

        if (daftarPenyewaan.isEmpty()) {
            System.out.println("Belum ada data penyewaan.");
            return;
        }

        for (Penyewaan p : daftarPenyewaan) {
            System.out.println("-----------------------------");
            System.out.println("Kode Sewa\t: " + p.getKodeSewa());
            System.out.println("Nama Pelanggan\t: " + p.getPelanggan().getNama());
            System.out.println("Kendaraan\t: " + p.getKendaraan().getMerk() +
                               " (" + p.getKendaraan().getKode() + ")");
            System.out.println("Lama Hari\t: " + p.getLamaHari());
            System.out.println("Metode Sewa\t: " + p.getMetodeSewa());
            System.out.println("Total Harga\t: " + p.hitungTotalBiaya());
            System.out.println("Status Kendaraan: " + 
                               (p.getKendaraan().isTersedia() ? "Tersedia" : "Tidak Tersedia"));
        }
    }

    // =====================================================
    //               MAIN METHOD
    // =====================================================
        public static void main(String[] args) {
            Main app = new Main();
            app.menuUtama();
        }
}

