public class ToppingTelur extends ToppingDecorator {
    public ToppingTelur(Pesanan pesanan) {
        super(pesanan);
    }

    @Override
    public String getDeskripsi() {
        return pesanan.getDeskripsi() + " + Telur";
    }

    @Override
    public int getHarga() {
        return pesanan.getHarga() + 4000;
    }
}
