public class MotorFactory extends KendaraanFactory {
    @Override
    public Kendaraan buatKendaraan() {
        return new Motor();
    }
}
