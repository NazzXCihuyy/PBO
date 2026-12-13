package TugasP10;

public class Soal5 {

    public void jalankan() {
        System.out.println("=== Soal 5: Setter dan Getter ===");

        Komik komik = new Komik(139, "One Piece", "Eiichiro Oda");
        Games games = new Games(250, "Minecraft", "Markus Persson");

        komik.setJudul("Shingeki No Kyojin");
        komik.setPenulis("Hajime Isayama");

        games.setJudul("Monster Hunter : World");
        games.setPenulis("Capcom");

        komik.getInfoProduk();

        System.out.println();

        games.getInfoProduk();
    }
}