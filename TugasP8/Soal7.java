package TugasP8;

public class Soal7 {

    public void Barisan(int angka[]) {
        angka[0] = 6;

        for (int i = 1; i < angka.length; i++) {
            angka[i] = angka[i - 1] * 2;
        }
    }

    public void jalankan() {
        System.out.println("=== Soal 7: Pass-by-References ===");

        int angka[] = new int[5];

        Barisan(angka);

        System.out.print("Barisan angka: ");

        for (int i = 0; i < angka.length; i++) {
            System.out.print(angka[i]);

            if (i < angka.length - 1) {
                System.out.print(", ");
            }
        }

        System.out.println();
    }
}
