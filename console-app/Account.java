import java.util.ArrayList;
import java.util.List;

public abstract class Account {

    private String accountNumber;
    private String holderName;
    private double balance;
    private List<Transaction> transactions;

    public Account(String accountNumber, String holderName, double openingBalance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = openingBalance;
        this.transactions = new ArrayList<>();
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Deposit amount must be greater than zero.");
        }
        balance += amount;
        addTransaction(new Transaction("DEPOSIT", amount, balance));
    }

    public abstract void withdraw(double amount) throws InvalidAmountException,
            InsufficientBalanceException, MinimumBalanceException,
            OverdraftLimitExceededException;

    public abstract String getAccountType();

    public abstract double calculateInterest();

    protected void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    @Override
    public String toString() {
        return getAccountType() + " Account [" + accountNumber + "] - "
                + holderName + " - Balance: " + String.format("%.2f", balance);
    }
}