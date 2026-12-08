package semester3;

public class Tiket{
    private int harga;
    private int jumlah;
    
    public Tiket (int harga, int jumlah){
        this.harga = harga;
        this.jumlah= jumlah;
    }
    public void setHarga (int harga){
    this.harga = harga;
}
    
    public void setJumlah(int jumlah){
        this.jumlah = jumlah;
    }
    
    public int getHarga(){
      return harga;
    }
    public int getJumlah(){
        return jumlah;
    }
    public int hitungTotal(){
        return harga * jumlah;
    }
}