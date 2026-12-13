package TugasP10;

public class Soal4 {

    public void jalankan() {
        System.out.println("=== Soal 4: Hak Akses Turunan ===");

        Komik komik = new Komik(120, "One Piece", "Eiichiro Oda");
        Games games = new Games(5, "Minecraft", "Markus Persson");

        komik.getInfoProduk();

        System.out.println();

        games.getInfoProduk();
    }
}