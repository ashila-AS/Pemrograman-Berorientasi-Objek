public class Mobil implements Kendaraan {
    @Override
    public String getJenis() {
        return "Mobil";
    }

    @Override
    public void jalankan() {
        System.out.println("Mobil melaju di jalan raya dengan 4 roda");
    }
}
