package semester3;

public class TiketBisnis extends Tiket {

    public TiketBisnis(int harga, int jumlah) {
        super(harga, jumlah);
    }

    @Override
    public int hitungTotal() {
        return super.hitungTotal() + 25000;
    }
}