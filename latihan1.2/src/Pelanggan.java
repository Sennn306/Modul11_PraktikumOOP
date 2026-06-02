public class Pelanggan {
    int stokKopi = 5;

    public void daftarMember(int umur) {
        if (umur < 17) {
            throw new IllegalArgumentException(
                    "Maaf, umur Anda belum mencukupi untuk menjadi Member VIP");
        }
    }

    public void pesanKopi(int jumlahPesanan) {
        if (jumlahPesanan > stokKopi) {
            // Lemparkan custom exception jika stok tidak cukup
            throw new KopiHabisException("Stok kopi tidak mencukupi!");
        }

        // Jika stok cukup, kurangi stok
        stokKopi -= jumlahPesanan;
        System.out.println("Pesanan berhasil! " + jumlahPesanan +
                " gelas kopi telah disiapkan.");
        System.out.println("Sisa stok kopi: " + stokKopi + " gelas.");
    }
}