public class SistemPembayaran {
    public boolean prosesPembayaran(String metode, int total) {
        String info = "[Pembayaran] Memproses Rp" + total;
        System.out.println(info + " via " + metode);
        return true;
    }
}
