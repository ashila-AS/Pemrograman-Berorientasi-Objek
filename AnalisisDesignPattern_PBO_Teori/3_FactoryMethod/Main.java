public class Main {
    public static void main(String[] args) {
        KendaraanFactory[] daftarPabrik = {
            new MobilFactory(),
            new MotorFactory(),
            new TrukFactory()
        };

        for (KendaraanFactory pabrik : daftarPabrik) {
            pabrik.kirimKendaraan();
            System.out.println();
        }
    }
}
