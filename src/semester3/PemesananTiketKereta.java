package semester3;
import java.util.InputMismatchException;
import java.util.Scanner;

public class PemesananTiketKereta {

    static int getHarga(int pilih) {
        if (pilih == 1) {
            return 100000;
        } else if (pilih == 2) {
            return 200000;
        } else if (pilih == 3) {
            return 300000;
        } else {
            return 0;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            System.out.println("1. Bandung    = 100000");
            System.out.println("2. Yogyakarta = 200000");
            System.out.println("3. Surabaya   = 300000");
            System.out.print("Pilih tujuan : ");
            int harga = getHarga(input.nextInt());

            if (harga == 0) {
                System.out.println("Pilihan tidak ada");
            } else {
                System.out.print("Jumlah tiket : ");
                int jumlah = input.nextInt();

                if (jumlah <= 0) {
                    throw new IllegalArgumentException("Jumlah tiket harus lebih dari 0");
                }

                System.out.println("1. Ekonomi");
                System.out.println("2. Bisnis (+ 25000)");
                System.out.println("3. Eksekutif (+ 50000)");
                System.out.print("Pilih kelas : ");
                int kelas = input.nextInt();

                Tiket tiket;
                if (kelas == 2) {
                    tiket = new TiketBisnis(harga, jumlah);
                } else if (kelas == 3) {
                    tiket = new TiketEksekutif(harga, jumlah);
                } else {
                    tiket = new Tiket(harga, jumlah);
                }

                System.out.println("Total bayar : " + tiket.hitungTotal());
            }
        } catch (InputMismatchException e) {
            System.out.println("Input harus berupa angka");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            input.close();
            System.out.println("Program selesai");
        }
    }
}