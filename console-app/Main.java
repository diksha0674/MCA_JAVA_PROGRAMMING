import java.util.Scanner;
public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final Bank bank = new Bank();
    private static final String ACCOUNT_NO_REGEX = "\\d{4,10}";
    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose operations ", 1, 7);

            try {
                switch (choice) {
                    case 1: openAccount(); break;
                    case 2: deposit(); break;
                    case 3: withdraw(); break;
                    case 4: transfer(); break;
                    case 5: miniStatement(); break;
                    case 6: bank.printAllAccounts(); break;
                    case 7: running = false; break;
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        } 
        sc.close();
    }
    private static void openAccount() throws Exception {
        int type = readInt("Type (1 Savings, 2 Current, 3 Loan): ", 1, 3);
        String no = readNewAccountNumber("Account number: ");
        String name = readName("Holder name: ");
        switch (type) {
            case 1: {
                double bal = readDouble("Opening balance: ", 0, Double.MAX_VALUE);
                bank.openAccount(new SavingsAccount(no, name, bal));
                break;}
            case 2: {
                double bal = readDouble("Opening balance: ", 0, Double.MAX_VALUE);
                bank.openAccount(new CurrentAccount(no, name, bal));
                break;
            }
            case 3: {
                double amt = readDouble("Loan amount: ", 0.01, Double.MAX_VALUE);
                double rate = readDouble("Interest rate as a decimal (e.g. 0.10 for 10%): ", 0, 1);
                bank.openAccount(new LoanAccount(no, name, amt, rate));
                break;
            }
        }
        System.out.println("Account opened and amount added successfully ");
    }
    private static void deposit() throws Exception {
        String no = readExistingAccount("Account number: ");
        double amt = readDouble("Amount: ", 0.01, Double.MAX_VALUE);
        bank.deposit(no, amt);
        System.out.println("Deposit successful.");
    }
    private static void withdraw() throws Exception {
        String no = readExistingAccount("Account number: ");
        double amt = readDouble("Amount: ", 0.01, Double.MAX_VALUE);
        bank.withdraw(no, amt);
        System.out.println("Withdrawal successful.");
    }
    private static void transfer() throws Exception {
        String from = readExistingAccount("From account: ");
        String to = readExistingAccount("To account: ");
        if (from.equals(to)) {
            System.out.println("Error: Source and destination accounts must be different.");
            return;
        }
        double amt = readDouble("Amount: ", 0.01, Double.MAX_VALUE);
        bank.transfer(from, to, amt);
        System.out.println("Transfer successful.");
    }

    private static void miniStatement() throws Exception {
        String no = readExistingAccount("Account number: ");
        bank.printMiniStatement(no);
    }
    private static void printMenu() {
        System.out.println("\n choose operations...");
        System.out.println("1. open account");
        System.out.println("2. deposit");
        System.out.println("3. withdraw");
        System.out.println("4. transfer");
        System.out.println("5. mini-statement");
        System.out.println("6. view all accounts");
        System.out.println("7. exit");
    }
    private static String readLine(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }
    private static int readInt(String prompt, int min, int max) {
        while (true) {
            String input = readLine(prompt);
            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Invalid input please try again!");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input please try again!");
            }
        }
    }

    private static double readDouble(String prompt, double min, double max) {
        while (true) {
            String input = readLine(prompt);
            try {
                double value = Double.parseDouble(input);
                if (Double.isNaN(value) || Double.isInfinite(value)
                        || value < min || value > max) {
                    String range = "at least " + min
                            + (max < Double.MAX_VALUE ? " and at most " + max : "");
                    System.out.println("Invalid amount '" + input + "'. Please enter a number "
                            + range + ".");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid amount '" + input
                        + "'. Please enter a number");
            }
        }
    }
    private static String readAccountNumber(String prompt) {
        while (true) {
            String no = readLine(prompt);
            if (no.matches(ACCOUNT_NO_REGEX)) {
                return no;
            }
            System.out.println("Invalid account number '" + no
                    + "'. It must contain only digits (4 to 10 digits).");
        }
    }
    private static String readNewAccountNumber(String prompt) {
        while (true) {
            String no = readAccountNumber(prompt);
            if (!accountExists(no)) {
                return no;
            }
            System.out.println("Account number " + no
                    + " already exists. Please enter any other number.");
        }
    }
    private static String readExistingAccount(String prompt) {
        while (true) {
            String no = readAccountNumber(prompt);
            if (accountExists(no)) {
                return no;
            }
            System.out.println("No account found , please try again with another account number ");
        }
    }
    private static String readName(String prompt) {
        while (true) {
            String name = readLine(prompt);
            if (!name.isEmpty() && name.matches("[A-Za-z][A-Za-z .]*")) {
                return name;
            }
            System.out.println("Invalid name '" + name
                    + "'. Name must start with a letter and contain only letters, spaces, or dots.");
        }
    }
    private static boolean accountExists(String no) {
        try {
            bank.findAccount(no);
            return true;
        } catch (AccountNotFoundException e) {
            return false;
        }
    }
}