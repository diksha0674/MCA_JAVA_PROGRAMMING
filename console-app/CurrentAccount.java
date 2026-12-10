public class CurrentAccount extends Account {

    private static final double OVERDRAFT_LIMIT = 5000.0;

    public CurrentAccount(String accountNumber, String holderName, double openingBalance) {
        super(accountNumber, holderName, openingBalance);
    }

    @Override
    public void withdraw(double amount) throws InvalidAmountException,
            OverdraftLimitExceededException {
        if (amount <= 0) {
            throw new InvalidAmountException("Withdrawal amount must be greater than zero.");
        }
        double newBalance = getBalance() - amount;
        if (newBalance < -OVERDRAFT_LIMIT) {
            throw new OverdraftLimitExceededException(
                    "Withdrawal rejected. Overdraft limit of " + OVERDRAFT_LIMIT + " would be exceeded.");
        }
        setBalance(newBalance);
        addTransaction(new Transaction("WITHDRAW", amount, newBalance));
    }

    @Override
    public double calculateInterest() {
        return 0.0;
    }

    @Override
    public String getAccountType() {
        return "Current";
    }
}
