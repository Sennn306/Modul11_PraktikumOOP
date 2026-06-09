import java.util.*;

public class SistemReservasi {
    private Map<String, Kereta> daftarKereta;

    public SistemReservasi() {
        daftarKereta = new HashMap<>();
        daftarKereta.put("K01", new Kereta("K01", "Argo Bromo", "JKT - SBY", 50));
        daftarKereta.put("K02", new Kereta("K02", "Parahyangan", "JKT - BDG", 15));
        daftarKereta.put("K03", new Kereta("K03", "Bali Express", "JKT - DEN", 30));
    }

    public Map<String, Kereta> getDaftarKereta() {
        return daftarKereta;
    }

    public void pesanTiket(String kodeKereta, String nik, String namaPenumpang, int jumlahTiket, String jenisKursi)
            throws RuteTidakDitemukanException, TiketHabisException {

        if (nik.length() != 16) {
            throw new DataPenumpangTidakValidException(
                    "NIK tidak valid! Panjang NIK harus tepat 16 karakter.");
        }

        boolean semuaAngka = true;
        for (char c : nik.toCharArray()) {
            if (!Character.isDigit(c)) {
                semuaAngka = false;
                break;
            }
        }

        if (!semuaAngka) {
            throw new DataPenumpangTidakValidException(
                    "NIK tidak valid! NIK tidak boleh mengandung huruf.");
        }

        Kereta kereta = daftarKereta.get(kodeKereta);

        if (kereta == null) {
            throw new RuteTidakDitemukanException(
                    "Kode kereta '" + kodeKereta + "' tidak ditemukan.");
        }

        if (jumlahTiket > kereta.getSisaKursi(jenisKursi)) {
            throw new TiketHabisException(
                    "Tiket tidak mencukupi!",
                    kereta.getNama(),
                    kereta.getSisaKursi(jenisKursi));
        }

        kereta.kurangiKursi(jenisKursi, jumlahTiket);
        int totalHarga = jumlahTiket
                * (jenisKursi.equals(JenisKursi.EKONOMI) ? JenisKursi.HARGA_EKONOMI : JenisKursi.HARGA_BISNIS);

        System.out.println("Pemesanan berhasil!");
        System.out.println("Penumpang : " + namaPenumpang);
        System.out.println("Kereta    : " + kereta.getNama() + " (" + kereta.getRute() + ")");
        System.out.println("Jenis     : " + jenisKursi);
        System.out.println("Jumlah    : " + jumlahTiket + " tiket");
        System.out.println("Total     : Rp" + totalHarga);
        System.out.println("Sisa kursi: " + kereta.getSisaKursi(jenisKursi));
    }
}