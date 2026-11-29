package TugasP8;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== MENU SOAL =====");
            System.out.println("1. Faktorial");
            System.out.println("2. Perpangkatan");
            System.out.println("3. Konversi Bilangan Biner");
            System.out.println("4. Program Kasir");
            System.out.println("5. Luas Bidang Hitam");
            System.out.println("6. Menghitung Rata-rata");
            System.out.println("7. Pass-by-References");
            System.out.println("0. Keluar");

            System.out.print("Pilih soal: ");
            int pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    new Soal1().jalankan(input);
                    break;

                case 2:
                    new Soal2().jalankan(input);
                    break;

                case 3:
                    new Soal3().jalankan(input);
                    break;

                case 4:
                    new Soal4().jalankan(input);
                    break;

                case 5:
                    new Soal5().jalankan();
                    break;

                case 6:
                    new Soal6().jalankan(input);
                    break;

                case 7:
                    new Soal7().jalankan();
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
