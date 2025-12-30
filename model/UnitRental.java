package model;

public class UnitRental {

    protected String kode;
    protected String jenis;
    protected int tarifPerJam;

    public UnitRental(String kode, String jenis, int tarifPerJam) {
        this.kode = kode;
        this.jenis = jenis;
        this.tarifPerJam = tarifPerJam;
    }

    public String getKode() {
        return kode;
    }

    public String getJenis() {
        return jenis;
    }

    public int getTarifPerJam() {
        return tarifPerJam;
    }
}
