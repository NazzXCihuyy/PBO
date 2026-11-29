package TugasP8;

import java.util.Scanner;

class RataRata {

    private double hasil;

    public RataRata(double hasil) {
        this.hasil = hasil;
    }

    public void tampilkan() {
        System.out.println("Rata-rata: " + hasil);
    }
}

class DataNilai {

    private double[] nilai;

    public DataNilai(double[] nilai) {
        this.nilai = nilai;
    }

    public RataRata hitung() {
        double total = 0;

        for (int i = 0; i < nilai.length; i++) {
            total = total + nilai[i];
        }

        double rr = total / nilai.length;

        return new RataRata(rr);
    }
}

public class Soal6 {

    public void jalankan(Scanner input) {
        System.out.println("=== Soal 6: Menghitung Rata-rata ===");

        System.out.print("Masukkan jumlah nilai: ");
        int jumlah = input.nextInt();

        if (jumlah <= 0) {
            System.out.println("Jumlah nilai harus lebih dari 0.");
            input.nextLine();
            return;
        }

        double[] nilai = new double[jumlah];

        for (int i = 0; i < jumlah; i++) {
            System.out.print("Masukkan nilai ke-" + (i + 1) + ": ");
            nilai[i] = input.nextDouble();
        }

        input.nextLine();

        DataNilai data = new DataNilai(nilai);

        RataRata hasil = data.hitung();

        hasil.tampilkan();
    }
}
