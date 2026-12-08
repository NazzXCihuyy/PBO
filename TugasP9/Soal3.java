package TugasP9;

import java.util.Scanner;

class Kubus {

    private double sisi;

    public void setSisi(double sisi) {
        this.sisi = sisi;
    }

    public double hitungVolume() {
        return sisi * sisi * sisi;
    }
}

public class Soal3 {

    public void jalankan(Scanner input) {
        System.out.println("=== Soal 3: Volume Kubus ===");

        System.out.print("Masukkan panjang sisi: ");
        double sisi = input.nextDouble();

        input.nextLine();

        Kubus k = new Kubus();

        k.setSisi(sisi);

        System.out.println("Volume kubus: " + k.hitungVolume());
    }
}