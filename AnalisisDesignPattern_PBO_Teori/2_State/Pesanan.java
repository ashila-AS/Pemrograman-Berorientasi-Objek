public class Pesanan {
    private String id;
    private StatusPesanan status;

    public Pesanan(String id) {
        this.id = id;
        this.status = new StatusBaru();
    }

    public void setStatus(StatusPesanan status) {
        this.status = status;
    }

    public StatusPesanan getStatus() {
        return status;
    }

    public String getId() {
        return id;
    }

    public void bayar() {
        status.bayar(this);
    }

    public void kirim() {
        status.kirim(this);
    }

    public void terima() {
        status.terima(this);
    }
}
