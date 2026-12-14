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