package semester3;
import java.util.Scanner;
public class diskon {
public static void main (String[]agrs){
    Scanner input = new Scanner (System.in);
    
    System.out.print("Masukan total pembelian = ");
    double pembelian = input.nextDouble();
    
    if(pembelian>=40000){
    double diskon = pembelian * 15 / 100;
    double total = pembelian - diskon;
    
    System.out.println("diskon = "+ diskon);
System.out.println("total ="+ total);
}
else { 
    System.out.println("yahh kamu ga dapat diskon :(");
System.out.println("Total bayar = Rp "+ pembelian);

} 
}
}