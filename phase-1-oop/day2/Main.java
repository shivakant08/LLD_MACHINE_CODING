package day2;

public class Main {
    public static void main(String[] args) {

        BankAccount account = new BankAccount("101", "John", 5000);

        System.out.println(account.deposit(1000));
        System.out.println(account.withdraw(2000));
        System.out.println(account.withdraw(10000));

        System.out.println(account.getBalance());

        System.out.println(
                account.deposit(Double.POSITIVE_INFINITY));

        System.out.println(
                account.deposit(Double.NaN));
    }
}