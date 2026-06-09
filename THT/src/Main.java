import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SistemReservasi reservasi = new SistemReservasi();

        boolean berjalan = true;
        while (berjalan) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Lihat Jadwal Kereta");
            System.out.println("2. Pesan Tiket");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");

            try {
                int pilihan = scanner.nextInt();
                scanner.nextLine();

                switch (pilihan) {
                    case 1:
                        System.out.println("\n--- JADWAL KERETA ---");
                        System.out.printf("| %-6s | %-15s | %-10s | %-12s | %-12s |%n",
                                "Kode", "Nama", "Rute", "Sisa Ekonomi", "Sisa Bisnis");
                        System.out.println("|--------|-----------------|------------|--------------|--------------|");
                        for (Kereta k : reservasi.getDaftarKereta().values()) {
                            System.out.printf("| %-6s | %-15s | %-10s | %-12d | %-12d |%n",
                                    k.getKode(), k.getNama(), k.getRute(),
                                    k.getSisaKursiEkonomi(), k.getSisaKursiBisnis());
                        }
                        break;

                    case 2:
                        System.out.print("Masukkan kode kereta: ");
                        String kode = scanner.nextLine();

                        System.out.print("Masukkan NIK penumpang: ");
                        String nik = scanner.nextLine();

                        System.out.print("Masukkan nama penumpang: ");
                        String nama = scanner.nextLine();

                        System.out.println("Pilih jenis kursi:");
                        System.out.println("1. EKONOMI (Rp" + JenisKursi.HARGA_EKONOMI + ")");
                        System.out.println("2. BISNIS (Rp" + JenisKursi.HARGA_BISNIS + ")");
                        System.out.print("Pilih: ");
                        int pilihanKursi;

                        String jenisKursi;
                        try {
                            pilihanKursi = scanner.nextInt();
                            scanner.nextLine();
                            if (pilihanKursi == 1) {
                                jenisKursi = JenisKursi.EKONOMI;
                            } else if (pilihanKursi == 2) {
                                jenisKursi = JenisKursi.BISNIS;
                            } else {
                                System.out.println("Error: Pilihan jenis kursi tidak valid!");
                                break;
                            }
                        } catch (InputMismatchException e) {
                            scanner.nextLine();
                            System.out.println("Error: Pilihan harus berupa angka!");
                            break;
                        }

                        System.out.print("Masukkan jumlah tiket: ");
                        try {
                            int jumlah = Integer.parseInt(scanner.nextLine());
                            reservasi.pesanTiket(kode, nik, nama, jumlah, jenisKursi);
                        } catch (NumberFormatException e) {
                            System.out.println("Error: Jumlah tiket harus berupa angka!");
                        } catch (DataPenumpangTidakValidException e) {
                            System.out.println("Error: " + e.getMessage());
                        } catch (RuteTidakDitemukanException e) {
                            System.out.println("Error: " + e.getMessage());
                        } catch (TiketHabisException e) {
                            System.out.println("Error: " + e.getMessage());
                            System.out.println("Kereta : " + e.getNamaKereta());
                            System.out.println("Sisa   : " + e.getSisaKursi() + " kursi");
                        }
                        break;

                    case 3:
                        berjalan = false;
                        break;

                    default:
                        System.out.println("Pilihan tidak valid. Masukkan angka 1-3.");
                }

            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println("Error: Input menu harus berupa angka!");
            } finally {
                if (!berjalan) {
                    System.out.println("\nTerima kasih telah menggunakan JAVA EXPRESS. Sampai jumpa!");
                    scanner.close();
                }
            }
        }
    }
}