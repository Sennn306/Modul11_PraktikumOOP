public class Kereta {
    private String kode;
    private String nama;
    private String rute;
    private int sisaKursiEkonomi;
    private int sisaKursiBisnis;

    public Kereta(String kode, String nama, String rute, int kapasitas) {
        this.kode = kode;
        this.nama = nama;
        this.rute = rute;
        this.sisaKursiEkonomi = kapasitas;
        this.sisaKursiBisnis = kapasitas;
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public String getRute() {
        return rute;
    }

    public int getSisaKursiEkonomi() {
        return sisaKursiEkonomi;
    }

    public int getSisaKursiBisnis() {
        return sisaKursiBisnis;
    }

    public void kurangiKursi(String jenisKursi, int jumlah) {
        if (jenisKursi.equals(JenisKursi.EKONOMI)) {
            sisaKursiEkonomi -= jumlah;
        } else {
            sisaKursiBisnis -= jumlah;
        }
    }

    public int getSisaKursi(String jenisKursi) {
        if (jenisKursi.equals(JenisKursi.EKONOMI)) {
            return sisaKursiEkonomi;
        } else {
            return sisaKursiBisnis;
        }
    }
}