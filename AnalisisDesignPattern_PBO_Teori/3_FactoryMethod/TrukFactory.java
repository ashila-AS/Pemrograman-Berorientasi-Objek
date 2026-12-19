public class TrukFactory extends KendaraanFactory {
    @Override
    public Kendaraan buatKendaraan() {
        return new Truk();
    }
}
