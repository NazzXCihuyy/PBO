package TugasP10;

class Kendaraan {

    protected String merk;

    public Kendaraan(String merk) {
        this.merk = merk;
    }

    public void informasi() {
        System.out.println("Merk: " + merk);
    }
}

class Mobil extends Kendaraan {

    private String nama;
    private String jenis;

    public Mobil(String merk, String nama, String jenis) {
        super(merk);
        this.nama = nama;
        this.jenis = jenis;
    }

    public void informasi() {
        System.out.println("=== Informasi Mobil ===");
        System.out.println("Merk: " + merk);
        System.out.println("Nama: " + nama);
        System.out.println("Jenis: " + jenis);
    }
}

class Pesawat extends Kendaraan {

    private String nama;
    private String jenis;

    public Pesawat(String merk, String nama, String jenis) {
        super(merk);
        this.nama = nama;
        this.jenis = jenis;
    }

    public void informasi() {
        System.out.println("=== Informasi Pesawat ===");
        System.out.println("Merk: " + merk);
        System.out.println("Nama: " + nama);
        System.out.println("Jenis: " + jenis);
    }
}

class KapalLaut extends Kendaraan {

    private String nama;
    private String jenis;

    public KapalLaut(String merk, String nama, String jenis) {
        super(merk);
        this.nama = nama;
        this.jenis = jenis;
    }

    public void informasi() {
        System.out.println("=== Informasi Kapal Laut ===");
        System.out.println("Merk: " + merk);
        System.out.println("Nama: " + nama);
        System.out.println("Jenis: " + jenis);
    }
}

public class Soal7 {

    public void jalankan() {
        System.out.println("=== Soal 7: Informasi Kendaraan ===");

        Mobil mobil = new Mobil("Toyota", "Avanza", "Mobil Keluarga");

        Pesawat pesawat = new Pesawat("Boeing", "Boeing 737", "Pesawat Penumpang");

        KapalLaut kapal = new KapalLaut("Pelni", "Kapal PELNI", "Kapal Penumpang");

        mobil.informasi();

        System.out.println();

        pesawat.informasi();

        System.out.println();

        kapal.informasi();
    }
}