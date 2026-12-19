public class NyalakanKipasCommand implements Command {
    private Kipas kipas;

    public NyalakanKipasCommand(Kipas kipas) {
        this.kipas = kipas;
    }

    @Override
    public void execute() {
        kipas.nyalakan();
    }

    @Override
    public void undo() {
        kipas.matikan();
    }
}
