public class Motor implements Kendaraan {
    @Override
    public String getJenis() {
        return "Motor";
    }

    @Override
    public void jalankan() {
        System.out.println("Motor melaju menyalip kemacetan dengan 2 roda");
    }
}
