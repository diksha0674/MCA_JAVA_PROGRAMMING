public class LoanAccount extends Account {

    private double interestRate;

    public LoanAccount(String accountNumber, String holderName, double loanAmount,
                       double interestRate) throws InvalidAmountException {
        super(accountNumber, holderName, -loanAmount);
        if (loanAmount <= 0) {
            throw new InvalidAmountException("Loan amount must be greater than zero.");
        }
        this.interestRate = interestRate;
    }

    public double getOutstandingAmount() {
        return -getBalance();
    }

    public double getInterestRate() {
        return interestRate;
    }

    // Repayment: money paid in reduces the amount owed, but cannot exceed it
    @Override
    public void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Repayment amount must be greater than zero.");
        }
        if (amount > getOutstandingAmount()) {
            throw new InvalidAmountException(
                    "Repayment exceeds outstanding amount of " + getOutstandingAmount());
        }
        super.deposit(amount);
    }

    // Normal withdrawals are not allowed on a loan account
    @Override
    public void withdraw(double amount) throws InvalidAmountException,
            InsufficientBalanceException {
        throw new InsufficientBalanceException(
                "Withdrawals are not allowed on a loan account.");
    }

    @Override
    public double calculateInterest() {
        return getOutstandingAmount() * interestRate;
    }

    @Override
    public String getAccountType() {
        return "Loan";
    }
}
