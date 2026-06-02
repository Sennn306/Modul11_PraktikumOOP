import java.util.*;

public class CafeSys {
    public static void main(String[] args) {
        Pelanggan pelanggan = new Pelanggan();
        MesinKasir kasir = new MesinKasir();

        int totalBelanja = 50000;
        int uangDiberikan = 30000;
        boolean statusPrinter = false;

        try {
            // Soal 3: Pesan kopi
            System.out.println("=== Pesan Kopi ===");
            pelanggan.pesanKopi(10);

            // Soal 4: Pembayaran
            System.out.println("\n=== Pembayaran ===");
            kasir.bayar(totalBelanja, uangDiberikan);

            // Soal 4: Cetak struk
            System.out.println("\n=== Cetak Struk ===");
            kasir.cetakStruk(statusPrinter);

        } catch (KopiHabisException e) {
            System.out.println("Error Kopi: " + e.getMessage());

        } catch (UangKurangException e) {
            System.out.println("Error Bayar: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Error Printer: " + e.getMessage());

        } finally {
            System.out.println("Terima kasih telah berkunjung ke Cafe Java Bean.");
            System.out.println("Program kasir ditutup.");
        }
    }
}