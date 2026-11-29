package TugasP8;

import java.util.Scanner;

class Kasir {

    private double hargaBarang;
    private int jumlahBarang;
    private double diskon;

    public Kasir(double hargaBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = 1;
        this.diskon = 0;
    }

    public Kasir(double hargaBarang, int jumlahBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = 0;
    }

    public Kasir(double hargaBarang, int jumlahBarang, double diskon) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = diskon;
    }

    public double hitungTotal() {
        double total = hargaBarang * jumlahBarang;
        return total - (total * diskon / 100);
    }
}

public class Soal4 {

    public void jalankan(Scanner input) {
        System.out.println("=== Soal 4: Program Kasir ===");

        System.out.println("1. Harga barang");
        System.out.println("2. Harga dan jumlah barang");
        System.out.println("3. Harga, jumlah barang, dan diskon");

        System.out.print("Pilih: ");
        int pilihan = input.nextInt();

        Kasir transaksi;

        switch (pilihan) {
            case 1: {
                System.out.print("Masukkan harga barang: ");
                double harga = input.nextDouble();

                transaksi = new Kasir(harga);
                break;
            }
            case 2: {
                System.out.print("Masukkan harga barang: ");
                double harga = input.nextDouble();

                System.out.print("Masukkan jumlah barang: ");
                int jumlah = input.nextInt();

                transaksi = new Kasir(harga, jumlah);
                break;
            }
            case 3: {
                System.out.print("Masukkan harga barang: ");
                double harga = input.nextDouble();

                System.out.print("Masukkan jumlah barang: ");
                int jumlah = input.nextInt();

                System.out.print("Masukkan diskon (%): ");
                double diskon = input.nextDouble();

                transaksi = new Kasir(harga, jumlah, diskon);
                break;
            }
            default:
                System.out.println("Pilihan tidak tersedia.");
                input.nextLine();
                return;
        }

        input.nextLine();

        System.out.println("Total harga: " + transaksi.hitungTotal());
    }
}
