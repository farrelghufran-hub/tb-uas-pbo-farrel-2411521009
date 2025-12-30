package model;

public class Rental {

    private String kode;
    private String nama;
    private String noHp;
    private String alamat;
    private String jenis;
    private int tarif;

    // CONSTRUCTOR YANG DIPANGGIL DARI MainApp
    public Rental(String kode, String nama, String noHp,
                  String alamat, String jenis, int tarif) {
        this.kode = kode;
        this.nama = nama;
        this.noHp = noHp;
        this.alamat = alamat;
        this.jenis = jenis;
        this.tarif = tarif;
    }

    // ===== GETTER =====
    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public String getNoHp() {
        return noHp;
    }

    public String getAlamat() {
        return alamat;
    }

    public String getJenis() {
        return jenis;
    }

    public int getTarif() {
        return tarif;
    }
}
