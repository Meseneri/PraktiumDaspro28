# JOBSHEET 14 - FUNGSI REKURSIF

**Identitas Mahasiswa:**
* **Nama:** Syauqi Khosyi Damar Agandi
* **NIM:** 264107020033
* **Kelas / No. Presensi:** TI-1D / 28

---

## 1: TUJUAN PRAKTIKUM

Berikut adalah tujuan pelaksanaan praktikum pada bab ini:

1. Mahasiswa memahami konsep fungsi rekursif (*base case* dan *recursion call*).
2. Mahasiswa mampu mengimplementasikan fungsi rekursif dalam kode program Java serta membandingkannya dengan pendekatan iteratif.

---

## 2: HASIL PERCOBAAN & ANALISIS

### 2.1 Percobaan 1: Fungsi Faktorial secara Rekursif dan Iteratif

Pada percobaan ini dibuat program untuk menghitung nilai faktorial dari suatu bilangan menggunakan fungsi rekursif (`faktorialRekursif`) dan fungsi iteratif (`faktorialIteratif`) sebagai pembandingnya.

#### 2.1.1 Kode Program Java (`Percobaan1.java`)
```java
public class Percobaan1 {

    static int faktorialRekursif(int n) {
        if (n == 0) {
            return (1);
        } else {
            return (n * faktorialRekursif(n - 1));
        }
    }

    static int faktorialIteratif(int n) {
        int faktor = 1;
        for (int i = n; i >= 1; i--) {
            faktor = faktor * i;
        }
        return faktor;
    }

    public static void main(String[] args) {
        System.out.println(faktorialRekursif(5));
        System.out.println(faktorialIteratif(5));
    }
}
```

#### 2.1.2 Hasil Running / Output
```text
120
120
```

#### 2.1.3 Jawaban Pertanyaan
* **Pertanyaan 1:** Apa yang dimaksud dengan fungsi rekursif? Tunjukkan bagian *Base Case* dan *Recursion Call* pada fungsi `faktorialRekursif()` serta jelaskan kegunaan masing-masing.
  * **Jawab:** Fungsi rekursif adalah fungsi yang memanggil dirinya sendiri untuk memecah masalah besar menjadi sub-masalah serupa yang lebih kecil.
    * **Base Case:** `if (n == 0) { return (1); }` — berguna sebagai kondisi berhenti agar pemanggilan rekursif tidak berjalan tanpa batas.
    * **Recursion Call:** `return (n * faktorialRekursif(n - 1));` — berguna untuk memanggil diri sendiri dengan nilai parameter yang berkurang (`n - 1`) sehingga secara bertahap mendekati *base case*.

* **Pertanyaan 2:** Jalankan program dengan nilai $n = 0, 1,$ dan $5$. Bandingkan hasil dari fungsi `faktorialRekursif()` dan `faktorialIteratif()`. Jelaskan perbedaan alur eksekusi kedua fungsi tersebut.
  * **Jawab:** Untuk $n = 0$, $n = 1$, dan $n = 5$, kedua fungsi menghasilkan nilai yang sama persis, yaitu berturut-turut `1`, `1`, dan `120`. Perbedaannya, `faktorialRekursif()` menumpuk pemanggilan fungsi di *call stack* hingga mencapai `n == 0` lalu melakukan perkalian saat kembali (fase substitusi), sedangkan `faktorialIteratif()` langsung mengalikan nilai secara berulang menggunakan perulangan `for` tanpa tumpukan pemanggilan fungsi.

* **Pertanyaan 3:** Tanpa menjalankan program, jabarkan *trace* fase ekspansi dan fase substitusi dari pemanggilan `faktorialRekursif(4)`.
  * **Jawab:**
    * **Fase Ekspansi:**
      `4 * faktorialRekursif(3)` $\rightarrow$ `3 * faktorialRekursif(2)` $\rightarrow$ `2 * faktorialRekursif(1)` $\rightarrow$ `1 * faktorialRekursif(0)` $\rightarrow$ *Base Case* `return 1`.
    * **Fase Substitusi:**
      `return 1 * 1 = 1` $\rightarrow$ `return 2 * 1 = 2` $\rightarrow$ `return 3 * 2 = 6` $\rightarrow$ `return 4 * 6 = 24`.

* **Pertanyaan 4:** Ubah *Recursion Call* dari `faktorialRekursif(n-1)` menjadi `faktorialRekursif(n+1)`, lalu jalankan program dengan $n = 5$. Jelaskan mengapa terjadi `StackOverflowError`!
  * **Jawab:** Karena nilai `n` terus bertambah ($5, 6, 7, 8, \dots$) dan menjauhi *base case* (`n == 0`), sehingga kondisi berhenti tidak pernah tercapai. Pemanggilan fungsi terus menumpuk di memori *call stack* hingga kapasitasnya penuh dan Java melempar **`StackOverflowError`**.

---

### 2.2 Percobaan 2: Fungsi Perpangkatan secara Rekursif

Pada percobaan ini dibuat fungsi rekursif `hitungPangkat(int x, int y)` untuk menghitung hasil $x^y$ dengan input bilangan dan pangkat dari keyboard menggunakan `Scanner`.

#### 2.2.1 Kode Program Java (`Percobaan2.java`)
```java
import java.util.Scanner;

public class Percobaan2 {

    static int hitungPangkat(int x, int y) {
        if (y == 0) {
            return (1);
        } else {
            return (x * hitungPangkat(x, y - 1));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int bilangan, pangkat;

        System.out.print("Bilangan yang dihitung: ");
        bilangan = sc.nextInt();
        System.out.print("Pangkat: ");
        pangkat = sc.nextInt();

        System.out.println(hitungPangkat(bilangan, pangkat));
        sc.close();
    }
}
```

#### 2.2.2 Hasil Running / Output
```text
Bilangan yang dihitung: 2
Pangkat: 5
32
```

#### 2.2.3 Jawaban Pertanyaan
* **Pertanyaan 1:** Jelaskan kapan pemanggilan fungsi rekursif `hitungPangkat()` berhenti. Tunjukkan bagian *Base Case* dan *Recursion Call*.
  * **Jawab:** Pemanggilan berhenti ketika nilai pangkat `y == 0`.
    * **Base Case:** `if (y == 0) { return (1); }`
    * **Recursion Call:** `return (x * hitungPangkat(x, y - 1));`

* **Pertanyaan 2:** Prediksi hasil pemanggilan `hitungPangkat(5, 0)` dan `hitungPangkat(0, 5)`, lalu jelaskan hasilnya.
  * **Jawab:**
    * `hitungPangkat(5, 0)` menghasilkan **`1`**, karena langsung memenuhi *base case* `y == 0` (setiap bilangan berpangkat 0 bernilai 1).
    * `hitungPangkat(0, 5)` menghasilkan **`0`**, karena dieksekusi sebagai $0 \times 0 \times 0 \times 0 \times 0 \times 1 = 0$.

* **Pertanyaan 3 & 4 (Konsep Modifikasi):** Untuk mencetak deret perhitungan pangkat (misalnya `2x2x2x2x2x1 = 32`), dapat ditambahkan `System.out.print(x + "x");` pada blok `else` dan `System.out.print("1");` pada *base case*. Sedangkan fungsi pembanding `hitungPangkatIteratif(int x, int y)` dapat dibuat menggunakan perulangan `for (int i = 1; i <= y; i++) hasil *= x;`, yang akan menghasilkan nilai akhir yang sama persis.

---

### 2.3 Percobaan 3: Perhitungan Saldo Investasi secara Rekursif

Pada percobaan ini dibuat fungsi rekursif `hitungLaba(double saldo, int tahun)` untuk menghitung saldo investasi dengan bunga/laba majemuk sebesar 11% per tahun (faktor pengali `1.11`).

#### 2.3.1 Kode Program Java (`Percobaan3.java`)
```java
import java.util.Scanner;

public class Percobaan3 {

    static double hitungLaba(double saldo, int tahun) {
        if (tahun == 0) {
            return (saldo);
        } else {
            return (1.11 * hitungLaba(saldo, tahun - 1));
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double saldoAwal;
        int tahun;

        System.out.print("Jumlah saldo awal : ");
        saldoAwal = sc.nextDouble();
        System.out.print("Lamanya investasi (tahun) : ");
        tahun = sc.nextInt();

        System.out.print("Jumlah saldo setelah " + tahun + " tahun: ");
        System.out.println(hitungLaba(saldoAwal, tahun));
        sc.close();
    }
}
```

#### 2.3.2 Hasil Running / Output
```text
Jumlah saldo awal : 100000
Lamanya investasi (tahun) : 3
Jumlah saldo setelah 3 tahun: 136763.1
```

#### 2.3.3 Jawaban Pertanyaan
* **Pertanyaan 1:** Tunjukkan bagian *Base Case* dan *Recursion Call* pada fungsi `hitungLaba()` serta jelaskan kegunaannya.
  * **Jawab:**
    * **Base Case:** `if (tahun == 0) { return (saldo); }` — mengembalikan saldo awal apabila lama investasi 0 tahun (belum ada bunga).
    * **Recursion Call:** `return (1.11 * hitungLaba(saldo, tahun - 1));` — menghitung saldo tahun berjalan dengan mengalikan saldo tahun sebelumnya dengan `1.11`.

* **Pertanyaan 2:** Jabarkan *trace* fase ekspansi dan fase substitusi dari pemanggilan `hitungLaba(100000, 3)`.
  * **Jawab:**
    * **Fase Ekspansi:**
      `1.11 * hitungLaba(100000, 2)` $\rightarrow$ `1.11 * hitungLaba(100000, 1)` $\rightarrow$ `1.11 * hitungLaba(100000, 0)` $\rightarrow$ *Base Case* `return 100000.0`.
    * **Fase Substitusi:**
      `1.11 * 100000.0 = 111000.0` $\rightarrow$ `1.11 * 111000.0 = 123210.0` $\rightarrow$ `1.11 * 123210.0 = 136763.1`.

* **Pertanyaan 3:** Prediksi hasil `hitungLaba(100000, 0)` dan `hitungLaba(100000, 1)`.
  * **Jawab:** `hitungLaba(100000, 0)` menghasilkan **`100000.0`**, sedangkan `hitungLaba(100000, 1)` menghasilkan **`111000.0`**.

* **Pertanyaan 4:** Jika persentase laba dijadikan parameter tambahan untuk saldo Rp100.000 selama 3 tahun, bandingkan hasil laba 5% dan 10%.
  * **Jawab:** Dengan laba 5% ($1.05^3 \times 100000$) menghasilkan **`Rp 115762.50`**, sedangkan dengan laba 10% ($1.10^3 \times 100000$) menghasilkan **`Rp 133100.00`**.

---

## 3: TUGAS MANDIRI

Berikut adalah daftar tugas yang dikerjakan pada Jobsheet ini:

- [x] **Tugas 1 (`Tugas1.java`):** Implementasi fungsi rekursif dan iteratif untuk penjumlahan $N$ bilangan ganjil pertama dan $N$ bilangan genap pertama beserta pencetakan deretnya.
- [x] **Tugas 2 (`Tugas2.java`):** Implementasi fungsi rekursif untuk menghitung harga barang setelah diskon bertingkat sebesar 10% pada setiap tahap.

### 3.1 Implementasi Kode Tugas 1 (`Tugas1.java`)
```java
import java.util.Scanner;

public class Tugas1 {
    // --- OPSI ABSEN GANJIL: Penjumlahan N bilangan ganjil pertama (1 + 3 + 5 +
    // ...) ---
    static int jumlahGanjilRekursif(int n) {
        if (n == 1) {
            System.out.print("1");
            return 1;
        } else {
            int sukuKeN = (2 * n) - 1;
            int hasilSebelumnya = jumlahGanjilRekursif(n - 1);
            System.out.print(" + " + sukuKeN);
            return hasilSebelumnya + sukuKeN;
        }
    }

    static int jumlahGanjilIteratif(int n) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            int suku = (2 * i) - 1;
            total += suku;
            System.out.print(suku);
            if (i < n) {
                System.out.print(" + ");
            }
        }
        return total;
    }

    // --- OPSI ABSEN GENAP: Penjumlahan N bilangan genap pertama (2 + 4 + 6 + ...)
    // ---
    static int jumlahGenapRekursif(int n) {
        if (n == 1) {
            System.out.print("2");
            return 2;
        } else {
            int sukuKeN = 2 * n;
            int hasilSebelumnya = jumlahGenapRekursif(n - 1);
            System.out.print(" + " + sukuKeN);
            return hasilSebelumnya + sukuKeN;
        }
    }

    static int jumlahGenapIteratif(int n) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            int suku = 2 * i;
            total += suku;
            System.out.print(suku);
            if (i < n) {
                System.out.print(" + ");
            }
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan N: ");
        int n = sc.nextInt();

        // Gunakan blok ini jika nomor absen GANJIL:
        System.out.println("\n--- Absen Ganjil ---");
        System.out.println("Rekursif:");
        int totalGanjilRek = jumlahGanjilRekursif(n);
        System.out.println(" = " + totalGanjilRek);

        System.out.println("Iteratif:");
        int totalGanjilIter = jumlahGanjilIteratif(n);
        System.out.println(" = " + totalGanjilIter);

        // Gunakan blok ini jika nomor absen GENAP:
        System.out.println("\n--- Absen Genap ---");
        System.out.println("Rekursif:");
        int totalGenapRek = jumlahGenapRekursif(n);
        System.out.println(" = " + totalGenapRek);

        System.out.println("Iteratif:");
        int totalGenapIter = jumlahGenapIteratif(n);
        System.out.println(" = " + totalGenapIter);

        sc.close();
    }
}
```

**Hasil Running / Output Tugas 1 (`N = 5`):**
```text
Masukkan N: 5

--- Absen Ganjil ---
Rekursif:
1 + 3 + 5 + 7 + 9 = 25
Iteratif:
1 + 3 + 5 + 7 + 9 = 25

--- Absen Genap ---
Rekursif:
2 + 4 + 6 + 8 + 10 = 30
Iteratif:
2 + 4 + 6 + 8 + 10 = 30
```

### 3.2 Implementasi Kode Tugas 2 (`Tugas2.java`)
```java
import java.util.Scanner;

public class Tugas2 {
    static double hitungDiskonBertingkat(double harga, int tahap, int tahapSekarang) {
        if (tahap == 0) {
            return harga;
        }
        double hargaSetelahDiskon = harga * 0.90;
        System.out.printf("Harga setelah diskon tahap %d: Rp%.2f\n", tahapSekarang, hargaSetelahDiskon);
        return hitungDiskonBertingkat(hargaSetelahDiskon, tahap - 1, tahapSekarang + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan harga awal: ");
        double hargaAwal = sc.nextDouble();
        System.out.print("Masukkan jumlah tahapan diskon: ");
        int jumlahTahap = sc.nextInt();

        double hargaAkhir = hitungDiskonBertingkat(hargaAwal, jumlahTahap, 1);
        System.out.printf("Harga akhir: Rp%.2f\n", hargaAkhir);

        sc.close();
    }
}
```

**Hasil Running / Output Tugas 2:**
```text
Masukkan harga awal: 100000
Masukkan jumlah tahapan diskon: 3
Harga setelah diskon tahap 1: Rp90000.00
Harga setelah diskon tahap 2: Rp81000.00
Harga setelah diskon tahap 3: Rp72900.00
Harga akhir: Rp72900.00
```

---

## 4: KESIMPULAN

Berdasarkan praktikum Jobsheet 14, dapat disimpulkan bahwa fungsi rekursif menyelesaikan suatu permasalahan dengan memecahnya menjadi sub-masalah serupa yang lebih kecil melalui *recursion call* hingga mencapai titik berhenti (*base case*). Apabila *base case* tidak terdefinisi dengan benar atau parameter tidak mengarah ke *base case*, program akan mengalami `StackOverflowError`. Pendekatan rekursif menghasilkan hasil akhir yang identik dengan pendekatan iteratif, namun lebih alami dan ringkas untuk permasalahan matematis bertingkat seperti faktorial, perpangkatan, bunga majemuk, deret bilangan, dan diskon bertingkat.