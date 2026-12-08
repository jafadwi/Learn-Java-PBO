package semester3;
import java.util.Scanner;
public class BelajarKasir{
    static double hitungBayar(int total, int member){
        if (member == 1){
            return total - (total * 0.25);
        }else{
            return total;     
        }
    }
    public static void main(String[]args){
        Scanner input = new Scanner (System.in);
        
        System.out.print("Harga barang :");
        int harga = input.nextInt();
        
        System.out.print("Jumlah barang : ");
        int jumlah = input.nextInt();
        
        System.out.print("ada member (Jika iya 1, jika tidak ketik 2) ?");
        int member = input.nextInt();
        
        int total = harga * jumlah;
        double bayar = hitungBayar (total, member);
        
        System.out.println("total :"+total);
        System.out.println("bayar : "+bayar);
        
    }
}