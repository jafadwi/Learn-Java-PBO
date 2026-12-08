package semester3;
import java.util.Scanner;
public class lingkaran {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        
        System.out.print("Masukan jari jari =");
        double jarijari = input.nextDouble();
        
        double keliling = 2 * Math.PI * jarijari;
        
        System.out.println("Keliling lingkaran = " + keliling);
        
    }
}