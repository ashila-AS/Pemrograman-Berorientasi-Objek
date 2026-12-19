public class KomputerDirector {
    private KomputerBuilder builder;

    public KomputerDirector(KomputerBuilder builder) {
        this.builder = builder;
    }

    public Komputer rakit() {
        builder.buatProcessor();
        builder.buatRam();
        builder.buatStorage();
        builder.buatGpu();
        return builder.getHasil();
    }
}
