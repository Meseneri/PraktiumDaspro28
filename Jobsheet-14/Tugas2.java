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