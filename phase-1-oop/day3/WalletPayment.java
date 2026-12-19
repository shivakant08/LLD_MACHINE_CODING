package day3;

public class WalletPayment implements PaymentMethod {
    @Override
    public boolean pay(double amount){
        System.out.println("Processing wallet payment");
        return true;
    }
}
