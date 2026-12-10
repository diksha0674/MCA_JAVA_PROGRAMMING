import java.time.LocalDateTime;

public class Transaction {

    private String type;
    private double amount;
    private double balanceAfter;
    private LocalDateTime date;

    public Transaction(String type, double amount, double balanceAfter) {
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.date = LocalDateTime.now();
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public double getBalanceAfter() {
        return balanceAfter;
    }

    public LocalDateTime getDate() {
        return date;
    }

    @Override
    public String toString() {
        return String.format("%-12s %10.2f %12.2f  %s",
                type, amount, balanceAfter, date.toString());
    }
}