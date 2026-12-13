package TugasP10;

public class Komik extends Produk {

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