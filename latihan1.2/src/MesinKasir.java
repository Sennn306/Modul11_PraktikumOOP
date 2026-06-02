public class MesinKasir {
    public void bayar(int totalBelanja, int uangDiberikan)

            throws UangKurangException {
        if (uangDiberikan < totalBelanja) {
            throw new UangKurangException("Pembayaran gagal!");
        }

        int kembalian = uangDiberikan - totalBelanja;
        System.out.println("Pembayaran berhasil!");

    }

    public void cetakStruk(boolean statusPrinter) throws Exception {
        if (!statusPrinter) {
            throw new Exception("Printer error: Kertas struk habis");
        }

    }
}
