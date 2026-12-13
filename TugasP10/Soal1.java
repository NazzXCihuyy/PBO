package TugasP10;

import java.util.Scanner;

class Bentuk {

    public double luas() {
        return 0;
    }
}

class PersegiPanjang extends Bentuk {

    private double panjang;
    private double lebar;

    public PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    public double luas() {
        return panjang * lebar;
    }
}

class BujurSangkar extends Bentuk {

    private double sisi;

    public BujurSangkar(double sisi) {
        this.sisi = sisi;
    }

    public double luas() {
        return sisi * sisi;
    }
}

class Segitiga extends Bentuk {

    private double alas;
    private double tinggi;

    public Segitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }

    public double luas() {
        return 0.5 * alas * tinggi;
    }
}

class Lingkaran extends Bentuk {

    private double jariJari;

    public Lingkaran(double jariJari) {
        this.jariJari = jariJari;
    }

    public double luas() {
        return 3.14 * jariJari * jariJari;
    }
}

public class Soal1 {

    public void jalankan(Scanner input) {
        System.out.println("=== Soal 1: Menghitung Luas Bentuk ===");

        System.out.print("Masukkan panjang persegi panjang: ");
        double panjang = input.nextDouble();

        System.out.print("Masukkan lebar persegi panjang: ");
        double lebar = input.nextDouble();

        System.out.print("Masukkan sisi bujur sangkar: ");
        double sisi = input.nextDouble();

        System.out.print("Masukkan alas segitiga: ");
        double alas = input.nextDouble();

        System.out.print("Masukkan tinggi segitiga: ");
        double tinggi = input.nextDouble();

        System.out.print("Masukkan jari-jari lingkaran: ");
        double jariJari = input.nextDouble();

        input.nextLine();

        Bentuk persegi = new PersegiPanjang(panjang, lebar);
        Bentuk bujur = new BujurSangkar(sisi);
        Bentuk segitiga = new Segitiga(alas, tinggi);
        Bentuk lingkaran = new Lingkaran(jariJari);

        System.out.println("\nHasil Perhitungan:");
        System.out.println("Luas Persegi Panjang: " + persegi.luas());
        System.out.println("Luas Bujur Sangkar: " + bujur.luas());
        System.out.println("Luas Segitiga: " + segitiga.luas());
        System.out.println("Luas Lingkaran: " + lingkaran.luas());
    }
}