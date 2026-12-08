package TugasP9;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== MENU PEWARISAN SIFAT OBJEK =====");
            System.out.println("1. Superclass dan Subclass Hewan");
            System.out.println("2. Luas Segitiga (Protected)");
            System.out.println("3. Volume Kubus (Private dan Public)");
            System.out.println("4. Class Hewan dan Kucing");
            System.out.println("5. Class Produk, Komik, dan Games");
            System.out.println("6. Informasi Produk");
            System.out.println("0. Keluar");

            System.out.print("Pilih soal: ");
            int pilihan = input.nextInt();

        
            switch (pilihan) {
                case 1:
                    new Soal1().jalankan();
                    break;

                case 2:
                    new Soal2().jalankan(input);
                    break;

                case 3:
                    new Soal3().jalankan(input);
                    break;

                case 4:
                    new Soal4().jalankan();
                    break;

                case 5:
                    new Soal5().jalankanSoal5();
                    break;

                case 6:
                    new Soal5().jalankanSoal6();
                    break;

                case 0:
                    System.out.println("Program selesai.");
                    input.close();
                    return;

                default:
                    System.out.println("Pilihan tidak tersedia.");
                    break;
            }
        }
    }
}