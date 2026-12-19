package day3;

public class Main {
    public static void main(String[] args) {

        CheckoutService checkout = new CheckoutService();

        PaymentMethod creditCard = new CreditCardPayment();
        PaymentMethod upi = new UpiPayment();
        PaymentMethod wallet = new WalletPayment();

        checkout.checkout(creditCard, 5000);
        checkout.checkout(upi, 2000);
        checkout.checkout(wallet, 1000);
    }
}
