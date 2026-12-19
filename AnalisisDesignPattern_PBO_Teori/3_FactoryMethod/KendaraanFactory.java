public abstract class KendaraanFactory {
    public abstract Kendaraan buatKendaraan();

    public void kirimKendaraan() {
        Kendaraan kendaraan = buatKendaraan();
        System.out.println("Pabrik membuat: " + kendaraan.getJenis());
        kendaraan.jalankan();
    }
}
