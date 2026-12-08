package semester3;
import java.util.Scanner;
public class Kasir {
    static double hitungBayar(int total, int member) {
        if (member == 1) {
            return total - (total * 0.25); // member diskon 25%
        } else {
            return total; // non member harga normal
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Harga barang : ");
        int harga = input.nextInt();

        System.out.print("Jumlah barang : ");
        int jumlah = input.nextInt();

        System.out.print("Ada Member? (1 = Ya, 2 = Tidak) : ");
        int member = input.nextInt();

        int total = harga * jumlah;
        double bayar = hitungBayar(total, member);

        System.out.println("Total    : Rp" + total);
        System.out.println("Bayar    : Rp" + bayar);
    }
}
