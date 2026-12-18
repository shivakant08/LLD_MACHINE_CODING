package day2;

class BankAccount {
    private String accountNumber;
    private String accountHolderName;
    private double balance;

    BankAccount(String accountNumber, String accountHolderName, double balance) {

        if (balance < 0 || Double.isNaN(balance) || Double.isInfinite(balance)) {
            throw new IllegalArgumentException(
                    "Balance cannot be negative");
        }

        if(accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException(
                    "Account number cannot be null or empty");
        }
        if(accountHolderName == null || accountHolderName.isBlank()) {
            throw new IllegalArgumentException(
                    "Account holder name cannot be null or empty");
        }
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    BankAccount(String accountNumber, String accountHolderName) {
        this(accountNumber, accountHolderName, 0.0);
    }

    BankAccount() {
        this("00000", "John Doe", 0.0);
    }

    public double getBalance() {
        return this.balance;
    }

    public String getAccountNumber() {
        return this.accountNumber;
    }

    public String getAccountHolderName() {
        return this.accountHolderName;
    }

    public void changeAccountHolderName(String newName) {
        if(newName == null || newName.isBlank()) {
            throw new IllegalArgumentException(
                    "Account holder name cannot be null or empty");
        }
        this.accountHolderName = newName;
    }

    public boolean deposit(double amount) {
        if (amount > 0 && !Double.isNaN(amount) && !Double.isInfinite(amount)) {
            this.balance += amount;
            return true;
        } else {
            // System.out.println("Deposit amount must be greater than zero");
            return false;
        }
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= this.balance && !Double.isNaN(amount) && !Double.isInfinite(amount)) {
            this.balance -= amount;
            return true;
        } else {
            // System.out.println("Withdrawal amount must be greater than zero and less than or equal to balance");
            return false;
        }
    }

    public void displayBalance() {
        System.out.println("Balance is:" + this.balance);
    }

}

