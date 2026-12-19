public class Main {
    public static void main(String[] args) {
        CheckoutFacade checkout = new CheckoutFacade();

        System.out.println("=== Checkout 1: Laptop ===");
        checkout.prosesCheckout("Laptop", 8500000, "E-Wallet", "Bandung");

        System.out.println();

        System.out.println("=== Checkout 2: Headset ===");
        checkout.prosesCheckout("Headset", 350000, "Transfer", "Bandung");
    }
}
