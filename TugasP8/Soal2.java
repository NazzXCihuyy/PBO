package TugasP8;

import java.util.Scanner;

public class Soal2 {

    public int hitungPangkat(int angka, int pangkat) {
        int hasil = 1;

        for (int i = 1; i <= pangkat; i++) {
            hasil = hasil * angka;
        }

        return hasil;
    }

    public void jalankan(Scanner input) {
        System.out.println("=== Soal 2: Perpangkatan ===");

        System.out.print("Masukkan bilangan: ");
        int angka = input.nextInt();

        System.out.print("Masukkan pangkat: ");
        int pangkat = input.nextInt();

        input.nextLine();

        if (pangkat < 0) {
            System.out.println("Masukkan pangkat positif atau 0.");
        } else {
            System.out.println("Hasil: " + hitungPangkat(angka, pangkat));
        }
    }
}
