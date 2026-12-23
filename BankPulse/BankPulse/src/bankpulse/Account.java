package bankpulse;

public class Account {
    private final int accountNumber;
    private final String holderName;
    private double balance;

    public Account(int accountNumber, String holderName) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = 0.0;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be greater than zero.");
            return false;
        }

        balance += amount;
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than zero.");
            return false;
        }

        if (amount > balance) {
            System.out.println("Insufficient balance. Withdrawal rejected.");
            return false;
        }

        balance -= amount;
        return true;
    }

    public void displayAccount() {
        System.out.printf("Account No: %d | Holder: %s | Balance: %.2f%n",
                accountNumber, holderName, balance);
    }
}
