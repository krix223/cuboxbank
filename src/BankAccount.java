public class BankAccount {
    private String accountNumber;
    private String owner;
    private double balance;

    public BankAccount(String accountNumber, String owner, double initialBalance) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.balance = initialBalance;
    }

    public void deposit(double amount) throws InvalidAmountException {
        if (amount < 0) {
            throw new InvalidAmountException("Deposit amount cannot be negative: " + amount);
        }
        balance += amount;
    }

    public void withdraw(double amount) throws InvalidAmountException, InsufficientFundsException {
        if (amount < 0) {
            throw new InvalidAmountException("Withdrawal amount cannot be negative: " + amount);
        }
        if (amount > balance) {
            throw new InsufficientFundsException(
                "Insufficient funds for withdrawal. Requested: " + amount + ", Available: " + balance
            );
        }
        balance -= amount;
    }

    public String getAccountDetails() {
        return "Account[" +
            "number=" + accountNumber +
            ", owner=" + owner +
            ", balance=" + String.format("%.2f", balance) +
            "]";
    }
}
