public class Main {
    public static void main(String[] args) {
        Pesanan pesanan = new Pesanan("ORD-001");
        System.out.println("Status awal: " + pesanan.getStatus().getNama());

        System.out.println("\n> Mencoba mengirim sebelum dibayar");
        pesanan.kirim();
        System.out.println("Status: " + pesanan.getStatus().getNama());

        System.out.println("\n> Membayar pesanan");
        pesanan.bayar();
        System.out.println("Status: " + pesanan.getStatus().getNama());

        System.out.println("\n> Mengirim pesanan");
        pesanan.kirim();
        System.out.println("Status: " + pesanan.getStatus().getNama());

        System.out.println("\n> Pembeli menerima pesanan");
        pesanan.terima();
        System.out.println("Status: " + pesanan.getStatus().getNama());

        System.out.println("\n> Mencoba membayar lagi");
        pesanan.bayar();
        System.out.println("Status: " + pesanan.getStatus().getNama());
    }
}
