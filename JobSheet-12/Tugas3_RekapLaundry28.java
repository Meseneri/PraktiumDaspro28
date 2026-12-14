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