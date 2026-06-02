import java.util.*;

public class InputMenu {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        int[] menu = new int[3];

        for (int i = 0; i < 4; i++) {
            try {
                System.out.print("Masukkan harga menu ke-" + (i + 1) + ": ");
                menu[i] = input.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Harga menu harus berupa angka!");
                input.nextLine();
                i--;
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Memori penuh");
                break;
            }
        }

        System.out.println("Daftar Menu");
        for (int i = 0; i < menu.length; i++) {
            System.out.println("Harga menu ke-" + (i + 1) + ": " + menu[i]);
        }

    }
}
