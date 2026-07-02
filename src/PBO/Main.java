import java.util.Scanner;

public class Main {

    private static Scanner input = new Scanner(System.in);

    // ===== ARRAY untuk menyimpan OBJECT hewan =====
    private static final int KAPASITAS = 10;
    private static Hewan[] daftarHewan = new Hewan[KAPASITAS];
    private static int jumlahHewan = 0;

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("   SELAMAT DATANG DI PET CARE - PENITIPAN HEWAN");
        System.out.println("=========================================");

        boolean lanjut = true;

        while (lanjut) {
            tampilkanMenu();
            int pilihan = bacaPilihanMenu();

            switch (pilihan) {
                case 1:
                    tambahDataHewan();
                    break;
                case 2:
                    tampilkanSemua();
                    break;
                case 3:
                    cariDataHewan();
                    break;
                case 4:
                    tampilkanTotalPendapatan();
                    break;
                case 5:
                    lanjut = false;
                    System.out.println("Terima kasih telah menggunakan Pet Care. Sampai jumpa!");
                    break;
                default:
                    System.out.println(">> Pilihan tidak dikenali, silakan pilih menu 1-5.\n");
            }
        }

        input.close();
    }

    private static void tampilkanMenu() {
        System.out.println("\n============ MENU UTAMA ============");
        System.out.println("1. Tambah Data Hewan Titipan");
        System.out.println("2. Lihat Semua Data Hewan");
        System.out.println("3. Cari Data Hewan Berdasarkan Nama");
        System.out.println("4. Lihat Total Pendapatan");
        System.out.println("5. Keluar");
        System.out.println("Sisa kapasitas kandang: " + (KAPASITAS - jumlahHewan) + " dari " + KAPASITAS);
        System.out.print("Masukkan pilihan (1-5): ");
    }

    private static int bacaPilihanMenu() {
        try {
            return Integer.parseInt(input.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println(">> Input harus berupa angka!");
            return -1;
        }
    }

    private static void tambahDataHewan() {
        try {
            System.out.println("\n--- Tambah Data Hewan Titipan ---");

            if (jumlahHewan >= KAPASITAS) {
                throw new IllegalStateException(
                    "Kandang penuh! Kapasitas maksimal " + KAPASITAS + " hewan sudah tercapai.");
            }

            System.out.print("Jenis hewan (kucing/anjing): ");
            String jenis = input.nextLine().trim().toLowerCase();

            System.out.print("Nama hewan: ");
            String namaHewan = input.nextLine().trim();

            System.out.print("Nama pemilik: ");
            String namaPemilik = input.nextLine().trim();

            int umur = bacaAngkaInt("Umur hewan (bulan): ");
            double berat = bacaAngkaDouble("Berat badan (kg): ");
            int lamaHari = bacaAngkaInt("Lama hari dititipkan: ");

            Hewan hewanBaru;

            if (jenis.equals("kucing")) {
                System.out.print("Sudah vaksin? (y/t): ");
                boolean vaksin = input.nextLine().trim().equalsIgnoreCase("y");
                hewanBaru = new Kucing(namaHewan, umur, berat, namaPemilik, lamaHari, vaksin);

            } else if (jenis.equals("anjing")) {
                System.out.print("Ukuran (kecil/sedang/besar): ");
                String ukuran = input.nextLine().trim();
                hewanBaru = new Anjing(namaHewan, umur, berat, namaPemilik, lamaHari, ukuran);

            } else {
                throw new IllegalArgumentException("Jenis hewan '" + jenis + "' tidak dikenali.");
            }

            daftarHewan[jumlahHewan] = hewanBaru;
            jumlahHewan++;

            System.out.println(">> Data hewan '" + namaHewan + "' berhasil ditambahkan!");

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println(">> Gagal menambahkan data: " + e.getMessage());
        }
    }

    private static void tampilkanSemua() {
        if (jumlahHewan == 0) {
            System.out.println("\nBelum ada data hewan yang dititipkan.");
            return;
        }

        for (int i = 0; i < jumlahHewan; i++) {
            Hewan h = daftarHewan[i];
            System.out.println("=========== Data ke-" + (i + 1) + " ===========");
            System.out.println(h.infoDasar());
            System.out.printf("Biaya/Hari   : Rp%,.0f%n", h.biayaPerHari());
            System.out.printf("Total Biaya  : Rp%,.0f%n", h.totalBiaya());
        }
        System.out.println("=====================================");
    }

    private static void cariDataHewan() {
        System.out.print("\nMasukkan nama hewan yang dicari: ");
        String nama = input.nextLine().trim();

        Hewan hasil = null;
        int i = 0;
        while (i < jumlahHewan) {
            if (daftarHewan[i].getNamaHewan().equalsIgnoreCase(nama)) {
                hasil = daftarHewan[i];
                break;
            }
            i++;
        }

        if (hasil != null) {
            System.out.println("\n--- Data Ditemukan ---");
            System.out.println(hasil.infoDasar());
            System.out.printf("Biaya/Hari   : Rp%,.0f%n", hasil.biayaPerHari());
            System.out.printf("Total Biaya  : Rp%,.0f%n", hasil.totalBiaya());
        } else {
            System.out.println(">> Data hewan dengan nama '" + nama + "' tidak ditemukan.");
        }
    }

    private static void tampilkanTotalPendapatan() {
        double total = 0;
        for (int i = 0; i < jumlahHewan; i++) {
            total += daftarHewan[i].totalBiaya();
        }
        System.out.printf("%n>> Total pendapatan dari %d hewan titipan: Rp%,.0f%n", jumlahHewan, total);
    }

    private static int bacaAngkaInt(String label) {
        while (true) {
            try {
                System.out.print(label);
                return Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println(">> Input harus berupa angka bulat, coba lagi.");
            }
        }
    }

    private static double bacaAngkaDouble(String label) {
        while (true) {
            try {
                System.out.print(label);
                return Double.parseDouble(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println(">> Input harus berupa angka, coba lagi.");
            }
        }
    }
}