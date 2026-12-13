package TugasP10;

public class Games extends Produk {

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