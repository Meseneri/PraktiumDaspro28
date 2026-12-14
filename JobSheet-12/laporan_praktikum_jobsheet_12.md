# JOBSHEET 12 - FUNGSI 1

**Identitas Mahasiswa:**
* **Nama:** Syauqi Khosyi Damar Agandi
* **NIM:** 264107020033
* **Kelas / No. Presensi:** TI-1D / 28

---

## 1: TUJUAN PRAKTIKUM

Berikut adalah tujuan pelaksanaan praktikum pada bab ini:

1. Mahasiswa mampu memahami penggunaan fungsi `static` pada Java dengan parameter dan mengembalikan nilai (*return value*).
2. Mahasiswa mampu membuat program menggunakan fungsi `static` dan mengeksekusi fungsi tersebut.
3. Mahasiswa mampu menggunakan parameter *varargs* dan membandingkan program yang ditulis dengan fungsi dan tanpa fungsi.

---

## 2: HASIL PERCOBAAN & ANALISIS

### 2.1 Percobaan 1: Membuat Fungsi Tanpa Parameter

Pada percobaan ini dibuat fungsi `Menu()` bertipe `void` tanpa parameter yang menampilkan daftar menu restoran kafe, kemudian dipanggil dari dalam fungsi `main()`.

#### 2.1.1 Kode Program Java (`Kafe1_28.java`)
```java
public class Kafe1_28 {
    public static void main(String[] args) {
        Menu();
    }
    public static void Menu() {
        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("================================");
        System.out.println("Silahkan pilih menu yang ingin dipesan");
    }
}
```

#### 2.1.2 Hasil Running / Output
```text
===== MENU RESTO KAFE =====
1. Kopi Hitam - Rp 15,000
2. Cappuccino - Rp 20,000
3. Latte - Rp 22,000
4. Teh Tarik - Rp 12,000
5. Roti Bakar - Rp 10,000
6. Mie Goreng - Rp 18,000
================================
Silahkan pilih menu yang ingin dipesan
```

#### 2.1.3 Jawaban Pertanyaan
* **Pertanyaan 1:** Apakah fungsi tanpa parameter selalu harus bertipe `void`? Jelaskan, lalu berikan satu contoh fungsi tanpa parameter yang mengembalikan nilai dalam konteks program kafe.
  * **Jawab:** Tidak. Fungsi tanpa parameter tetap dapat mengembalikan nilai apabila dibutuhkan. Contohnya:
    ```java
    public static int jumlahMenu() {
        return 6;
    }
    ```
* **Pertanyaan 2:** Panggil fungsi `Menu()` sebanyak tiga kali di dalam `main`. Bandingkan dengan menulis langsung perintahnya di `main` tanpa fungsi!
  * **Jawab:** Dengan fungsi, cukup menulis 3 baris pemanggilan `Menu();` di dalam `main` (total sekitar 14 baris). Tanpa fungsi, 9 baris `System.out.println` harus disalin 3 kali (27 baris). Keuntungan fungsi adalah kode lebih ringkas, mudah dibaca, dan jika harga menu berubah cukup diedit di satu tempat.
* **Pertanyaan 3:** Hapus kata kunci `static` pada fungsi `Menu()`, lalu kompilasi program. Pesan error apa yang muncul dan mengapa?
  * **Jawab:** Muncul error kompilasi `non-static method Menu() cannot be referenced from a static context`. Hal ini terjadi karena `main()` bersifat `static`, sehingga tidak dapat memanggil method non-`static` secara langsung tanpa membuat objek dari class terlebih dahulu.
* **Pertanyaan 4:** Pindahkan deklarasi fungsi `Menu()` ke bawah fungsi `main`. Apakah hasilnya berubah?
  * **Jawab:** Tidak berubah (seperti pada kode `Kafe1_28.java` di atas). Eksekusi program Java selalu dimulai dari method `main()`, kemudian melompat ke definisi method yang dipanggil di mana pun posisinya di dalam `class`.

---

### 2.2 Percobaan 2: Membuat Fungsi Dengan Parameter

Pada percobaan ini fungsi `Menu` dimodifikasi agar menerima dua parameter (`String namaPelanggan` dan `boolean isMember`) untuk menyapa pelanggan dan menampilkan info diskon member.

#### 2.2.1 Kode Program Java (`Kafe2_28.java`)
```java
public class Kafe2_28 {
    public static void main(String[] args) {
        Menu("Andi", true);
    }

    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat Datang, " + namaPelanggan + "!");
        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }
        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("================================");
        System.out.println("Silahkan Pilih Menu yang Anda Inginkan.");
    }
}
```

#### 2.2.2 Hasil Running / Output
```text
Selamat Datang, Andi!
Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!
===== MENU RESTO KAFE =====
1. Kopi Hitam - Rp 15,000
2. Cappuccino - Rp 20,000
3. Latte - Rp 22,000
4. Teh Tarik - Rp 12,000
5. Roti Bakar - Rp 10,000
6. Mie Goreng - Rp 18,000
================================
Silahkan Pilih Menu yang Anda Inginkan.
```

#### 2.2.3 Jawaban Pertanyaan
* **Pertanyaan 1:** Apakah kegunaan parameter di dalam fungsi? Bandingkan hasil `Menu("Andi", true)` dan `Menu("Budi", false)`.
  * **Jawab:** Parameter berguna untuk mengirimkan data dari pemanggil (`main`) ke dalam fungsi agar output fungsi bersifat dinamis. Pada `Menu("Andi", true)`, muncul sapaan `"Selamat Datang, Andi!"` beserta pesan diskon member 10%. Pada `Menu("Budi", false)`, pesan diskon member tidak ditampilkan karena `isMember` bernilai `false`.
* **Pertanyaan 2:** Jelaskan perbedaan antara parameter dan argumen!
  * **Jawab:** **Parameter** adalah variabel yang dideklarasikan pada header fungsi (`String namaPelanggan, boolean isMember`), sedangkan **argumen** adalah nilai aktual yang dikirimkan saat memanggil fungsi (`"Andi", true`).
* **Pertanyaan 3:** Apa yang terjadi pada pemanggilan `Menu()` dan `Menu(true, "Andi")`?
  * **Jawab:** Keduanya menghasilkan *compile error*: `Menu()` gagal karena jumlah argumen kurang (diharapkan 2, diberikan 0), sedangkan `Menu(true, "Andi")` gagal karena tipe data tidak cocok (`boolean` tidak bisa masuk ke `String`, dan sebaliknya). Aturannya: jumlah, tipe data, dan urutan argumen harus sesuai dengan parameter.
* **Pertanyaan 5:** Pada fungsi `ubahNama(String nama)`, mengapa perubahan di dalam fungsi tidak mengubah variabel `nama` di `main`?
  * **Jawab:** Outputnya adalah `"Di dalam fungsi: Tamu"` dan `"Di main: Andi"`. Java menerapkan mekanisme *pass-by-value*, sehingga parameter hanya menerima salinan nilai. Parameter bukan variabel yang sama dengan variabel di `main`.

---

### 2.3 Percobaan 3: Membuat Fungsi dengan Nilai Kembalian

Pada percobaan ini ditambahkan fungsi `hitungTotalHargaNoAbsen(int pilihanMenu, int banyakItem)` yang mengembalikan total harga bertipe `int` menggunakan array harga menu.

#### 2.3.1 Kode Program Java (`Kafe3_28.java`)
```java
import java.util.Scanner;
public class Kafe3_28 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    Menu ("Andi", true);

    System.out.print("\nMasukkan nomor menu yang ingin Anda pesan: ");
    int pilihanMenu = sc.nextInt();
    System.out.print("Masukkan jumlah item yang ingin dipesan: ");
    int banyakItem = sc.nextInt();

    int totalBayar = hitungTotalHargaNoAbsen(pilihanMenu, banyakItem);

    System.out.println("Total harga untuk pesanan Anda: Rp" + totalBayar);
    }


    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat Datang, " + namaPelanggan + "!");
        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }
        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("================================");
        System.out.println("Silahkan Pilih Menu yang Anda Inginkan.");
    }


    public static int hitungTotalHargaNoAbsen (int pilihanMenu, int banyakItem) {
    int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

    int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
    return hargaTotal;
    }
}
```

#### 2.3.2 Hasil Running / Output
```text
Selamat Datang, Andi!
Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!
===== MENU RESTO KAFE =====
1. Kopi Hitam - Rp 15,000
2. Cappuccino - Rp 20,000
3. Latte - Rp 22,000
4. Teh Tarik - Rp 12,000
5. Roti Bakar - Rp 10,000
6. Mie Goreng - Rp 18,000
================================
Silahkan Pilih Menu yang Anda Inginkan.

Masukkan nomor menu yang ingin Anda pesan: 2
Masukkan jumlah item yang ingin dipesan: 3
Total harga untuk pesanan Anda: Rp60000
```

#### 2.3.3 Jawaban Pertanyaan
* **Pertanyaan 1:** Sebutkan tipe data nilai kembalian dan parameter fungsi `hitungTotalHargaNoAbsen`. Kapan fungsi butuh nilai kembalian dan kapan `void`?
  * **Jawab:** Tipe kembaliannya `int` (total harga), dengan dua parameter bertipe `int` (`pilihanMenu` sebagai nomor menu dan `banyakItem` sebagai jumlah porsi). Fungsi membutuhkan nilai kembalian jika hasilnya akan dipakai/diolah lagi di pemanggil, dan bertipe `void` jika hanya menjalankan aksi (seperti mencetak teks).
* **Pertanyaan 2:** Bandingkan memanggil fungsi tanpa menyimpan nilai kembaliannya vs menghapus baris `return hargaTotal;`.
  * **Jawab:** Memanggil tanpa menyimpan ke variabel **tidak error** (nilai kembalian hanya diabaikan), sedangkan menghapus `return hargaTotal;` menimbulkan **compile error** (`missing return statement`) karena fungsi non-`void` wajib mengembalikan nilai sesuai tipe datanya.
* **Pertanyaan 3:** Apa yang terjadi jika memasukkan nomor menu `7` atau `0`?
  * **Jawab:** Terjadi *runtime error* `ArrayIndexOutOfBoundsException` karena `hargaItems[7 - 1]` (indeks 6) dan `hargaItems[0 - 1]` (indeks -1) berada di luar batas indeks array `hargaItems` (0 sampai 5).

---

### 2.4 Percobaan 4: Fungsi Varargs

Pada percobaan ini dibuat fungsi `daftarPengunjung(String... namaPengunjung)` yang menggunakan parameter *varargs* sehingga dapat menerima jumlah argumen yang berbeda-beda pada setiap pemanggilan.

#### 2.4.1 Kode Program Java (`PengunjungCafe28.java`)
```java
public class PengunjungCafe28 {
    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung:");
        for (int i = 0; i < namaPengunjung.length; i++) {
            System.out.println("- " + namaPengunjung[i]);
        }
    }

    public static void main(String[] args) {
        daftarPengunjung("Ali", "Budi", "Citra");
        daftarPengunjung("Andi");
        daftarPengunjung("Doni", "Eti", "Fahmi", "Galih");
    }
}
```

#### 2.4.2 Hasil Running / Output
```text
Daftar Nama Pengunjung:
- Ali
- Budi
- Citra
Daftar Nama Pengunjung:
- Andi
Daftar Nama Pengunjung:
- Doni
- Eti
- Fahmi
- Galih
```

#### 2.4.3 Jawaban Pertanyaan
* **Pertanyaan 1:** Jelaskan arti `String... namaPengunjung`. Apa yang terjadi jika dipanggil tanpa argumen `daftarPengunjung()`?
  * **Jawab:** `String...` adalah parameter *varargs* (*variable-length arguments*) yang dapat menerima 0 atau lebih argumen bertipe `String`. Jika dipanggil tanpa argumen, program tetap berjalan tanpa error (hanya mencetak `"Daftar Nama Pengunjung:"` karena `namaPengunjung.length == 0`).
* **Pertanyaan 2:** Apa hubungan antara parameter *varargs* dan array?
  * **Jawab:** Di dalam badan fungsi, parameter *varargs* diperlakukan persis seperti array 1 dimensi (`String[]`), sehingga dapat diakses dengan `.length`, `for-each`, maupun langsung menerima argumen berupa array `String[]`.
* **Pertanyaan 3:** Sebutkan dua aturan penulisan parameter *varargs* di Java!
  * **Jawab:** (1) Parameter *varargs* harus diletakkan pada **posisi paling akhir** dalam daftar parameter, dan (2) Hanya boleh ada **satu** parameter *varargs* dalam satu deklarasi fungsi.

---

### 2.5 Percobaan 5: Pembuatan Kode Program dengan Fungsi versus Tanpa Fungsi

Pada percobaan ini dibuat program `HitungBalok28.java` yang memisahkan perhitungan luas persegi panjang (`hitungLuas`) dan volume balok (`hitungVolume` yang memanggil `hitungLuas`).

#### 2.5.1 Kode Program Java (`HitungBalok28.java`)
```java
import java.util.Scanner;

public class HitungBalok28 {
    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int p, l, t, L, vol;

        System.out.println("Masukkan panjang");
        p = input.nextInt();
        System.out.println("Masukkan lebar");
        l = input.nextInt();
        System.out.println("Masukkan tinggi");
        t = input.nextInt();

        L = hitungLuas(p, l);
        System.out.println("Luas Persegi Panjang adalah " + L);

        vol = hitungVolume(t, p, l);
        System.out.println("Volume Balok adalah " + vol);

        input.close();
    }
}
```

#### 2.5.2 Hasil Running / Output (`p = 4, l = 3, t = 5`)
```text
Masukkan panjang
4
Masukkan lebar
3
Masukkan tinggi
5
Luas Persegi Panjang adalah 12
Volume Balok adalah 60
```

#### 2.5.3 Jawaban Pertanyaan
* **Pertanyaan 1:** Apakah output versi tanpa fungsi dan dengan fungsi sama untuk $p=4, l=3, t=5$?
  * **Jawab:** Sama persis (`Luas = 12`, `Volume = 60`). Pada versi dengan fungsi, `main()` membaca input lalu memanggil `hitungLuas(p, l)` $\rightarrow$ mengembalikan `12`, lalu memanggil `hitungVolume(t, p, l)` yang di dalamnya memanggil `hitungLuas(p, l)` terlebih dahulu lalu mengalikannya dengan `tinggi` $\rightarrow$ mengembalikan `60`.
* **Pertanyaan 2:** Output program `LacakFungsi`:
  * **Jawab:**
    ```text
    8 6 4 2 
    3 1 
    ```
    Alur: `a = kali2(3) = 6`; `b = tambah(6, kali2(1)) = 6 + 2 = 8`; `cetak(8)` mencetak `8 6 4 2 `; `cetak(tambah(8, -6) + 1)` memanggil `cetak(3)` yang mencetak `3 1 `.
* **Pertanyaan 3:** Jika pemanggilan diubah menjadi `hitungVolume(p, l, t)`, apakah hasilnya berbeda?
  * **Jawab:** Tidak berbeda karena perkalian bersifat komutatif ($p \times l \times t$). Namun pada fungsi non-komutatif (misalnya pengurangan atau perpangkatan), hasilnya akan salah dan *compiler* tidak bisa mendeteksinya karena semua argumen bertipe sama (`int`).

---

## 3: TUGAS MANDIRI

Berikut adalah daftar tugas yang dikerjakan pada Jobsheet ini:

- [x] **Tugas 1 (`Tugas1_KubusLimas28.java`):** Program bangun ruang Kubus & Limas Persegi (varian absen genap 28) dengan menu berulang.
- [x] **Tugas 2 (`Tugas2_BankSampah28.java`):** Program pencatatan setoran Bank Sampah dengan 5 fungsi modular.
- [x] **Tugas 3 (`Tugas3_RekapLaundry28.java`):** Program rekap berat cucian dan pendapatan usaha laundry secara dinamis menggunakan array 2D dan fungsi.

### 3.1 Implementasi Kode Tugas 1 (`Tugas1_KubusLimas28.java`)
```java
import java.util.Scanner;

public class Tugas1_KubusLimas28 {
    static int luasPersegi(int s) {
        return s * s;
    }

    static int volumeKubus(int s) {
        return luasPersegi(s) * s;
    }

    static int luasPermukaanKubus(int s) {
        return 6 * luasPersegi(s);
    }

    static double volumeLimasPersegi(int s, int t) {
        return (luasPersegi(s) * t) / 3.0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n=== MENU KUBUS & LIMAS PERSEGI ===");
            System.out.println("1. Luas Persegi");
            System.out.println("2. Volume Kubus");
            System.out.println("3. Luas Permukaan Kubus");
            System.out.println("4. Volume Limas Persegi");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();

            if (pilihan >= 1 && pilihan <= 4) {
                System.out.print("Masukkan panjang sisi (s): ");
                int s = sc.nextInt();
                int t = 0;
                if (pilihan == 4) {
                    System.out.print("Masukkan tinggi limas (t): ");
                    t = sc.nextInt();
                }

                switch (pilihan) {
                    case 1:
                        System.out.println("Luas Persegi = " + luasPersegi(s));
                        break;
                    case 2:
                        System.out.println("Volume Kubus = " + volumeKubus(s));
                        break;
                    case 3:
                        System.out.println("Luas Permukaan Kubus = " + luasPermukaanKubus(s));
                        break;
                    case 4:
                        System.out.printf("Volume Limas Persegi = %.2f\n", volumeLimasPersegi(s, t));
                        break;
                }
            }
        } while (pilihan != 0);
        sc.close();
    }
}
```

### 3.2 Implementasi Kode Tugas 2 (`Tugas2_BankSampah28.java`)
```java
import java.util.Scanner;

public class Tugas2_BankSampah28 {
    static double[] inputSetoran(int n, Scanner sc) {
        double[] data = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            data[i] = sc.nextDouble();
        }
        return data;
    }

    static void tampilSetoran(double[] setoran) {
        System.out.println("\n=== DATA SETORAN & SALDO NASABAH ===");
        for (int i = 0; i < setoran.length; i++) {
            double saldo = hitungSaldo(setoran[i], 3000);
            System.out.printf("Nasabah ke-%d: %.2f kg | Saldo: Rp %.0f\n", (i + 1), setoran[i], saldo);
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double s : setoran) {
            total += s;
        }
        return total;
    }

    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int idxMax = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxMax]) {
                idxMax = i;
            }
        }
        return idxMax;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan jumlah nasabah (N): ");
        int n = sc.nextInt();

        double[] dataSetoran = inputSetoran(n, sc);
        tampilSetoran(dataSetoran);

        double total = totalSetoran(dataSetoran);
        int idxTerbanyak = nasabahTerbanyak(dataSetoran);

        System.out.printf("\nTotal seluruh setoran: %.2f kg\n", total);
        System.out.printf("Setoran terbanyak: Nasabah ke-%d (%.2f kg)\n", (idxTerbanyak + 1),
                dataSetoran[idxTerbanyak]);
        sc.close();
    }
}
```

### 3.3 Implementasi Kode Tugas 3 (`Tugas3_RekapLaundry28.java`)
```java
import java.util.Scanner;

public class Tugas3_RekapLaundry28 {
    static void inputData(int[][] data, String[] layanan, Scanner sc) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("\nInput berat cucian untuk layanan " + layanan[i] + ":");
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  Hari ke-" + (j + 1) + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilTabel(int[][] data, String[] layanan, int[] hargaPerKg) {
        System.out.println("\n=== REKAP BERAT CUCIAN (KG) ===");
        System.out.printf("%-15s | %-10s |", "Layanan", "Harga/kg");
        for (int j = 0; j < data[0].length; j++) {
            System.out.printf(" Hari-%-2d |", (j + 1));
        }
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s | Rp%-8d |", layanan[i], hargaPerKg[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf(" %-7d |", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void layananTertinggi(int[][] data, String[] layanan) {
        int maxIdx = 0;
        int maxBerat = totalPerLayanan(data, 0);
        for (int i = 1; i < data.length; i++) {
            int berat = totalPerLayanan(data, i);
            if (berat > maxBerat) {
                maxBerat = berat;
                maxIdx = i;
            }
        }
        System.out.println("\nLayanan tertinggi: " + layanan[maxIdx] + " (" + maxBerat + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int maxHariIdx = 0;
        int maxBeratHari = 0;
        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > maxBeratHari) {
                maxBeratHari = totalHari;
                maxHariIdx = j;
            }
        }
        return maxHariIdx;
    }

    static void hitungPendapatan(int[][] data, String[] layanan, int[] hargaPerKg) {
        int totalPendapatan = 0;
        System.out.println("\n=== PENDAPATAN PER LAYANAN ===");
        for (int i = 0; i < data.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * hargaPerKg[i];
            totalPendapatan += pendapatan;
            System.out.printf("%-15s : Rp %,d\n", layanan[i], pendapatan);
        }
        System.out.printf("Total Pendapatan Keseluruhan: Rp %,d\n", totalPendapatan);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah jenis layanan: ");
        int jmlLayanan = sc.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int jmlHari = sc.nextInt();
        sc.nextLine(); // bersihkan buffer

        String[] layanan = new String[jmlLayanan];
        int[] hargaPerKg = new int[jmlLayanan];
        int[][] data = new int[jmlLayanan][jmlHari];

        for (int i = 0; i < jmlLayanan; i++) {
            System.out.print("\nNama layanan ke-" + (i + 1) + ": ");
            layanan[i] = sc.nextLine();
            System.out.print("Harga per kg untuk " + layanan[i] + ": ");
            hargaPerKg[i] = sc.nextInt();
            sc.nextLine();
        }

        inputData(data, layanan, sc);
        tampilTabel(data, layanan, hargaPerKg);
        layananTertinggi(data, layanan);
        System.out.println("Hari tersibuk: Hari ke-" + (hariTersibuk(data) + 1));
        hitungPendapatan(data, layanan, hargaPerKg);
        sc.close();
    }
}
```

---

## 4: KESIMPULAN

Berdasarkan praktikum Jobsheet 12, pemecahan program ke dalam fungsi-fungsi `static` membuat kode jauh lebih modular, ringkas, mudah dibaca, dan mudah dirawat. Penggunaan parameter, nilai kembalian (`return`), serta *varargs* memungkinkan satu fungsi dipakai berulang kali dengan berbagai masukan data tanpa duplikasi kode.