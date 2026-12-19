import java.util.Stack;

public class RemoteControl {
    private Stack<Command> riwayat = new Stack<>();

    public void tekanTombol(Command command) {
        command.execute();
        riwayat.push(command);
    }

    public void tekanUndo() {
        if (riwayat.isEmpty()) {
            System.out.println("Tidak ada perintah untuk dibatalkan");
        } else {
            Command terakhir = riwayat.pop();
            System.out.print("Undo: ");
            terakhir.undo();
        }
    }
}
