public class Komputer {
    private String processor;
    private String ram;
    private String storage;
    private String gpu;

    public void setProcessor(String processor) {
        this.processor = processor;
    }

    public void setRam(String ram) {
        this.ram = ram;
    }

    public void setStorage(String storage) {
        this.storage = storage;
    }

    public void setGpu(String gpu) {
        this.gpu = gpu;
    }

    public void tampilkanSpesifikasi() {
        System.out.println("Processor : " + processor);
        System.out.println("RAM       : " + ram);
        System.out.println("Storage   : " + storage);
        System.out.println("GPU       : " + gpu);
    }
}
