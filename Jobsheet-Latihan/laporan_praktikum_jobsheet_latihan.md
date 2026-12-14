# JOBSHEET LATIHAN - ARRAY 1 DIMENSI, ARRAY 2 DIMENSI, DAN FUNCTION

**Identitas Mahasiswa:**
* **Nama:** Syauqi Khosyi Damar Agandi
* **NIM:** 264107020033
* **Kelas / No. Presensi:** TI-1D / 28

---

## 1: TUJUAN PRAKTIKUM

Berikut adalah tujuan pelaksanaan praktikum pada bab ini:

1. Mahasiswa mampu mereview konsep array 1 dimensi, array 2 dimensi, dan *function* dalam bahasa Java.
2. Mahasiswa mampu memilih struktur array yang tepat (1 dimensi atau 2 dimensi) sesuai kebutuhan studi kasus.
3. Mahasiswa mampu memisahkan logika program ke dalam *function* yang dipanggil dari `main`.

---

## 2: HASIL TUGAS & IMPLEMENTASI

### 2.1 Tugas 1: Evaluasi Kecepatan Internet Satu Pelanggan (`internet.java`)

Program menerima 5 hasil uji kecepatan koneksi internet (Mbps) yang disimpan ke dalam array 1 dimensi `hasilUji`, menghitung jumlah uji gagal (`failedCount`), menghitung rata-rata uji yang berhasil menggunakan fungsi `hitungRataRata()`, serta menentukan status kelayakan (`ACCEPTABLE` jika rata-rata $\ge 20$, atau `NOT ACCEPTABLE` jika $< 20$) menggunakan fungsi `determineStatus()`.

#### 2.1.1 Kode Program Java (`internet.java`)
```java
import java.util.Scanner;

public class internet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] hasilUji = new double[5];
        int failedCount = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Uji ke-" + (i + 1) + "(MBps): ");
            hasilUji[i] = sc.nextDouble();
            if (hasilUji[i] == 0) {
                failedCount++;
            }
        }
        System.out.println("Jumlah uji gagal: " + failedCount);
        double rataRata = hitungRataRata(hasilUji, failedCount);
        System.out.println("Rata-rata uji berhasil: " + rataRata);
        String status = determineStatus(rataRata);
        System.out.println("Status: " + status);
    }

    public static String determineStatus(double rataRata) {
        String status = "";
        if (rataRata < 20)
            status = "NOT ACCEPTABLE";
        else 
            status = "ACCEPTABLE";

        return status;
    }

    public static double hitungRataRata(double[] hasilUji, int jumlahGagal) {
        double total = 0;
        int jumlahBerhasil = hasilUji.length - jumlahGagal;
        for (double nilai : hasilUji) {
            total += nilai;
        }
        if (jumlahBerhasil == 0) {
            return 0;
        }
        return total / jumlahBerhasil;
    }
}
```

#### 2.1.2 Hasil Running / Output
```text
Uji ke-1(MBps): 25
Uji ke-2(MBps): 0
Uji ke-3(MBps): 30
Uji ke-4(MBps): 20
Uji ke-5(MBps): 0
Jumlah uji gagal: 2
Rata-rata uji berhasil: 25.0
Status: ACCEPTABLE
```

---

### 2.2 Tugas 2: Rekap Jam Kerja Beberapa Pegawai (`employee.java`)

Program merekap jam kerja pegawai selama 5 hari dalam array 2 dimensi `hours[numberOfEmployees][5]` dan mengakumulasi total per hari ke dalam array `dayTotals[5]` dengan validasi jam kerja $0-12$. Fungsi `findMaxHours()` mencari jam kerja terbanyak dalam sehari untuk tiap pegawai, sedangkan `determineOvertimeStatus()` menentukan status `OVERTIME` (total jam $> 40$) atau `NO OVERTOME`.

#### 2.2.1 Kode Program Java (`employee.java`)
```java
import java.util.Scanner;
public class employee {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
		Scanner sc1 = new Scanner(System.in);
		System.out.print("Input number of employees: ");
		int numberOfEmployees = sc.nextInt();
		
		int[][] hours = new int[numberOfEmployees][5];
		int[] dayTotals = new int[5];
		
		for(int e=0;e<numberOfEmployees;e++){
			System.out.print("Input name: ");
			String name = sc1.nextLine();
			int totalHours = 0;
			for(int d=0;d<5;d++){
				int h = 0;
				while(true){
					System.out.print("Working hour for day "+(d+1)+": ");
					h = sc.nextInt();
					if(h<0||h>12){
						System.out.println("Invalid input!");
					}else{
						break;
					}    
				}
				hours[e][d] = h;
				totalHours = totalHours+h;
				dayTotals[d] = dayTotals[d]+h;
			}
            // print dayTotals
            for (int d = 0; d < 5; d++) {
                System.out.println("Total work hours of day " + (d + 1) + ": " + dayTotals[d]);
            }
            // print highest day
            int max = dayTotals[0];
            int idxMax = 0;
            for (int i = 1; i < dayTotals.length; i++) {
                if (dayTotals[i] > max) {
                    max = dayTotals[i];
                    idxMax = i;
                }
            }
            System.out.println("Max hours from all employees: " + max + ", at day " + (idxMax + 1));

            
			int maxHour = findMaxHours(hours[e]);
			String status = determineOvertimeStatus(totalHours);
			System.out.println("Max hour: "+maxHour);
			System.out.println("Overtime status: "+status);
		
        }
        
    }
    static int findMaxHours(int[] workHours) {
        int max = workHours[0];
        for (int i = 1; i < workHours.length; i++) {
            if (workHours[i] > max) {
                max = workHours[i];
            }
        }
        return max;
    }

    static String determineOvertimeStatus(int totalHours) {
        if (totalHours > 40)
            return "OVERTIME";
        else
            return "NO OVERTOME";
    }
}
```

#### 2.2.2 Hasil Running / Output
```text
Input number of employees: 2
Input name: Sari
Working hour for day 1: 8
Working hour for day 2: 9
Working hour for day 3: 10
Working hour for day 4: 8
Working hour for day 5: 9
Total work hours of day 1: 8
Total work hours of day 2: 9
Total work hours of day 3: 10
Total work hours of day 4: 8
Total work hours of day 5: 9
Max hours from all employees: 10, at day 3
Max hour: 10
Overtime status: OVERTIME
Input name: Joko
Working hour for day 1: 7
Working hour for day 2: 8
Working hour for day 3: 8
Working hour for day 4: 6
Working hour for day 5: 8
Total work hours of day 1: 15
Total work hours of day 2: 17
Total work hours of day 3: 18
Total work hours of day 4: 14
Total work hours of day 5: 17
Max hours from all employees: 18, at day 3
Max hour: 8
Overtime status: NO OVERTOME
```

---

### 2.3 Tugas 3: Rekap Nilai Mahasiswa Menggunakan Function (`nilai.java`)

Program menerima input nilai Kuis, UTS, UAS, dan 5 Tugas (masing-masing divalidasi pada rentang $0-100$ melalui `inputNilaiValid()`) untuk sejumlah mahasiswa secara dinamis. Nilai Akhir ($NA = 35\%\text{Kuis} + 15\%\text{UTS} + 30\%\text{UAS} + 20\%\text{RataTugas}$) dihitung melalui `hitungNilaiAkhir()`, dan status kelulusan ($NA > 50$) ditentukan melalui `tentukanStatus()`.

#### 2.3.1 Kode Program Java (`nilai.java`)
```java
import java.util.Scanner;

public class nilai {
    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
    }

    public static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static double inputNilaiValid(Scanner sc, String prompt) {
        double nilai;
        while (true) {
            System.out.print(prompt);
            nilai = sc.nextDouble();
            if (nilai >= 0 && nilai <= 100) {
                return nilai;
            }
            System.out.println("Nilai harus antara 0 - 100, ulangi!");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int jumlahMhs = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        String lanjut;

        do {
            System.out.print("\nMasukkan nama mahasiswa: ");
            String nama = sc.nextLine();

            double kuis = inputNilaiValid(sc, "Nilai Kuis (0-100): ");
            double uts = inputNilaiValid(sc, "Nilai UTS (0-100): ");
            double uas = inputNilaiValid(sc, "Nilai UAS (0-100): ");

            double totalTugas = 0;
            for (int i = 1; i <= 5; i++) {
                totalTugas += inputNilaiValid(sc, "Nilai Tugas ke-" + i + " (0-100): ");
            }
            double rataTugas = totalTugas / 5.0;

            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);

            System.out.printf("Hasil %s -> Nilai Akhir: %.2f | Status: %s\n", nama, na, status);

            jumlahMhs++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            sc.nextLine();
            System.out.print("Tambah mahasiswa? (y/t): ");
            lanjut = sc.nextLine();
        } while (lanjut.equalsIgnoreCase("y"));

        System.out.println("\n=== REKAP KESELURUHAN KELAS ===");
        System.out.println("Jumlah mahasiswa   : " + jumlahMhs);
        System.out.println("Jumlah lulus       : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus : " + jumlahTidakLulus);

        sc.close();
    }
}
```

#### 2.3.2 Hasil Running / Output
```text
Masukkan nama mahasiswa: Andi
Nilai Kuis (0-100): 80
Nilai UTS (0-100): 75
Nilai UAS (0-100): 85
Nilai Tugas ke-1 (0-100): 90
Nilai Tugas ke-2 (0-100): 80
Nilai Tugas ke-3 (0-100): 85
Nilai Tugas ke-4 (0-100): 80
Nilai Tugas ke-5 (0-100): 85
Hasil Andi -> Nilai Akhir: 81.55 | Status: LULUS
Tambah mahasiswa? (y/t): t

=== REKAP KESELURUHAN KELAS ===
Jumlah mahasiswa   : 1
Jumlah lulus       : 1
Jumlah tidak lulus : 0
```

---

## 3: KESIMPULAN

Berdasarkan Jobsheet Latihan ini, pemilihan struktur array yang tepat (array 1 dimensi untuk data pengujian kecepatan internet, array 2 dimensi untuk rekap jam kerja pegawai per hari) serta pemisahan logika ke dalam fungsi-fungsi modular (`hitungRataRata`, `determineStatus`, `findMaxHours`, `determineOvertimeStatus`, `hitungNilaiAkhir`, `tentukanStatus`, dan `inputNilaiValid`) membuat program menjadi jauh lebih terstruktur, mudah dibaca, dan mudah dikembangkan.