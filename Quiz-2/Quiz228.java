import java.util.Scanner;
public class Quiz228 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String nama = "Syauqi Khosyi Damar Agandi";
        int noAbsen = 28;
        int k = noAbsen % 5;
        System.out.println("Nama: " + nama);
        System.out.println("Kode personal K = " + k);
        int meteranRusak = 0;

        System.out.print("Jumlah kamar: ");
        int jumlahKamar = scanner.nextInt();
        int kamarPalingBoros = 0;
        int totalKWhTertinggi = 0;
        //inner loop dijalankan sbenayak 5 kali untuk setiap kamar
        for (int i = 1; i <= jumlahKamar; i++) 
        {
            System.out.println("Kamar " + i);
            int totalkWh = -1;
          
            int pluskWh = 0;
                for(int j = 1; j <= 5; j++) {

                    System.out.print("Hari " + j + "(kWh): ");
                    pluskWh = scanner.nextInt();

                    if (pluskWh < -1) {
                        meteranRusak++;
                        break;
                    }
                    
                    if (totalkWh == -1) {
                        totalkWh = 0;
                    }
                    
                    totalkWh += pluskWh;

                    if (j == 5) {
                        int rataRata = totalkWh / 5;

                        String indikasi;
                        if (rataRata > (5 + k)) {
                            indikasi = "Boros";
                        } else {
                            indikasi = "Hemat";
                        }
                        
                        System.out.println("Total kWh: " + totalkWh + " | " + indikasi);
                    }

                    if (totalkWh > totalKWhTertinggi) {
                        totalKWhTertinggi = totalkWh;
                        kamarPalingBoros = i;
                    }
                }

            }
        System.out.println("================================");
        System.out.println("Kamar paling boros: " + kamarPalingBoros);
        System.out.println("Total kWh tertinggi: " + totalKWhTertinggi);
        System.out.println("Jumlah meteran rusak: " + meteranRusak);
    }
}
