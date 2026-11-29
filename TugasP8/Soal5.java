package TugasP8;

class PersegiPanjang {

    private double panjang;
    private double lebar;

    public PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    public double hitungLuas() {
        return panjang * lebar;
    }
}

public class Soal5 {

    public double luasHitam(PersegiPanjang luar, PersegiPanjang dalam) {
        return luar.hitungLuas() - dalam.hitungLuas();
    }

    public void jalankan() {
        System.out.println("=== Soal 5: Luas Bidang Hitam ===");

        PersegiPanjang luar = new PersegiPanjang(10, 5);
        PersegiPanjang dalam = new PersegiPanjang(8, 4);

        double luas = luasHitam(luar, dalam);

        System.out.println("Luas persegi panjang luar: " + luar.hitungLuas());
        System.out.println("Luas persegi panjang dalam: " + dalam.hitungLuas());
        System.out.println("Luas bidang hitam: " + luas);
    }
}