package day3;

class UpiPayment implements PaymentMethod{
  @Override
  public boolean pay(double amount){
    System.out.println("Processing UPI payment");
    return true;
  }
    
}