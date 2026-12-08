package semester3;
import java.util.Scanner;

public class KuisMudah {
    private String judul;
    private String penulis;
    private int tahunterbit;
    
public KuisMudah(String judul, String penulis, int tahunterbit){
    this.judul = judul;
    this.penulis = penulis;
    this.tahunterbit = tahunterbit;
}

public void tampilkaninfo(){
    Scanner input = new Scanner (System.in);
    System.out.println("=== Data Buku ===");
    System.out.println("Judul : "+ judul);
    System.out.println("Penulis: "+ penulis);
    System.out.println("Tahun Terbit: "+tahunterbit);
    System.out.println("");
}

public static void main(String[]args){
    KuisMudah b1 = new KuisMudah ("PKN", "Pak ahmad", 2024);
    KuisMudah b2 = new KuisMudah ("RPL", "Bu atun", 2025);
    
    b1.tampilkaninfo();
    b2.tampilkaninfo();
}
}