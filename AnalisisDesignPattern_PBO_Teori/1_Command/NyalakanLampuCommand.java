public class NyalakanLampuCommand implements Command {
    private Lampu lampu;

    public NyalakanLampuCommand(Lampu lampu) {
        this.lampu = lampu;
    }

    @Override
    public void execute() {
        lampu.nyalakan();
    }

    @Override
    public void undo() {
        lampu.matikan();
    }
}
