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