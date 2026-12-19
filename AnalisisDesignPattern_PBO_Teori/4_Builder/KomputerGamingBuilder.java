public class KomputerGamingBuilder implements KomputerBuilder {
    private Komputer komputer = new Komputer();

    @Override
    public void buatProcessor() {
        komputer.setProcessor("Intel Core i9");
    }

    @Override
    public void buatRam() {
        komputer.setRam("32 GB DDR5");
    }

    @Override
    public void buatStorage() {
        komputer.setStorage("1 TB NVMe SSD");
    }

    @Override
    public void buatGpu() {
        komputer.setGpu("NVIDIA RTX 4080");
    }

    @Override
    public Komputer getHasil() {
        return komputer;
    }
}
