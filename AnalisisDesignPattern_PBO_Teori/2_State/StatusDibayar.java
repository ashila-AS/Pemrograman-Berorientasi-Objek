public class StatusDibayar implements StatusPesanan {
    @Override
    public void bayar(Pesanan pesanan) {
        System.out.println("Gagal: pesanan sudah dibayar");
    }

    @Override
    public void kirim(Pesanan pesanan) {
        System.out.println("Pesanan dikirim ke alamat pembeli");
        pesanan.setStatus(new StatusDikirim());
    }

    @Override
    public void terima(Pesanan pesanan) {
        System.out.println("Gagal: pesanan belum dikirim");
    }

    @Override
    public String getNama() {
        return "DIBAYAR";
    }
}
