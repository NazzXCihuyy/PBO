package TugasP10;

interface InformasiUniversitas {

    void tampilkanInformasi();
}

class Universitas implements InformasiUniversitas {

    private String namaUniversitas;
    private String alamat;
    private String telepon;
    private String provinsi;
    private String negara;

    public Universitas(String namaUniversitas, String alamat,
                       String telepon, String provinsi, String negara) {

        this.namaUniversitas = namaUniversitas;
        this.alamat = alamat;
        this.telepon = telepon;
        this.provinsi = provinsi;
        this.negara = negara;
    }

    public void tampilkanInformasi() {
        System.out.println("===== Data Universitas Cianjur =====");
        System.out.println("Nama Universitas : " + namaUniversitas);
        System.out.println("Alamat           : " + alamat);
        System.out.println("Telepon          : " + telepon);
        System.out.println("Provinsi         : " + provinsi);
        System.out.println("Negara           : " + negara);
    }
}

public class Soal2 {

    public void jalankan() {

        Universitas u = new Universitas(
                "Universitas Suryakancana",
                "Pasir Gede",
                "08123-3210-3123",
                "Jawa Barat",
                "Indonesia"
        );

        u.tampilkanInformasi();
    }
}