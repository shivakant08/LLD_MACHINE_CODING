package day3;

public class CheckoutService {
    public void checkout(PaymentMethod paymentMethod, double amount){
        paymentMethod.pay(amount);
    }
}