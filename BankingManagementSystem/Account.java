import java.util.ArrayList;

/**
 * Represents an individual bank account.
 * Demonstrates encapsulation by keeping account details private and allowing
 * balance updates only through validated deposit and withdraw methods.
 */
public class Account {
    private long accountNumber;
    private String customerName;
    private double balance;
    private ArrayList<Transaction> transactions;

    /**
     * Constructs a new Account with validated initial details.
     *
     * @param accountNumber  unique positive account number
     * @param customerName   non-empty name of the account holder
     * @param initialDeposit starting balance (must be 0 or greater)
     */
    public Account(long accountNumber, String customerName, double initialDeposit) {
        if (accountNumber <= 0) {
            throw new IllegalArgumentException("Account number must be greater than zero.");
        }
        if (customerName == null || customerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer name cannot be empty.");
        }
        if (Double.isNaN(initialDeposit) || Double.isInfinite(initialDeposit) || initialDeposit < 0) {
            throw new IllegalArgumentException("Initial deposit cannot be negative.");
        }

        this.accountNumber = accountNumber;
        this.customerName = customerName.trim();
        this.balance = initialDeposit;
        this.transactions = new ArrayList<>();

        // Record the initial deposit as the first transaction only if money was deposited.
        if (initialDeposit > 0) {
            transactions.add(new Transaction(
                    "Deposit",
                    initialDeposit,
                    "Initial deposit | Balance after transaction: " + formatAmount(this.balance)
            ));
        }
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getBalance() {
        return balance;
    }

    /**
     * Deposits a positive amount into the account and records the transaction.
     *
     * @param amount money to deposit (must be greater than zero)
     */
    public void deposit(double amount) {
        if (Double.isNaN(amount) || Double.isInfinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero.");
        }

        balance += amount;
        transactions.add(new Transaction(
                "Deposit",
                amount,
                "Amount deposited | Balance after transaction: " + formatAmount(balance)
        ));
    }

    /**
     * Withdraws a positive amount from the account if sufficient balance exists,
     * and records the transaction.
     *
     * @param amount money to withdraw (must be > 0 and <= current balance)
     */
    public void withdraw(double amount) {
        if (Double.isNaN(amount) || Double.isInfinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }
        if (amount > balance) {
            throw new IllegalArgumentException(
                    "Insufficient balance. Available balance: " + formatAmount(balance)
            );
        }

        balance -= amount;
        transactions.add(new Transaction(
                "Withdrawal",
                amount,
                "Amount withdrawn | Balance after transaction: " + formatAmount(balance)
        ));
    }

    /**
     * Displays all transactions belonging to this account in chronological order.
     */
    public void displayTransactionHistory() {
        if (transactions.size() == 0) {
            System.out.println("No transactions found for Account Number: " + accountNumber);
            return;
        }

        System.out.println("Transaction History for Account " + accountNumber + " (" + customerName + "):");
        for (int i = 0; i < transactions.size(); i++) {
            Transaction transaction = transactions.get(i);
            System.out.print((i + 1) + ". ");
            transaction.displayTransaction();
        }
    }

    /**
     * Formats monetary values to two decimal places for consistent display.
     */
    private String formatAmount(double amount) {
        return String.format("%.2f", amount);
    }
}
