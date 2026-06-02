import java.util.*;

public class Kalkulator {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Masukkan angka pertama (pembilang): ");
            int pembilang = scanner.nextInt();

            System.out.print("Masukkan angka kedua (penyebut): ");
            int penyebut = scanner.nextInt();

            int hasil = pembilang / penyebut;
            System.out.println(pembilang + " / " + penyebut + " = " + hasil);
        } catch (ArithmeticException e) {
            // Tangani pembagian dengan nol
            System.out.println("  Anda memasukkan angka 0 sebagai penyebut");
            System.out.println("  Pembagian dengan nol tidak valid");
        } catch (InputMismatchException e) {
            // Tangani input non-numerik
            System.out.println("  Input tidak valid");
            System.out.println("  Program hanya menerima input berupa angka");
        } finally {
            scanner.close();
            System.out.println("\nProses kalkulasi selesai dan resource memori telah dibersihkan.");
        }
    }
}
