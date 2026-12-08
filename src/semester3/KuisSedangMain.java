package semester3;
import java.util.Scanner;

public class KuisSedangMain {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan NIM  : ");
        String nim = in.nextLine();
        System.out.print("Masukkan Nama : ");
        String nama = in.nextLine();
        System.out.print("Nilai Tugas   : ");
        int tugas = in.nextInt();
        System.out.print("Nilai UTS     : ");
        int uts = in.nextInt();
        System.out.print("Nilai UAS     : ");
        int uas = in.nextInt();

        KuisSedang m = new KuisSedang (nim, nama, tugas, uts, uas);
        System.out.println();
        m.tampilkanData();

    }
}