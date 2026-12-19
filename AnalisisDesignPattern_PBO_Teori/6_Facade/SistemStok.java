public class SistemStok {
    public boolean cekStok(String produk) {
        System.out.println("[Stok] Memeriksa stok " + produk);
        return !produk.equals("Headset");
    }
}
