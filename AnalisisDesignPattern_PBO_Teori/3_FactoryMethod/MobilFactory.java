public class MobilFactory extends KendaraanFactory {
    @Override
    public Kendaraan buatKendaraan() {
        return new Mobil();
    }
}
