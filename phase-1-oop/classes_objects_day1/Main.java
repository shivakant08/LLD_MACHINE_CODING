package classes_objects_day1;

class BankAccount{
    private String accountNumber;
    private String accountHolderName;
    private double balance;

    BankAccount(String accountNumber, String accountHolderName, double balance){

        if (balance < 0) {
            throw new IllegalArgumentException(
                    "Balance cannot be negative");
        }
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    BankAccount(String accountNumber, String accountHolderName){
         this(accountNumber, accountHolderName,0.0);
    }

    BankAccount(){
        this("00000", "John Doe", 0.0);
    }

    public double getBalance(){
        return this.balance;
    }

    public String getAccountNumber(){
        return this.accountNumber;
    }


    public String getAccountHolderName(){
        return this.accountHolderName;
    }

    public void deposit(double amount){
        if(amount > 0){
            this.balance += amount;
        }else{
            System.out.println("Deposit amount must be greater than zero");
        }
    }

    public void withdraw(double amount){
        if(amount > 0 && amount <= this.balance){
            this.balance-= amount;
        }else{
            System.out.println("Withdrawal amount must be greater than zero and less than or equal to balance");
        }
    }

    public void displayBalance(){
        System.out.println("Balance is:" + this.balance);
    }

}

public class Main{
    public static void main(String[] args){
        BankAccount acc1 = new BankAccount("12345", "Shivakant");
        BankAccount acc2 = new BankAccount("6789", "Aryan" );


        acc1.deposit(2000);
        acc1.displayBalance();
        
        acc2.withdraw(3000);
        acc2.displayBalance();
    }
}