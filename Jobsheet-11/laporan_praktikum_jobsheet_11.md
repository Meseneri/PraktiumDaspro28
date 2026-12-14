# JOBSHEET 11 - ARRAY 2 DIMENSI

**Identitas Mahasiswa:**
* **Nama:** Syauqi Khosyi Damar Agandi
* **NIM:** 264107020033
* **Kelas / No. Presensi:** TI-1D / 28

---

## 1: TUJUAN PRAKTIKUM

Berikut adalah tujuan pelaksanaan praktikum pada bab ini:

1. Mendeklarasikan, menginstansiasi, dan menginisialisasi array 2 dimensi dalam bahasa Java.
2. Mengakses dan mengisi elemen array 2 dimensi menggunakan indeks baris dan kolom.
3. Memproses array 2 dimensi dengan *nested loop*, baik `for` maupun `foreach`.
4. Membuat array 2 dimensi dengan panjang baris yang berbeda (*jagged array*).
5. Menghitung nilai rata-rata per baris dan per kolom pada studi kasus nyata.

---

## 2: HASIL PERCOBAAN & ANALISIS

### 2.1 Percobaan 1: Deklarasi, Inisialisasi, dan Menampilkan Array 2 Dimensi

Pada percobaan ini dibuat array 2 dimensi `String[][] penonton = new String[4][2]` untuk menyimpan nama penonton bioskop mini, menampilkan panjang baris, serta menampilkan isi elemen menggunakan `for`, `foreach`, dan `String.join()`.

#### 2.1.1 Kode Program Java (`Bioskop28.java`)
```java
public class Bioskop28 {
    public static void main(String[] args) {
        String[][] penonton = new String[4][2];
        penonton[0][0] = "Amin";
        penonton[0][1] = "Bena";
        penonton[1][0] = "Candra";
        penonton[1][1] = "Dela";
        penonton[2][0] = "Eka";
        penonton[2][1] = "Farhan";
        penonton[3][0] = "Gisel";
        penonton[3][1] = "Hana";

        System.out.printf("%s \t %s\n", penonton[0][0], penonton[0][1]);
        System.out.printf("%s \t %s\n", penonton[1][0], penonton[1][1]);
        System.out.printf("%s \t %s\n", penonton[2][0], penonton[2][1]);
        System.out.printf("%s \t %s\n", penonton[3][0], penonton[3][1]);

        System.out.println(penonton.length);
        System.out.println(penonton[0].length);
        System.out.println(penonton[1].length);
        System.out.println(penonton[2].length);
        System.out.println(penonton[3].length);

        for (int i = 0; i < penonton.length; i++) {
            System.out.println("Panjang baris ke-" + (i + 1) + ": " + penonton[i].length);
        }

        for (String[] barisPenonton : penonton) {
            System.out.println("Panjang baris: " + barisPenonton.length);
        }

        System.out.println("Penonton pada baris ke-3: ");

        for (int i = 0; i < penonton[2].length; i++) {
            System.out.println(penonton[2][i]);
        }

        System.out.println("Penonton pada baris ke-3: ");

        for (String i : penonton[2]) {
            System.out.println(i);
        }

        for (int i = 0; i < penonton.length; i++) {
            System.out.println("Penonton pada baris ke-" + (i + 1) + ": " +
                    String.join(", ", penonton[i]));
        }
    }
}
```

#### 2.1.2 Hasil Running / Output
```text
Amin 	 Bena
Candra 	 Dela
Eka 	 Farhan
Gisel 	 Hana
4
2
2
2
2
Panjang baris ke-1: 2
Panjang baris ke-2: 2
Panjang baris ke-3: 2
Panjang baris ke-4: 2
Panjang baris: 2
Panjang baris: 2
Panjang baris: 2
Panjang baris: 2
Penonton pada baris ke-3: 
Eka
Farhan
Penonton pada baris ke-3: 
Eka
Farhan
Penonton pada baris ke-1: Amin, Bena
Penonton pada baris ke-2: Candra, Dela
Penonton pada baris ke-3: Eka, Farhan
Penonton pada baris ke-4: Gisel, Hana
```

#### 2.1.3 Jawaban Pertanyaan
* **Pertanyaan 1:** Apakah pengisian elemen array harus dilakukan secara berurutan mulai dari indeks ke-0? Jelaskan!
  * **Jawab:** Tidak harus. Elemen array dapat diisi secara acak berdasarkan indeks baris dan kolomnya selama indeks berada dalam batas kapasitas array, karena array mendukung akses acak (*random access*).
* **Pertanyaan 2:** Mengapa terdapat `null` pada daftar nama penonton (sebelum `penonton[3][1]` diisi)?
  * **Jawab:** Karena nilai *default* untuk elemen array bertipe objek/referensi seperti `String` yang belum diisi secara eksplisit adalah `null`.
* **Pertanyaan 4 & 5:** Jelaskan fungsi `penonton.length` dan `penonton[0].length`. Apakah semua baris memiliki panjang yang sama?
  * **Jawab:** `penonton.length` mengembalikan **jumlah baris** (4), sedangkan `penonton[0].length` mengembalikan **jumlah kolom pada baris ke-0** (2). Ya, seluruh baris memiliki panjang yang sama (2) karena diinstansiasi sebagai array persegi dengan `new String[4][2]`.
* **Pertanyaan 11:** Apa kelebihan dan kekurangan `foreach` loop dibandingkan `for` loop?
  * **Jawab:** Kelebihannya sintaks lebih ringkas dan tidak rentan *out of bounds*; kekurangannya tidak menyediakan indeks secara langsung dan tidak dapat memodifikasi isi elemen array.
* **Pertanyaan 12 & 13:** Berapa indeks baris maksimal dan indeks kolom maksimal array `penonton`?
  * **Jawab:** Indeks baris maksimal adalah `3` (`penonton.length - 1`), dan indeks kolom maksimal adalah `1` (`penonton[i].length - 1`), sama untuk setiap baris.
* **Pertanyaan 14:** Apa fungsi `String.join()`? Jelaskan parameternya.
  * **Jawab:** Menggabungkan elemen-elemen array `String` menjadi satu teks utuh. Parameter pertama adalah pemisah (*delimiter*, misalnya `", "`) dan parameter kedua adalah kumpulan elemen/array `String` yang akan digabung (`penonton[i]`).

---

### 2.2 Percobaan 2: Scanner dan Perulangan untuk Input dan Output Array 2 Dimensi

Percobaan ini melanjutkan Percobaan 1 dengan menerima data nama penonton, nomor baris, dan nomor kolom melalui keyboard menggunakan `Scanner` di dalam perulangan `while (true)`.

#### 2.2.1 Kode Program Java (`BioskopWithScanner28.java`)
```java
import java.util.Scanner;
public class BioskopWithScanner28 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int baris, kolom;
        String nama, pilihan;
        String[][] penonton = new String[4][2];

        while (true) {
            System.out.print("Masukkan nama: ");
            nama = scanner.nextLine();
            System.out.print("Masukkan baris: ");
            baris = scanner.nextInt();
            System.out.print("Masukkan kolom: ");
            kolom = scanner.nextInt();
            scanner.nextLine();

            penonton[baris - 1][kolom - 1] = nama;

            System.out.print("Input penonton lainnya? (y/n): ");
            pilihan = scanner.nextLine();

            if (pilihan.equalsIgnoreCase("n")) {
                break;
            }
        }
    }
}
```

#### 2.2.2 Hasil Running / Output
```text
Masukkan nama: Agus
Masukkan baris: 1
Masukkan kolom: 2
Input penonton lainnya? (y/n): y
Masukkan nama: Indah
Masukkan baris: 2
Masukkan kolom: 1
Input penonton lainnya? (y/n): y
Masukkan nama: Sonya
Masukkan baris: 3
Masukkan kolom: 1
Input penonton lainnya? (y/n): y
Masukkan nama: Fuady
Masukkan baris: 3
Masukkan kolom: 2
Input penonton lainnya? (y/n): n
```

#### 2.2.3 Jawaban Pertanyaan
* **Pertanyaan 1:** Apakah pengisian elemen array dari `Scanner` harus dilakukan secara berurutan mulai dari indeks ke-0? Jelaskan!
  * **Jawab:** Tidak, pengguna bebas memasukkan nomor baris dan kolom mana pun selama berada dalam rentang valid (`1` hingga `4` untuk baris, `1` hingga `2` untuk kolom), lalu program mengonversinya menjadi indeks berbasis nol dengan `baris - 1` dan `kolom - 1`.
* **Pertanyaan 2–5 (Konsep Modifikasi):** Untuk pengembangan lebih lanjut, program dapat ditambahkan menu (1: Input, 2: Tampilkan, 3: Exit), pengecekan rentang baris/kolom terhadap `penonton.length` dan `penonton[baris - 1].length`, validasi kursi terisi dengan `penonton[baris - 1][kolom - 1] != null`, serta mengganti tampilan `null` dengan `"***"` saat menampilkan daftar penonton.

---

### 2.3 Percobaan 3: Array 2 Dimensi dengan Panjang Baris Berbeda (*Jagged Array*)

Pada percobaan ini dibuat array 2 dimensi `myNumbers` dengan 3 baris yang masing-masing memiliki panjang kolom berbeda (5, 3, dan 1), lalu ditampilkan menggunakan `Arrays.toString()`.

#### 2.3.1 Kode Program Java (`Numbers28.java`)
```java
import java.util.Arrays;
import java.util.Scanner;
public class Numbers28 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] myNumbers = new int[3][];
        myNumbers[0] = new int[5];
        myNumbers[1] = new int[3];
        myNumbers[2] = new int[1];

        for (int i = 0; i < myNumbers.length; i++) {
        System.out.println(Arrays.toString(myNumbers[i]));
        }

    }
}
```

#### 2.3.2 Hasil Running / Output
```text
[0, 0, 0, 0, 0]
[0, 0, 0]
[0]
```

#### 2.3.3 Jawaban Pertanyaan
* **Pertanyaan 1:** Apa fungsi dari `Arrays.toString()`?
  * **Jawab:** Mengonversi array 1 dimensi menjadi representasi teks `String` yang rapi seperti `[0, 0, 0]`.
* **Pertanyaan 2 & 3:** Apa yang tampil jika memanggil `Arrays.toString(myNumbers)` vs `Arrays.deepToString(myNumbers)`?
  * **Jawab:** `Arrays.toString(myNumbers)` hanya mencetak alamat referensi memori setiap sub-array (misalnya `[[I@..., [I@..., [I@...]`), sedangkan `Arrays.deepToString(myNumbers)` menelusuri hingga ke dalam sub-array sehingga mencetak `[[0, 0, 0, 0, 0], [0, 0, 0], [0]]`.
* **Pertanyaan 4:** Apa nilai *default* untuk elemen array dengan tipe data `int`?
  * **Jawab:** `0`.
* **Pertanyaan 6 & 7:** Apakah panjang array dapat dimodifikasi setelah diinstansiasi? Apa yang terjadi jika menjalankan `myNumbers[0] = new int[7];`?
  * **Jawab:** Panjang suatu objek array bersifat tetap (*fixed*). Namun, pada `myNumbers[0] = new int[7];`, kita bukan memperpanjang array lama, melainkan mengganti referensi baris ke-0 agar menunjuk ke objek array baru berukuran 7. Maka `myNumbers.length` tetap `3`, tetapi `myNumbers[0].length` berubah menjadi `7`.

---

### 2.4 Percobaan 4: Studi Kasus SIAKAD

Pada percobaan ini dibuat array 2 dimensi `int[][] nilai = new int[4][3]` untuk menyimpan nilai 4 mahasiswa pada 3 mata kuliah, lalu menghitung rata-rata nilai per mahasiswa (per baris) dan rata-rata nilai per mata kuliah (per kolom).

#### 2.4.1 Kode Program Java (`SIAKAD28.java`)
```java
import java.util.Scanner;
public class SIAKAD28 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] nilai = new int[4][3];

        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Input nilai mahasiswa ke-" + (i + 1));
            double totalPerSiswa = 0;

            for (int j = 0; j < nilai[i].length; j++) {
                System.out.print("Nilai mata kuliah " + (j + 1) + ": ");
                nilai[i][j] = scanner.nextInt();
                totalPerSiswa += nilai[i][j];
            }
            System.out.println("Nilai rata-rata: " + totalPerSiswa / nilai[i].length);
        }
        System.out.println("\n========================================");
        System.out.println("Rata-rata nilai setiap mata kuliah:");

        for (int j = 0; j < nilai[0].length; j++) {
            double totalPerMatkul = 0;
            for (int i = 0; i < nilai.length; i++) {
                totalPerMatkul += nilai[i][j];
            }
            System.out.println("Mata kuliah " + (j + 1) + ": " + totalPerMatkul / nilai.length);
        }
    }
}
```

#### 2.4.2 Hasil Running / Output
```text
Input nilai mahasiswa ke-1
Nilai mata kuliah 1: 80
Nilai mata kuliah 2: 85
Nilai mata kuliah 3: 90
Nilai rata-rata: 85.0
Input nilai mahasiswa ke-2
Nilai mata kuliah 1: 70
Nilai mata kuliah 2: 75
Nilai mata kuliah 3: 80
Nilai rata-rata: 75.0
Input nilai mahasiswa ke-3
Nilai mata kuliah 1: 90
Nilai mata kuliah 2: 80
Nilai mata kuliah 3: 85
Nilai rata-rata: 85.0
Input nilai mahasiswa ke-4
Nilai mata kuliah 1: 80
Nilai mata kuliah 2: 80
Nilai mata kuliah 3: 80
Nilai rata-rata: 80.0

========================================
Rata-rata nilai setiap mata kuliah:
Mata kuliah 1: 80.0
Mata kuliah 2: 80.0
Mata kuliah 3: 83.75
```

#### 2.4.3 Jawaban Pertanyaan
* **Pertanyaan 1:** Bagaimana jika jumlah mahasiswa dan jumlah mata kuliah berubah?
  * **Jawab:** Program dapat dimodifikasi dengan membaca `jumlahMahasiswa` dan `jumlahMataKuliah` dari `Scanner`, lalu mendeklarasikan `int[][] nilai = new int[jumlahMahasiswa][jumlahMataKuliah];`. Karena semua perulangan dan pembagi rata-rata sudah menggunakan `nilai.length` dan `nilai[i].length`, perhitungan tetap berjalan akurat.
* **Pertanyaan Diskusi:** Apa yang terjadi jika `totalPerSiswa` dideklarasikan di luar loop luar?
  * **Jawab:** Jika dideklarasikan di luar loop tanpa di-reset ke `0`, maka nilai mahasiswa sebelumnya akan ikut terakumulasi pada perhitungan mahasiswa berikutnya, sehingga rata-rata mahasiswa ke-2 dan seterusnya menjadi salah (terlalu besar).

---

## 3: REFLEKSI

1. **Dua situasi nyata untuk array 2 dimensi:** (a) Denah kursi pesawat/bioskop (baris = nomor deret, kolom = nomor kursi), (b) Rekap absensi atau nilai kelas (baris = nama siswa, kolom = tanggal pertemuan atau mata kuliah).
2. **Perbedaan array 2D persegi dan *jagged array*:** Array persegi memiliki jumlah kolom yang seragam di semua baris (contoh: matriks nilai SIAKAD), sedangkan *jagged array* memiliki panjang kolom berbeda-beda di tiap baris (contoh: daftar jumlah mahasiswa per kelas yang berbeda-beda antar prodi).
3. **Kesalahan indeks yang sering terjadi:** Mengakses indeks mulai dari `1` (lupa mengurangi `1` saat input pengguna) atau tertukar antara indeks baris `[i]` dan kolom `[j]`. Pencegahannya adalah selalu menggunakan atribut `.length` sebagai batas perulangan dan memberi nama variabel yang deskriptif.

---

## 4: KESIMPULAN

Berdasarkan praktikum Jobsheet 11, array 2 dimensi di Java merupakan array di dalam array yang sangat efektif untuk memodelkan data berbentuk tabel atau matriks. Penggunaan *nested loop* dengan batas `.length` dan `[i].length` memungkinkan pengolahan data per baris maupun per kolom secara fleksibel, baik pada array persegi maupun *jagged array*.