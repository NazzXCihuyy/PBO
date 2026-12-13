package TugasP10;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== MENU P10 =====");
            System.out.println("1. Pewarisan Bentuk");
            System.out.println("2. Interface Universitas");
            System.out.println("3. Method Overriding Produk");
            System.out.println("4. Access Modifier Protected");
            System.out.println("5. Setter dan Getter");
            System.out.println("6. Abstract Class");
            System.out.println("7. Pewarisan Kendaraan");
            System.out.println("0. Keluar");

            System.out.print("Pilih soal: ");
            int pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
                    new Soal1().jalankan(input);
                    break;

                case 2:
                    new Soal2().jalankan();
                    break;

                case 3:
                    new Soal3().jalankan();
                    break;

                case 4:
                    new Soal4().jalankan();
                    break;

                case 5:
                    new Soal5().jalankan();
                    break;

                case 6:
                    new Soal6().jalankan();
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