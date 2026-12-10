public class SavingsAccount extends Account {

    private static final double MIN_BALANCE = 1000.0;
    private static final double INTEREST_RATE = 0.04;

    public SavingsAccount(String accountNumber, String holderName, double openingBalance) {
        super(accountNumber, holderName, openingBalance);
    }

    @Override
    public void withdraw(double amount) throws InvalidAmountException,
            MinimumBalanceException {
        if (amount <= 0) {
            throw new InvalidAmountException("Withdrawal amount must be greater than zero.");
        }
        double newBalance = getBalance() - amount;
        if (newBalance < MIN_BALANCE) {
            throw new MinimumBalanceException(
                    "Withdrawal rejected. Savings account must keep a minimum balance of "
                    + MIN_BALANCE + ".");
        }
        setBalance(newBalance);
        addTransaction(new Transaction("WITHDRAW", amount, newBalance));
    }

    @Override
    public double calculateInterest() {
        return getBalance() * INTEREST_RATE;
    }

    @Override
    public String getAccountType() {
        return "Savings";
    }
}