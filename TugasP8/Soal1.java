package TugasP8;

import java.util.Scanner;

public class Soal1 {

    public long faktorial(int angka) {
        if (angka == 0 || angka == 1) {
            return 1;
        }

        return angka * faktorial(angka - 1);
    }

    public void jalankan(Scanner input) {
        System.out.println("=== Soal 1: Faktorial ===");

        System.out.print("Masukkan angka: ");
        int angka = input.nextInt();
        input.nextLine();

        if (angka < 0 || angka > 20) {
            System.out.println("Masukkan angka antara 0 sampai 20.");
        } else {
            System.out.println("Hasil faktorial: " + faktorial(angka));
        }
    }
}
