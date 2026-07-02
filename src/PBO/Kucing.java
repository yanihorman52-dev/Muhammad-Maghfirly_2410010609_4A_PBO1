/**
 * Class Kucing - subclass dari Hewan (INHERITANCE).
 */
public class Kucing extends Hewan {

    private boolean sudahVaksin;
    private static final double TARIF_DASAR = 25000;

    public Kucing(String namaHewan, int umurHewan, double beratBadan,
                  String namaPemilik, int lamaHari, boolean sudahVaksin) {
        super(namaHewan, "Kucing", umurHewan, beratBadan, namaPemilik, lamaHari);
        this.sudahVaksin = sudahVaksin;
    }

    // OVERRIDING -> POLYMORPHISM
    @Override
    public double biayaPerHari() {
        double tarif = TARIF_DASAR;
        if (!sudahVaksin) tarif += 10000;
        return tarif;
    }

    @Override
    public String infoDasar() {
        return super.infoDasar() + "\n" +
               "Status Vaksin: " + (sudahVaksin ? "Sudah vaksin" : "Belum vaksin");
    }
}