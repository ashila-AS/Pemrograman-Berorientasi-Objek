public class StatusBaru implements StatusPesanan {
    @Override
    public void bayar(Pesanan pesanan) {
        System.out.println("Pembayaran diterima");
        pesanan.setStatus(new StatusDibayar());
    }

    @Override
    public void kirim(Pesanan pesanan) {
        System.out.println("Gagal: pesanan belum dibayar, tidak bisa dikirim");
    }

    @Override
    public void terima(Pesanan pesanan) {
        System.out.println("Gagal: pesanan belum dibayar dan belum dikirim");
    }

    @Override
    public String getNama() {
        return "BARU";
    }
}
