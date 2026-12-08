package semester3;

public class TiketEksekutif extends Tiket{
    
    public TiketEksekutif (int harga, int jumlah){
        super (harga, jumlah);
    }
    
    @Override
 public int hitungTotal(){
     return super.hitungTotal();
 }
}