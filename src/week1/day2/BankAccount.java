package week1.day2;

public class BankAccount {
    private String accountNumber;
    private String ownerName;
    private double balance;
    private String accountType; // SAVINGS or CURRENT

    public BankAccount(String accountNumber, String ownerName, double initialBalance, String accountType) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = initialBalance;
        this.accountType = accountType;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getOwnerName() { return ownerName; }
    public double getBalance() { return balance; }
    public String getAccountType() { return accountType; }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
            return;
        }
        balance += amount;
        System.out.println("Deposited: " + amount + " | New Balance: " + balance);
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
            return false;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance.");
            return false;
        }
        balance -= amount;
        System.out.println("Withdrawn: " + amount + " | Remaining: " + balance);
        return true;
    }

    public void transfer(BankAccount target, double amount) {
        if (this.withdraw(amount)) {
            target.deposit(amount);
            System.out.println("Transfer successful to " + target.getOwnerName());
        } else {
            System.out.println("Transfer failed.");
        }
    }

    @Override
    public String toString() {
        return "Account[" + accountNumber + "] Owner: " + ownerName
                + " | Balance: " + balance + " | Type: " + accountType;
    }
}
