package TugasP10;

public class Soal6 {

    public void jalankan() {
        System.out.println("=== Soal 6: Abstract Class ===");

        Komik komik = new Komik(139, "Shingeki No Kyojin", "Hajime Isayama");
        Games games = new Games(250, "Monster Hunter : World", "Capcom");

        komik.getInfoProduk();

        System.out.println();

        games.getInfoProduk();
    }
}