public class Main {
    public static void main(String[] args) {
        Lampu lampu = new Lampu();
        Kipas kipas = new Kipas();

        Command nyalakanLampu = new NyalakanLampuCommand(lampu);
        Command matikanLampu = new MatikanLampuCommand(lampu);
        Command nyalakanKipas = new NyalakanKipasCommand(kipas);

        RemoteControl remote = new RemoteControl();

        System.out.println("=== Menekan tombol remote ===");
        remote.tekanTombol(nyalakanLampu);
        remote.tekanTombol(nyalakanKipas);
        remote.tekanTombol(matikanLampu);

        System.out.println("=== Membatalkan perintah (undo) ===");
        remote.tekanUndo();
        remote.tekanUndo();
        remote.tekanUndo();
        remote.tekanUndo();
    }
}
