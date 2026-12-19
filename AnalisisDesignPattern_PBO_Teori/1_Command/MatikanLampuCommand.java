public class MatikanLampuCommand implements Command {
    private Lampu lampu;

    public MatikanLampuCommand(Lampu lampu) {
        this.lampu = lampu;
    }

    @Override
    public void execute() {
        lampu.matikan();
    }

    @Override
    public void undo() {
        lampu.nyalakan();
    }
}
