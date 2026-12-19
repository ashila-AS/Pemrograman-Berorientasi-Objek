public class ToppingPangsit extends ToppingDecorator {
    public ToppingPangsit(Pesanan pesanan) {
        super(pesanan);
    }

    @Override
    public String getDeskripsi() {
        return pesanan.getDeskripsi() + " + Pangsit";
    }

    @Override
    public int getHarga() {
        return pesanan.getHarga() + 3000;
    }
}
