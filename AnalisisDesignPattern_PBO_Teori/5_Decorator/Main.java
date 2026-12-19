public class Main {
    public static void main(String[] args) {
        Pesanan pesanan1 = new MieAyam();
        cetak(pesanan1);

        Pesanan pesanan2 = new ToppingBakso(new MieAyam());
        cetak(pesanan2);

        Pesanan pesanan3 = new MieAyam();
        pesanan3 = new ToppingBakso(pesanan3);
        pesanan3 = new ToppingPangsit(pesanan3);
        pesanan3 = new ToppingTelur(pesanan3);
        cetak(pesanan3);
    }

    private static void cetak(Pesanan pesanan) {
        System.out.println("Pesanan : " + pesanan.getDeskripsi());
        System.out.println("Harga   : Rp" + pesanan.getHarga());
        System.out.println();
    }
}
