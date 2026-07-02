/**
 * Class Anjing - subclass dari Hewan (INHERITANCE).
 */
public class Anjing extends Hewan {

    private String ukuran; // kecil / sedang / besar

    public Anjing(String namaHewan, int umurHewan, double beratBadan,
                  String namaPemilik, int lamaHari, String ukuran) {
        super(namaHewan, "Anjing", umurHewan, beratBadan, namaPemilik, lamaHari);
        this.ukuran = ukuran;
    }

    // OVERRIDING -> POLYMORPHISM
    @Override
    public double biayaPerHari() {
        double tarif;
        switch (ukuran.toLowerCase()) {
            case "kecil":
                tarif = 30000;
                break;
            case "sedang":
                tarif = 40000;
                break;
            case "besar":
                tarif = 55000;
                break;
            default:
                tarif = 35000;
        }
        return tarif;
    }

    @Override
    public String infoDasar() {
        return super.infoDasar() + "\n" + "Ukuran       : " + ukuran;
    }
}