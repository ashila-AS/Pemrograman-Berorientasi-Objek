public class Truk implements Kendaraan {
    @Override
    public String getJenis() {
        return "Truk";
    }

    @Override
    public void jalankan() {
        System.out.println("Truk mengangkut barang dalam jumlah besar");
    }
}
