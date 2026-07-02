# Proyek Akhir Pemrograman Berbasis Objek 1

Proyek ini adalah contoh sederhana aplikasi **sistem penitipan hewan (pet boarding)** menggunakan Java sebagai tugas akhir dari mata kuliah pemrograman berbasis objek 1.

## Deskripsi

Aplikasi ini menerima input berupa data hewan yang dititipkan (jenis, nama, pemilik, umur, berat, lama hari titip, dan kondisi khusus), dan memberikan output berupa informasi detail hewan tersebut beserta perhitungan biaya penitipan sesuai jenis dan kondisinya.

Aplikasi ini mengimplementasikan beberapa konsep penting dalam pemrograman berorientasi objek (OOP) seperti Class, Object, Atribut, Method Constructor, Method Mutator, Method Accessor, Encapsulation, Inheritance, Overriding, Seleksi, Perulangan, IO Sederhana, Array, dan Error Handling.

## Penjelasan Kode

Berikut adalah bagian kode yang relevan dengan konsep OOP yang dijelaskan:

1. **Class** adalah template atau blueprint dari object. Pada kode ini, `Hewan`, `Kucing`, `Anjing`, dan `Main` adalah contoh dari class.

```bash
public abstract class Hewan {
    ...
}

public class Kucing extends Hewan {
    ...
}

public class Anjing extends Hewan {
    ...
}

public class Main {
    ...
}
```

2. **Object** adalah instance dari class. Pada kode ini, `hewanBaru = new Kucing(...)` dan `hewanBaru = new Anjing(...)` adalah contoh pembuatan object.

```bash
hewanBaru = new Kucing(namaHewan, umur, berat, namaPemilik, lamaHari, vaksin);
...
hewanBaru = new Anjing(namaHewan, umur, berat, namaPemilik, lamaHari, ukuran);
```

3. **Atribut** adalah variabel yang ada dalam class. Pada kode ini, `namaHewan`, `jenisHewan`, `umurHewan`, `beratBadan`, `namaPemilik`, dan `lamaHari` adalah contoh atribut.

```bash
private String namaHewan;
private String jenisHewan;
private int umurHewan;
private double beratBadan;
private String namaPemilik;
private int lamaHari;
```

4. **Constructor** adalah method yang pertama kali dijalankan pada saat pembuatan object. Pada kode ini, constructor ada di dalam class `Hewan`, `Kucing`, dan `Anjing`.

```bash
public Hewan(String namaHewan, String jenisHewan, int umurHewan,
             double beratBadan, String namaPemilik, int lamaHari) {
    this.namaHewan = namaHewan;
    this.jenisHewan = jenisHewan;
    this.namaPemilik = namaPemilik;
    this.umurHewan = (umurHewan >= 0) ? umurHewan : 0;
    this.beratBadan = (beratBadan >= 0) ? beratBadan : 0;
    this.lamaHari = (lamaHari > 0) ? lamaHari : 1;
}

public Kucing(String namaHewan, int umurHewan, double beratBadan,
              String namaPemilik, int lamaHari, boolean sudahVaksin) {
    super(namaHewan, "Kucing", umurHewan, beratBadan, namaPemilik, lamaHari);
    this.sudahVaksin = sudahVaksin;
}
```

5. **Mutator** atau setter digunakan untuk mengubah nilai dari suatu atribut. Pada kode ini, `setNamaHewan`, `setUmurHewan`, `setBeratBadan`, `setNamaPemilik`, dan `setLamaHari` adalah contoh method mutator.

```bash
public void setNamaHewan(String namaHewan) { this.namaHewan = namaHewan; }

public void setUmurHewan(int umurHewan) {
    if (umurHewan >= 0) this.umurHewan = umurHewan;
}

public void setBeratBadan(double beratBadan) {
    if (beratBadan >= 0) this.beratBadan = beratBadan;
}
```

6. **Accessor** atau getter digunakan untuk mengambil nilai dari suatu atribut. Pada kode ini, `getNamaHewan`, `getJenisHewan`, `getUmurHewan`, `getBeratBadan`, `getNamaPemilik`, dan `getLamaHari` adalah contoh method accessor.

```bash
public String getNamaHewan() { return namaHewan; }
public String getJenisHewan() { return jenisHewan; }
public int getUmurHewan() { return umurHewan; }
public double getBeratBadan() { return beratBadan; }
```

7. **Encapsulation** adalah konsep menyembunyikan data dengan membuat atribut menjadi private dan hanya bisa diakses melalui method. Pada kode ini, seluruh atribut di class `Hewan` dienkapsulasi dan hanya bisa diakses melalui method getter dan setter.

```bash
private String namaHewan;
private String jenisHewan;
private int umurHewan;
private double beratBadan;
private String namaPemilik;
private int lamaHari;
```

8. **Inheritance** adalah konsep di mana sebuah class bisa mewarisi property dan method dari class lain. Pada kode ini, `Kucing` dan `Anjing` mewarisi `Hewan` dengan sintaks `extends`.

```bash
public class Kucing extends Hewan {
    ...
}

public class Anjing extends Hewan {
    ...
}
```

9. **Polymorphism** adalah konsep di mana sebuah nama dapat digunakan untuk merujuk ke beberapa tipe atau bentuk objek berbeda. Ini memungkinkan metode-metode dengan nama yang sama untuk berperilaku berbeda tergantung pada tipe objek yang mereka manipulasi. Pada kode ini, method abstrak `biayaPerHari()` di `Hewan` di-override secara berbeda oleh `Kucing` dan `Anjing`, sehingga tiap jenis hewan punya cara hitung biaya yang berbeda meski dipanggil dengan nama method yang sama.

```bash
// di class Hewan
public abstract double biayaPerHari();

// di class Kucing
@Override
public double biayaPerHari() {
    double tarif = TARIF_DASAR;
    if (!sudahVaksin) tarif += 10000;
    return tarif;
}

// di class Anjing
@Override
public double biayaPerHari() {
    double tarif;
    switch (ukuran.toLowerCase()) {
        case "kecil": tarif = 30000; break;
        case "sedang": tarif = 40000; break;
        case "besar": tarif = 55000; break;
        default: tarif = 35000;
    }
    return tarif;
}
```

10. **Seleksi** adalah statement kontrol yang digunakan untuk membuat keputusan berdasarkan kondisi. Pada kode ini, digunakan seleksi `if else` dalam method `tambahDataHewan` untuk menentukan jenis hewan yang dibuat, dan seleksi `switch` dalam method `biayaPerHari()` milik `Anjing` untuk menentukan tarif berdasarkan ukuran.

```bash
if (jenis.equals("kucing")) {
    ...
    hewanBaru = new Kucing(namaHewan, umur, berat, namaPemilik, lamaHari, vaksin);
} else if (jenis.equals("anjing")) {
    ...
    hewanBaru = new Anjing(namaHewan, umur, berat, namaPemilik, lamaHari, ukuran);
} else {
    throw new IllegalArgumentException("Jenis hewan '" + jenis + "' tidak dikenali.");
}
```

11. **Perulangan** adalah statement kontrol yang digunakan untuk menjalankan blok kode berulang kali. Pada kode ini, digunakan loop `for` untuk menampilkan semua data dan menjumlahkan total pendapatan, serta loop `while` untuk mencari data hewan dan untuk menu utama.

```bash
for (int i = 0; i < jumlahHewan; i++) {
    Hewan h = daftarHewan[i];
    System.out.println(h.infoDasar());
}

int i = 0;
while (i < jumlahHewan) {
    if (daftarHewan[i].getNamaHewan().equalsIgnoreCase(nama)) {
        hasil = daftarHewan[i];
        break;
    }
    i++;
}
```

12. **Input Output Sederhana** digunakan untuk menerima input dari user dan menampilkan output ke user. Pada kode ini, digunakan class `Scanner` untuk menerima input dan method `System.out.println` / `System.out.printf` untuk menampilkan output.

```bash
Scanner input = new Scanner(System.in);
System.out.print("Nama hewan: ");
String namaHewan = input.nextLine().trim();

System.out.println(h.infoDasar());
System.out.printf("Total Biaya  : Rp%,.0f%n", h.totalBiaya());
```

13. **Array** adalah struktur data yang digunakan untuk menyimpan beberapa nilai dalam satu variabel. Pada kode ini, `Hewan[] daftarHewan = new Hewan[KAPASITAS];` adalah contoh penggunaan array untuk menyimpan seluruh data hewan yang dititipkan.

```bash
private static final int KAPASITAS = 10;
private static Hewan[] daftarHewan = new Hewan[KAPASITAS];
```

14. **Error Handling** digunakan untuk menangani error yang mungkin terjadi saat runtime. Pada kode ini, digunakan `try catch` untuk menangani kapasitas kandang yang penuh, jenis hewan yang tidak dikenali, dan input angka yang tidak valid.

```bash
try {
    if (jumlahHewan >= KAPASITAS) {
        throw new IllegalStateException("Kandang penuh! Kapasitas maksimal " + KAPASITAS + " hewan sudah tercapai.");
    }
    ...
} catch (IllegalArgumentException | IllegalStateException e) {
    System.out.println(">> Gagal menambahkan data: " + e.getMessage());
}
```

## Usulan nilai

| No  | Materi         |  Nilai  |
| :-: | -------------- | :-----: |
|  1  | Class          |    5    |
|  2  | Object         |    5    |
|  3  | Atribut        |    5    |
|  4  | Constructor    |    5    |
|  5  | Mutator        |    5    |
|  6  | Accessor       |    5    |
|  7  | Encapsulation  |    5    |
|  8  | Inheritance    |    5    |
|  9  | Polymorphism   |   10    |
| 10  | Seleksi        |    5    |
| 11  | Perulangan     |    5    |
| 12  | IO Sederhana   |   10    |
| 13  | Array          |   15    |
| 14  | Error Handling |   15    |
|     | **TOTAL**      | **100** |

## Pembuat

Nama: [Muhammad Maghfirly]
NPM: [2410010609]
