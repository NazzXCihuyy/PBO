package TugasP10;

public class Soal3 {

    public void jalankan() {
        System.out.println("=== Soal 3: Method Overriding ===");

        Komik komik = new Komik(120, "One Piece", "Eiichiro Oda");
        Games games = new Games(5, "Minecraft", "Markus Persson");

        komik.getInfoProduk();

        System.out.println();

        games.getInfoProduk();
    }
}