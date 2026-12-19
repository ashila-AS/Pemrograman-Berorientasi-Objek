public class CheckoutFacade {
    private SistemStok stok = new SistemStok();
    private SistemPembayaran pembayaran = new SistemPembayaran();
    private SistemPengiriman pengiriman = new SistemPengiriman();
    private SistemNotifikasi notifikasi = new SistemNotifikasi();

    public boolean prosesCheckout(String produk, int harga,
                                  String metode, String alamat) {
        if (!stok.cekStok(produk)) {
            notifikasi.kirimNotifikasi("Maaf, stok " + produk + " habis");
            return false;
        }

        if (!pembayaran.prosesPembayaran(metode, harga)) {
            notifikasi.kirimNotifikasi("Pembayaran gagal");
            return false;
        }

        pengiriman.aturPengiriman(produk, alamat);
        notifikasi.kirimNotifikasi("Pesanan " + produk + " berhasil diproses");
        return true;
    }
}
