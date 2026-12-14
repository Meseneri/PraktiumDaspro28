# JOBSHEET 9 - ARRAY 1 DIMENSI

**Identitas Mahasiswa:**
* **Nama:** Syauqi Khosyi Damar Agandi
* **NIM:** 264107020033
* **Kelas / No. Presensi:** TI-1D / 28

---

## 1: TUJUAN PRAKTIKUM

Berikut adalah tujuan pelaksanaan praktikum pada bab ini:

1. Mahasiswa mampu memahami konsep array 1 dimensi serta cara mendeklarasikan, menginisialisasi, dan mengakses elemennya dalam bahasa pemrograman Java.
2. Mahasiswa mampu membuat program yang memanfaatkan array 1 dimensi untuk menyimpan dan mengolah data, termasuk menggunakan perulangan `for` dan `foreach`.
3. Mahasiswa mampu menerapkan operasi aritmatika pada elemen array, seperti menghitung total, rata-rata, nilai tertinggi, dan nilai terendah.
4. Mahasiswa mampu menerapkan algoritma pencarian (*searching*) dan pengurutan (*sorting*) sederhana pada array 1 dimensi.
5. Mahasiswa mampu menerapkan array 1 dimensi untuk menyelesaikan studi kasus yang relevan dengan kehidupan kampus dan sehari-hari.

---

## 2: HASIL PERCOBAAN & ANALISIS

### 2.1 Percobaan 1: Deklarasi, Inisialisasi, Mengisi, dan Menampilkan Elemen Array

Pada percobaan ini dibuat array bertipe `int` berkapasitas 4 elemen yang diisi satu per satu, lalu seluruh elemennya ditampilkan menggunakan tiga cara: perulangan `for`, perulangan `foreach`, dan method bantu `Arrays.toString()`.

#### 2.1.1 Kode Program Java (`ArrayBilangan28.java`)
```java
import java.util.Arrays;
public class ArrayBilangan28 {
    public static void main(String[] args) {
        int[]  bil = new int[4];
        bil[0] = 5;
        bil[1] = 13;
        bil[2] = -7;
        bil[3] = 17;

        for (int i = 0; i < bil.length; i++) {
        System.out.println("bil[" + i + "] = " + bil[i]);
        }
        for (int nilai : bil) {
        System.out.println(nilai);
        }

        System.out.println(Arrays.toString(bil));
    }
}
```

#### 2.1.2 Hasil Running / Output
```text
bil[0] = 5
bil[1] = 13
bil[2] = -7
bil[3] = 17
5
13
-7
17
[5, 13, -7, 17]
```

#### 2.1.3 Jawaban Pertanyaan
* **Pertanyaan 1:** Jika isi masing-masing elemen array `bil` diubah dengan angka `5.0`, `12867`, `7.5`, `2000000`, apa yang terjadi? Mengapa bisa demikian?
  * **Jawab:** Program akan mengalami **compile error** (*incompatible types: possible lossy conversion from double to int*) pada elemen `5.0` dan `7.5`. Hal ini karena array `bil` dideklarasikan bertipe `int` (bilangan bulat) dan sifat array di Java adalah homogen, sehingga tidak dapat menampung tipe data pecahan (`double`).

* **Pertanyaan 2:** Modifikasi kode program di atas dengan melakukan inisialisasi elemen array sekaligus pada saat deklarasi array (tanpa `new int[4]` dan pengisian satu per satu).
  * **Jawab:** Inisialisasi langsung dapat ditulis sebagai:
    ```java
    int[] bil = {5, 13, -7, 17};
    ```

* **Pertanyaan 3:** Ubah statement penampilan pada langkah ke-4 menjadi `System.out.println("bil[" + i + "] = " + bil[i] + ", double = " + (bil[i] * 2));`. Apa keluaran dari program? Jelaskan maksudnya.
  * **Jawab:** Keluarannya adalah:
    ```text
    bil[0] = 5, double = 10
    bil[1] = 13, double = 26
    bil[2] = -7, double = -14
    bil[3] = 17, double = 34
    ```
    Statement tersebut menampilkan indeks, nilai asli `bil[i]`, serta hasil perkalian elemen tersebut dengan 2 (`bil[i] * 2`) tanpa mengubah isi asli di dalam array `bil`.

* **Pertanyaan 4:** Jika kondisi pada statement `for`-loop diubah menjadi `i <= 4`, apa keluaran dari program? Mengapa demikian?
  * **Jawab:** Setelah mencetak indeks 0 sampai 3, program akan berhenti dengan *runtime error* **`ArrayIndexOutOfBoundsException`**. Hal ini karena panjang array adalah 4, sehingga indeks yang valid hanya `0` sampai `3`; ketika `i = 4`, program mencoba mengakses `bil[4]` yang berada di luar kapasitas array.

* **Pertanyaan 5:** Apa perbedaan antara menampilkan array menggunakan `for` loop, `foreach` loop, dan `Arrays.toString()`? Kapan sebaiknya masing-masing digunakan?
  * **Jawab:**
    * **`for` loop:** Memberikan akses penuh terhadap indeks `i`, cocok saat perlu menampilkan nomor indeks, mengubah isi elemen, atau membandingkan antar elemen.
    * **`foreach` loop:** Lebih ringkas untuk membaca setiap elemen secara berurutan tanpa perlu variabel indeks, cocok ketika hanya ingin menampilkan atau menjumlahkan nilai.
    * **`Arrays.toString()`:** Menampilkan seluruh isi array sekaligus dalam satu baris berformat `[a, b, c]`, cocok untuk keperluan *debugging* atau ringkasan cepat.

---

### 2.2 Percobaan 2: Studi Kasus SIAKAD - Input Nilai Mahasiswa dan Status Kelulusan

Percobaan ini menerima 10 input nilai mahasiswa ke dalam array `nilaiAkhir`, lalu menampilkan seluruh nilai beserta status kelulusannya (`LULUS` jika nilai $> 70$, `TIDAK LULUS` apabila sebaliknya).

#### 2.2.1 Kode Program Java (`ArrayNilai28.java`)
```java
import java.util.Scanner;

public class ArrayNilai28 {
    public static void main(String[] args) {
        int[] nilaiAkhir = new int[10];
        Scanner input = new Scanner(System.in);

        for (int i = 0; i < nilaiAkhir.length; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
            nilaiAkhir[i] = input.nextInt();
        }

        for (int i = 0; i < nilaiAkhir.length; i++) {
            String status = (nilaiAkhir[i] > 70) ? "LULUS" : "TIDAK LULUS";
            System.out.println("Mahasiswa ke-" + (i + 1) + ": " + nilaiAkhir[i] + " (" + status + ")");
        }
    }
}
```

#### 2.2.2 Hasil Running / Output
```text
Masukkan nilai mahasiswa ke-1: 85
Masukkan nilai mahasiswa ke-2: 60
Masukkan nilai mahasiswa ke-3: 72
Masukkan nilai mahasiswa ke-4: 90
Masukkan nilai mahasiswa ke-5: 45
Masukkan nilai mahasiswa ke-6: 78
Masukkan nilai mahasiswa ke-7: 66
Masukkan nilai mahasiswa ke-8: 95
Masukkan nilai mahasiswa ke-9: 50
Masukkan nilai mahasiswa ke-10: 71
Mahasiswa ke-1: 85 (LULUS)
Mahasiswa ke-2: 60 (TIDAK LULUS)
Mahasiswa ke-3: 72 (LULUS)
Mahasiswa ke-4: 90 (LULUS)
Mahasiswa ke-5: 45 (TIDAK LULUS)
Mahasiswa ke-6: 78 (LULUS)
Mahasiswa ke-7: 66 (TIDAK LULUS)
Mahasiswa ke-8: 95 (LULUS)
Mahasiswa ke-9: 50 (TIDAK LULUS)
Mahasiswa ke-10: 71 (LULUS)
```

#### 2.2.3 Jawaban Pertanyaan
* **Pertanyaan 1:** Apa yang dimaksud dengan kondisi `i < nilaiAkhir.length` pada perulangan di atas?
  * **Jawab:** Kondisi tersebut memastikan perulangan berjalan mulai dari indeks `0` hingga indeks terakhir yaitu `nilaiAkhir.length - 1` (indeks 9), sehingga seluruh elemen array terakses secara dinamis tanpa melebihi kapasitas array.

* **Pertanyaan 2:** Modifikasi program agar hanya menampilkan nilai mahasiswa yang lulus saja ($\text{nilai} > 70$). Jelaskan alur programnya!
  * **Jawab:** Di dalam perulangan tampilan, tambahkan kondisi `if (nilaiAkhir[i] > 70)` sebelum perintah `System.out.println(...)`. Dengan demikian, setiap elemen diperiksa satu per satu dan hanya mahasiswa yang nilainya lebih dari 70 yang dicetak ke layar.

* **Pertanyaan 3:** Apakah seluruh bagian program pada langkah 4 dan 5 dapat diubah menjadi `foreach`? Jelaskan bagian mana yang bisa dan tidak bisa, beserta alasannya.
  * **Jawab:**
    * **Langkah 4 (Input data) tidak bisa** menggunakan `foreach`, karena `foreach` hanya menyimpan salinan nilai elemen ke variabel sementara, sehingga tidak dapat digunakan untuk mengisi atau mengubah isi elemen array `nilaiAkhir[i]`.
    * **Langkah 5 (Menampilkan data) bisa** menggunakan `foreach` untuk membaca nilai dan mengecek status kelulusan, namun kita tidak memiliki indeks `i` secara langsung untuk mencetak nomor urut `"Mahasiswa ke-..."` kecuali membuat variabel penghitung terpisah.

* **Pertanyaan 4:** Modifikasi program agar turut menghitung dan menampilkan jumlah mahasiswa yang lulus dan tidak lulus di akhir program.
  * **Jawab:** Dapat ditambahkan dua variabel penghitung `int lulus = 0, tidakLulus = 0;`, kemudian di dalam perulangan kedua ditambahkan `if (nilaiAkhir[i] > 70) lulus++; else tidakLulus++;` dan ditampilkan di akhir program.

---

### 2.3 Percobaan 3: Operasi Aritmatika pada Array - Total, Rata-rata, Nilai Tertinggi dan Terendah

Percobaan ini menghitung total, rata-rata, nilai tertinggi, dan nilai terendah dari 10 nilai mahasiswa yang dimasukkan ke dalam array `nilaiMhs`.

#### 2.3.1 Kode Program Java (`ArrayRataNilai28.java`)
```java
import java.util.Scanner;

public class ArrayRataNilai28 {
    public static void main(String[] args) {
        int[] nilaiMhs = new int[10];
        Scanner input = new Scanner(System.in);
        int total = 0;
        double rata2;

        for (int i = 0; i < nilaiMhs.length; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
            nilaiMhs[i] = input.nextInt();
            total += nilaiMhs[i];
        }

        rata2 = (double) total / nilaiMhs.length;
        System.out.println("Total nilai: " + total);
        System.out.println("Rata-rata: " + rata2);

        int tertinggi = nilaiMhs[0];
        int terendah = nilaiMhs[0];
        for (int i = 1; i < nilaiMhs.length; i++) {
            if (nilaiMhs[i] > tertinggi)
                tertinggi = nilaiMhs[i];
            if (nilaiMhs[i] < terendah)
                terendah = nilaiMhs[i];
        }
        System.out.println("Nilai tertinggi: " + tertinggi);
        System.out.println("Nilai terendah: " + terendah);

    }
}
```

#### 2.3.2 Hasil Running / Output
```text
Masukkan nilai mahasiswa ke-1: 85
Masukkan nilai mahasiswa ke-2: 60
Masukkan nilai mahasiswa ke-3: 72
Masukkan nilai mahasiswa ke-4: 90
Masukkan nilai mahasiswa ke-5: 45
Masukkan nilai mahasiswa ke-6: 78
Masukkan nilai mahasiswa ke-7: 66
Masukkan nilai mahasiswa ke-8: 95
Masukkan nilai mahasiswa ke-9: 50
Masukkan nilai mahasiswa ke-10: 71
Total nilai: 712
Rata-rata: 71.2
Nilai tertinggi: 95
Nilai terendah: 45
```

#### 2.3.3 Jawaban Pertanyaan
* **Pertanyaan 1:** Modifikasi kode program di atas agar dapat menampilkan banyaknya mahasiswa yang lulus ($\text{nilai} > 70$).
  * **Jawab:** Dapat ditambahkan variabel `int lulus = 0;` lalu di dalam perulangan input ditambahkan `if (nilaiMhs[i] > 70) lulus++;` dan ditampilkan di akhir program.

* **Pertanyaan 2:** Modifikasi program agar menerima jumlah elemen array berdasarkan input pengguna.
  * **Jawab:** Sebelum deklarasi array, tambahkan input `int n = input.nextInt();` lalu ubah deklarasi array menjadi `int[] nilaiMhs = new int[n];`. Karena seluruh perulangan dan pembagi rata-rata sudah memakai `nilaiMhs.length`, perhitungan tetap berjalan benar.

* **Pertanyaan 3:** Mengapa pada perhitungan rata-rata digunakan `(double) total / nilaiMhs.length`, bukan langsung `total / nilaiMhs.length`? Jelaskan!
  * **Jawab:** Karena `total` dan `nilaiMhs.length` sama-sama bertipe `int`. Jika dibagi langsung tanpa *casting* `(double)`, Java akan melakukan pembagian bilangan bulat (*integer division*) sehingga angka di belakang koma hilang (misalnya `712 / 10` menjadi `71`, bukan `71.2`).

---

### 2.4 Percobaan 4: Pencarian (Searching) dan Pengurutan (Sorting) Sederhana

#### 2.4.1 Bagian A: Linear Search (`SearchNilai28.java`)
```java
public class SearchNilai28 {
    public static void main(String[] args) {
        int[] nilai = { 78, 65, 90, 55, 88, 72 };
        int key = 90;
        boolean ditemukan = false;
        for (int i = 0; i < nilai.length; i++) {
            if (nilai[i] == key) {
                System.out.println("Nilai " + key + " ditemukan pada indeks ke-" + i);
                ditemukan = true;
                break;
            }
        }
        if (!ditemukan) {
            System.out.println("Nilai " + key + " tidak ditemukan.");
        }

    }
}
```

#### 2.4.2 Bagian B: Bubble Sort (`SortNilai28.java`)
```java
import java.util.Arrays;

public class SortNilai28 {
    public static void main(String[] args) {
        int[] nilai = {78, 65, 90, 55, 88, 72};
            for (int i = 0; i < nilai.length - 1; i++) {
                for (int j = 0; j < nilai.length - 1 - i; j++) {
                    if (nilai[j] > nilai[j + 1]) {
                    int temp = nilai[j];
                    nilai[j] = nilai[j + 1];
                    nilai[j + 1] = temp;
                    }
                }
            }
        System.out.println(Arrays.toString(nilai));
    }
}
```

#### 2.4.3 Hasil Running / Output
Output `SearchNilai28.java`:
```text
Nilai 90 ditemukan pada indeks ke-2
```

Output `SortNilai28.java`:
```text
[55, 65, 72, 78, 88, 90]
```

#### 2.4.4 Jawaban Pertanyaan
* **Pertanyaan 1:** Jelaskan maksud dari statement `break;` pada kode program Bagian A di atas!
  * **Jawab:** `break;` berfungsi menghentikan perulangan pencarian segera setelah nilai `key` ditemukan, sehingga program tidak perlu membuang waktu memeriksa sisa elemen array yang belum ditelusuri.

* **Pertanyaan 2 & 3:** Modifikasi input dinamis dan pesan tidak ditemukan yang lebih informatif pada Bagian A.
  * **Jawab:** Dapat ditambahkan `Scanner` untuk membaca jumlah elemen, isi array, dan `key`, serta mengubah pesan pada `if (!ditemukan)` menjadi `"Nilai yang dicari tidak ditemukan"`.

* **Pertanyaan 4:** Jelaskan langkah demi langkah cara kerja algoritma *bubble sort* pada data `{78, 65, 90, 55, 88, 72}` (ascending).
  * **Jawab:** Algoritma membandingkan dua elemen bersebelahan dan menukarnya jika elemen kiri lebih besar dari kanan:
    * **Pass 1 ($i=0$):** `{65, 78, 55, 88, 72, 90}` (nilai terbesar `90` bergeser ke paling kanan).
    * **Pass 2 ($i=1$):** `{65, 55, 78, 72, 88, 90}` (`88` menempati posisi kedua dari kanan).
    * **Pass 3 ($i=2$):** `{55, 65, 72, 78, 88, 90}` (`78` dan `72` terurut).
    * **Pass 4 & 5:** Tidak ada lagi pertukaran, array terurut lengkap `[55, 65, 72, 78, 88, 90]`.

* **Pertanyaan 5:** Modifikasi program Bagian B agar mengurutkan dari terbesar ke terkecil (*descending*).
  * **Jawab:** Ubah tanda perbandingan `if (nilai[j] > nilai[j + 1])` menjadi `if (nilai[j] < nilai[j + 1])`, sehingga hasilnya menjadi `[90, 88, 78, 72, 65, 55]`.

---

## 3: TUGAS MANDIRI

Berikut adalah daftar tugas yang dikerjakan pada Jobsheet ini:

- [x] **Tugas 1 (`Tugas1.java`):** Pengelolaan nilai mahasiswa (input dinamis, rata-rata, nilai tertinggi, nilai terendah, daftar nilai dan status kelulusan).
- [x] **Tugas 2 (`Tugas2.java`):** Aplikasi pemesanan kafe kampus dengan fitur *linear search* menu, validasi ketersediaan menu, pencatatan pesanan pada array terpisah, dan total biaya.

### 3.1 Implementasi Kode Tugas 1 (`Tugas1.java`)
```java
import java.util.Scanner;

public class Tugas1 {
    public static void main(String[] args) {
        Scanner input = new java.util.Scanner(System.in);

        System.out.print("Masukkan banyaknya nilai mahasiswa: ");
        int jumlahMahasiswa = input.nextInt();

        int[] nilaiMahasiswa = new int[jumlahMahasiswa];
        int totalNilai = 0;
        int nilaiTertinggi = Integer.MIN_VALUE;
        int nilaiTerendah = Integer.MAX_VALUE;

        for (int i = 0; i < jumlahMahasiswa; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
            nilaiMahasiswa[i] = input.nextInt();
            totalNilai += nilaiMahasiswa[i];

            if (nilaiMahasiswa[i] > nilaiTertinggi) {
                nilaiTertinggi = nilaiMahasiswa[i];
            }
            if (nilaiMahasiswa[i] < nilaiTerendah) {
                nilaiTerendah = nilaiMahasiswa[i];
            }
        }

        double rataRata = (double) totalNilai / jumlahMahasiswa;

        System.out.println("\nRata-rata nilai: " + rataRata);
        System.out.println("Nilai tertinggi: " + nilaiTertinggi);
        System.out.println("Nilai terendah: " + nilaiTerendah);

        System.out.println("\nDaftar Nilai Mahasiswa:");
        for (int i = 0; i < jumlahMahasiswa; i++) {
            String statusKelulusan = (nilaiMahasiswa[i] > 70) ? "LULUS" : "TIDAK LULUS";
            System.out.println("Mahasiswa ke-" + (i + 1) + ": " + nilaiMahasiswa[i] + " (" + statusKelulusan + ")");
        }
    }
}
```

**Contoh Output Tugas 1:**
```text
Masukkan banyaknya nilai mahasiswa: 4
Masukkan nilai mahasiswa ke-1: 85
Masukkan nilai mahasiswa ke-2: 65
Masukkan nilai mahasiswa ke-3: 90
Masukkan nilai mahasiswa ke-4: 72

Rata-rata nilai: 78.0
Nilai tertinggi: 90
Nilai terendah: 65

Daftar Nilai Mahasiswa:
Mahasiswa ke-1: 85 (LULUS)
Mahasiswa ke-2: 65 (TIDAK LULUS)
Mahasiswa ke-3: 90 (LULUS)
Mahasiswa ke-4: 72 (LULUS)
```

### 3.2 Implementasi Kode Tugas 2 (`Tugas2.java`)
```java
import java.util.Scanner;

public class Tugas2 {
    public static void main(String[] args) {
        Scanner input = new java.util.Scanner(System.in);

        String[] menu = {"Nasi Goreng", "Mie Goreng", "Roti Bakar", "Kentang Goreng", "Teh Tarik", "Cappucino", "Chocolate Ice"};
        int[] harga = {15000, 13000, 10000, 12000, 8000, 18000, 20000};

        System.out.print("Masukkan jumlah item yang ingin dipesan: ");
        int jumlahPesanan = input.nextInt();
        input.nextLine();

        String[] pesanan = new String[jumlahPesanan];
        int totalBiaya = 0;

        for (int i = 0; i < jumlahPesanan; i++) {
            System.out.print("Masukkan nama menu untuk pesanan ke-" + (i + 1) + ": ");
            String namaMenu = input.nextLine();

            boolean ditemukan = false;
            for (int j = 0; j < menu.length; j++) {
                if (menu[j].equalsIgnoreCase(namaMenu)) {
                    pesanan[i] = menu[j];
                    totalBiaya += harga[j];
                    ditemukan = true;
                    break;
                }
            }

            if (!ditemukan) {
                System.out.println("Menu " + namaMenu + " tidak tersedia.");
                i--;
            }
        }

        System.out.println("\nDaftar Pesanan:");
        for (int i = 0; i < jumlahPesanan; i++) {
            System.out.println("Pesanan ke-" + (i + 1) + ": " + pesanan[i]);
        }
        System.out.println("Total Biaya: Rp" + totalBiaya);
    }
}
```

**Contoh Output Tugas 2:**
```text
Masukkan jumlah item yang ingin dipesan: 2
Masukkan nama menu untuk pesanan ke-1: Nasi Goreng
Masukkan nama menu untuk pesanan ke-2: Es Teh
Menu Es Teh tidak tersedia.
Masukkan nama menu untuk pesanan ke-2: Teh Tarik

Daftar Pesanan:
Pesanan ke-1: Nasi Goreng
Pesanan ke-2: Teh Tarik
Total Biaya: Rp23000
```

---

## 4: KESIMPULAN

Berdasarkan praktikum Jobsheet 9, dapat disimpulkan bahwa array 1 dimensi memungkinkan penyimpanan sekumpulan data bertipe sama dalam satu variabel yang diakses melalui indeks berbasis nol ($0$ hingga $\text{length}-1$). Kombinasi array dengan perulangan `for` dan `foreach` mempermudah proses agregasi (total, rata-rata, nilai tertinggi, dan terendah), pencarian elemen dengan *linear search*, serta pengurutan data dengan *bubble sort*.