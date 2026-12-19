public class Main {
    public static void main(String[] args) {
        System.out.println("=== Merakit Komputer Gaming ===");
        KomputerBuilder builderGaming = new KomputerGamingBuilder();
        KomputerDirector direkturGaming = new KomputerDirector(builderGaming);
        Komputer gaming = direkturGaming.rakit();
        gaming.tampilkanSpesifikasi();

        System.out.println();

        System.out.println("=== Merakit Komputer Kantor ===");
        KomputerBuilder builderKantor = new KomputerKantorBuilder();
        KomputerDirector direkturKantor = new KomputerDirector(builderKantor);
        Komputer kantor = direkturKantor.rakit();
        kantor.tampilkanSpesifikasi();
    }
}
