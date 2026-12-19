public class StatusDikirim implements StatusPesanan {
    @Override
    public void bayar(Pesanan pesanan) {
        System.out.println("Gagal: pesanan sudah dibayar");
    }

    @Override
    public void kirim(Pesanan pesanan) {
        System.out.println("Gagal: pesanan sedang dalam pengiriman");
    }

    @Override
    public void terima(Pesanan pesanan) {
        System.out.println("Pesanan diterima pembeli");
        pesanan.setStatus(new StatusSelesai());
    }

    @Override
    public String getNama() {
        return "DIKIRIM";
    }
}
