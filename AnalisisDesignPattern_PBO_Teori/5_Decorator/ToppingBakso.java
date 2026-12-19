public class ToppingBakso extends ToppingDecorator {
    public ToppingBakso(Pesanan pesanan) {
        super(pesanan);
    }

    @Override
    public String getDeskripsi() {
        return pesanan.getDeskripsi() + " + Bakso";
    }

    @Override
    public int getHarga() {
        return pesanan.getHarga() + 5000;
    }
}
