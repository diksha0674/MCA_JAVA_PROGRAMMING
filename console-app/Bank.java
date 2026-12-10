import java.util.ArrayList;
import java.util.List;

public class Bank {

    private List<Account> accounts = new ArrayList<>();

    public void openAccount(Account account) {
        accounts.add(account);
    }

    public Account findAccount(String accountNumber) throws AccountNotFoundException {
        for (Account a : accounts) {
            if (a.getAccountNumber().equals(accountNumber)) {
                return a;
            }
        }
        throw new AccountNotFoundException("No account found with number " + accountNumber);
    }

    public void deposit(String accountNumber, double amount)
            throws AccountNotFoundException, InvalidAmountException {
        findAccount(accountNumber).deposit(amount);
    }

    public void withdraw(String accountNumber, double amount) throws Exception {
        findAccount(accountNumber).withdraw(amount);
    }

    public void transfer(String fromNo, String toNo, double amount) throws Exception {
        Account from = findAccount(fromNo);
        Account to = findAccount(toNo);
        if (from == to) {
            throw new InvalidAmountException("Cannot transfer to the same account.");
        }
        from.withdraw(amount);
        try {
            to.deposit(amount);
        } catch (Exception e) {
            // Refund the source account if the deposit fails
            from.deposit(amount);
            throw e;
        }
    }

    public void printMiniStatement(String accountNumber) throws AccountNotFoundException {
        Account a = findAccount(accountNumber);
        System.out.println("Mini-statement for " + a.getHolderName()
                + " (" + a.getAccountType() + ")");
        System.out.println("Type           Amount   Balance  Date");
        List<Transaction> list = a.getTransactions();
        int start = Math.max(0, list.size() - 5);
        for (int i = start; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
        System.out.printf("Current balance: %.2f%n", a.getBalance());
    }

    public void printAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts yet.");
            return;
        }
        for (Account a : accounts) {
            System.out.println(a);
        }
    }
}