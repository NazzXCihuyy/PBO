package TugasP9;

import java.util.Scanner;

class Segitiga {

    protected double alas;
    protected double tinggi;

    public Segitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }
}

class HitungSegitiga extends Segitiga {

    public HitungSegitiga(double alas, double tinggi) {
        super(alas, tinggi);
    }

    public double hitungLuas() {
        return 0.5 * alas * tinggi;
    }
}

public class Soal2 {

    public void jalankan(Scanner input) {
        System.out.println("=== Soal 2: Luas Segitiga ===");

        System.out.print("Masukkan alas: ");
        double alas = input.nextDouble();

        System.out.print("Masukkan tinggi: ");
        double tinggi = input.nextDouble();

        input.nextLine();

        HitungSegitiga s = new HitungSegitiga(alas, tinggi);

        System.out.println("Luas segitiga: " + s.hitungLuas());
    }
}