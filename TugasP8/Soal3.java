package TugasP8;

import java.util.Scanner;

public class Soal3 {

    public String konversiBiner(int angka) {
        String biner = "";

        if (angka == 0) {
            return "0";
        }

        while (angka > 0) {
            int sisa = angka % 2;
            biner = sisa + biner;
            angka = angka / 2;
        }

        return biner;
    }

    public void jalankan(Scanner input) {
        System.out.println("=== Soal 3: Konversi Biner ===");

        System.out.print("Masukkan bilangan: ");
        int angka = input.nextInt();

        input.nextLine();

        if (angka < 0) {
            System.out.println("Masukkan bilangan positif.");
        } else {
            System.out.println("Bilangan biner: " + konversiBiner(angka));
        }
    }
}
