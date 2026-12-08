package TugasP9;

class Hewan {

    protected String nama;

    public Hewan(String nama) {
        this.nama = nama;
    }

    public void makan() {
        System.out.println(nama + " sedang makan.");
    }
}

class Kucing extends Hewan {

    public Kucing(String nama) {
        super(nama);
    }

    public String display() {
        return nama;
    }
}

public class Soal4 {

    public void jalankan() {
        System.out.println("=== Soal 4: Class Hewan dan Kucing ===");

        Kucing k = new Kucing("Miko");

        System.out.println("Nama hewan: " + k.display());

        k.makan();
    }
}