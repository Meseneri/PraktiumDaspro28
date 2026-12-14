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
