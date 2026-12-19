public interface StatusPesanan {
    void bayar(Pesanan pesanan);
    void kirim(Pesanan pesanan);
    void terima(Pesanan pesanan);
    String getNama();
}
