package TugasP9;

class Produk {

    protected String judul;
    protected String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
}

class Komik extends Produk {

    private int jumlahHalaman;

    public Komik(String judul, String penulis) {
        super(judul, penulis);
    }

    public Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    public void getInfoProduk() {
        System.out.println("Jenis: Komik");
        System.out.println("Judul: " + judul);
        System.out.println("Penulis: " + penulis);

        if (jumlahHalaman > 0) {
            System.out.println("Jumlah halaman: " + jumlahHalaman);
        }
    }
}

class Games extends Produk {

    private int waktuMain;

    public Games(String judul, String penulis) {
        super(judul, penulis);
    }

    public Games(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    public void getInfoProduk() {
        System.out.println("Jenis: Games");
        System.out.println("Judul: " + judul);
        System.out.println("Penulis: " + penulis);

        if (waktuMain > 0) {
            System.out.println("Waktu main: " + waktuMain + " jam");
        }
    }
}

public class Soal5 {

    public void jalankanSoal5() {
        System.out.println("=== Soal 5: Informasi Produk ===");

        Komik komik = new Komik("Shingeki No Kyojin", "Hajime Isayama");
        Games games = new Games("Minecraft", "Markus Persson");

        komik.getInfoProduk();

        System.out.println();

        games.getInfoProduk();
    }

    public void jalankanSoal6() {
        System.out.println("=== Soal 6: Informasi Produk ===");

        Komik komik = new Komik(139, "Shingeki No Kyojin", "Hajime Isayama");
        Games games = new Games(250, "Monster Hunter : World", "Capcom");

        komik.getInfoProduk();

        System.out.println();

        games.getInfoProduk();
    }
}