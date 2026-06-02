public class Main {
    public static void main(String[] args) {

        AkunBank nasabah = new AkunBank(937841, 5000000); // Saldo 5 juta
        AkunBank tujuan = new AkunBank(937842, 0); // Saldo 0

        System.out.println("Nomor Rekening: " + nasabah.getNomorRekening());
        System.out.println("Saldo Awal    : Rp " + nasabah.getSaldo());
        System.out.println();

        try {
            System.out.println("Tarik Pertama: 3jt");
            nasabah.tarikTunai(3000000);
            System.out.println();

            System.out.println("Tarik Kedua: 2jt");
            nasabah.tarikTunai(2000000);
            System.out.println();

            System.out.println("Tarik Ketiga: 1jt (Gagal)");
            nasabah.tarikTunai(1000000);

        } catch (SaldoTidakMencukupiException e) {
            System.out.println("GAGAL: " + e.getMessage());
            System.out.println();
        }

        System.out.println("Isi Ulang Dulu Saldo: 15jt");
        nasabah.setSaldo(15000000);
        System.out.println("Saldo sekarang: Rp " + nasabah.getSaldo());
        System.out.println();

        try {
            System.out.println("Uji transfer pertama: 5jt");
            nasabah.transfer(tujuan, 5000000);
            System.out.println();

            System.out.println("Uji transfer kedua: 8jt (Gagal)");
            nasabah.transfer(tujuan, 8000000);

        } catch (SaldoTidakMencukupiException e) {
            System.out.println("ERROR SALDO: " + e.getMessage());

        } catch (BatasTransferHarian e) {
            System.out.println("ERROR BATAS: " + e.getMessage());

        } finally {
            System.out.println("Sesi transaksi ATM anda telah diakhiri, terimakasih");
        }
    }
}