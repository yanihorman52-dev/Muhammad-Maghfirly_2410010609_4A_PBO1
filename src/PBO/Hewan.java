/**
 * Class Hewan (abstract superclass).
 * Induk dari semua jenis hewan yang bisa dititipkan.
 */
public abstract class Hewan {

    // ===== ATRIBUT (private = ENCAPSULATION) =====
    private String namaHewan;
    private String jenisHewan;
    private int umurHewan;
    private double beratBadan;
    private String namaPemilik;
    private int lamaHari;

    // ===== CONSTRUCTOR =====
    public Hewan(String namaHewan, String jenisHewan, int umurHewan,
                 double beratBadan, String namaPemilik, int lamaHari) {
        this.namaHewan = namaHewan;
        this.jenisHewan = jenisHewan;
        this.namaPemilik = namaPemilik;
        this.umurHewan = (umurHewan >= 0) ? umurHewan : 0;
        this.beratBadan = (beratBadan >= 0) ? beratBadan : 0;
        this.lamaHari = (lamaHari > 0) ? lamaHari : 1;
    }

    // ===== ACCESSOR (getter) =====
    public String getNamaHewan() { return namaHewan; }
    public String getJenisHewan() { return jenisHewan; }
    public int getUmurHewan() { return umurHewan; }
    public double getBeratBadan() { return beratBadan; }
    public String getNamaPemilik() { return namaPemilik; }
    public int getLamaHari() { return lamaHari; }

    // ===== MUTATOR (setter) =====
    public void setNamaHewan(String namaHewan) { this.namaHewan = namaHewan; }

    public void setUmurHewan(int umurHewan) {
        if (umurHewan >= 0) this.umurHewan = umurHewan;
    }

    public void setBeratBadan(double beratBadan) {
        if (beratBadan >= 0) this.beratBadan = beratBadan;
    }

    public void setNamaPemilik(String namaPemilik) { this.namaPemilik = namaPemilik; }

    public void setLamaHari(int lamaHari) {
        if (lamaHari > 0) this.lamaHari = lamaHari;
    }

    // method abstrak -> dasar POLYMORPHISM, wajib di-override subclass
    public abstract double biayaPerHari();

    public double totalBiaya() {
        return biayaPerHari() * lamaHari;
    }

    public String infoDasar() {
        return "Nama Hewan   : " + namaHewan + "\n" +
               "Jenis        : " + jenisHewan + "\n" +
               "Umur         : " + umurHewan + " bulan\n" +
               "Berat Badan  : " + beratBadan + " kg\n" +
               "Nama Pemilik : " + namaPemilik + "\n" +
               "Lama Titip   : " + lamaHari + " hari";
    }
}