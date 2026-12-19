public abstract class ToppingDecorator implements Pesanan {
    protected Pesanan pesanan;

    public ToppingDecorator(Pesanan pesanan) {
        this.pesanan = pesanan;
    }

    @Override
    public String getDeskripsi() {
        return pesanan.getDeskripsi();
    }

    @Override
    public int getHarga() {
        return pesanan.getHarga();
    }
}
