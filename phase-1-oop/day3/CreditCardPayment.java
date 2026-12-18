package day3;

class CreditCardPayment implements PaymentMethod{

    @Override
    public boolean pay(double amount){
        System.out.println("Processing credit card payment");
        return true;
    }
}