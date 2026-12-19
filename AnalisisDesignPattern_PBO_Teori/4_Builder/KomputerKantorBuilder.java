public class KomputerKantorBuilder implements KomputerBuilder {
    private Komputer komputer = new Komputer();

    @Override
    public void buatProcessor() {
        komputer.setProcessor("Intel Core i3");
    }

    @Override
    public void buatRam() {
        komputer.setRam("8 GB DDR4");
    }

    @Override
    public void buatStorage() {
        komputer.setStorage("256 GB SSD");
    }

    @Override
    public void buatGpu() {
        komputer.setGpu("Integrated Graphics");
    }

    @Override
    public Komputer getHasil() {
        return komputer;
    }
}
