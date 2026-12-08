package TugasP9;

class Hewans {

    public void tampilkan() {
        System.out.println("Macam-macam hewan:");
    }
}

class BerkakiDua extends Hewans {

    public void tampilkan() {
        System.out.println("- Hewan berkaki dua");
        System.out.println("  Contoh: kangguru, ayam, bebek, dll");
    }
}

class BerkakiEnam extends Hewans {

    public void tampilkan() {
        System.out.println("- Hewan berkaki enam");
        System.out.println(" capung, nyamuk, kupu-kupu, dll");
    }
}

class BerkakiEmpat extends Hewans {

    public void tampilkan() {
        System.out.println("- Hewan berkaki empat");
        System.out.println("  Contoh: kucing, anjing, kuda, dll");
    }
}

class BerkakiDelapan extends Hewans {

    public void tampilkan() {
        System.out.println("- Hewan berkaki delapan");
        System.out.println("  kepiting, belalang, dll");
    }
}

public class Soal1 {

    public void jalankan() {
        System.out.println("=== Soal 1: Pewarisan Hewan ===");

        Hewans hewan1 = new BerkakiDua();
        Hewans hewan2 = new BerkakiEnam();
        Hewans hewan3 = new BerkakiEmpat();
        Hewans hewan4 = new BerkakiDelapan();

        System.out.println("Macam-macam hewan:");

        hewan1.tampilkan();
        hewan2.tampilkan();
        hewan3.tampilkan();
        hewan4.tampilkan();
    }
}