public class StatusSelesai implements StatusPesanan {
    @Override
    public void bayar(Pesanan pesanan) {
        System.out.println("Gagal: pesanan sudah selesai");
    }

    @Override
    public void kirim(Pesanan pesanan) {
        System.out.println("Gagal: pesanan sudah selesai");
    }

    @Override
    public void terima(Pesanan pesanan) {
        System.out.println("Gagal: pesanan sudah selesai");
    }

    @Override
    public String getNama() {
        return "SELESAI";
    }
}
