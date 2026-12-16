import java.util.ArrayList;

/**
 * Manages all bank accounts in memory and coordinates banking operations
 * between the command-line interface (Main) and individual Account objects.
 */
public class Bank {
    private ArrayList<Account> accounts;

    /**
     * Initializes the bank with an empty list of accounts.
     */
    public Bank() {
        this.accounts = new ArrayList<>();
    }

    /**
     * Searches for an account by its account number using a linear scan.
     *
     * @param accountNumber the account number to find
     * @return matching Account object, or null if no match exists
     */
    private Account findAccount(long accountNumber) {
        for (int i = 0; i < accounts.size(); i++) {
            Account account = accounts.get(i);
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }
        return null;
    }

    /**
     * Checks whether an account exists for the given account number.
     *
     * @param accountNumber the account number to verify
     * @return true if the account exists, false otherwise
     */
    public boolean accountExists(long accountNumber) {
        return findAccount(accountNumber) != null;
    }

    /**
     * Retrieves an existing account or throws a clear error if invalid or missing.
     * Centralizes validation across account-lookup operations.
     */
    private Account getExistingAccountOrThrow(long accountNumber) {
        if (accountNumber <= 0) {
            throw new IllegalArgumentException("Account number must be greater than zero.");
        }
        Account account = findAccount(accountNumber);
        if (account == null) {
            throw new IllegalArgumentException("Account not found for Account Number: " + accountNumber);
        }
        return account;
    }

    /**
     * Feature 1: Creates and stores a new unique bank account.
     *
     * @param accountNumber  unique positive account number
     * @param customerName   non-empty customer name
     * @param initialDeposit non-negative starting balance
     */
    public void createAccount(long accountNumber, String customerName, double initialDeposit) {
        if (accountNumber <= 0) {
            throw new IllegalArgumentException("Account number must be greater than zero.");
        }
        if (findAccount(accountNumber) != null) {
            throw new IllegalArgumentException(
                    "An account with Account Number " + accountNumber + " already exists."
            );
        }

        Account newAccount = new Account(accountNumber, customerName, initialDeposit);
        accounts.add(newAccount);

        System.out.println("\nAccount created successfully!");
        System.out.println("Account Number : " + newAccount.getAccountNumber());
        System.out.println("Customer Name  : " + newAccount.getCustomerName());
        System.out.println("Initial Balance: " + formatAmount(newAccount.getBalance()));
    }

    /**
     * Feature 2: Displays account number, customer name, and current balance.
     */
    public void displayAccountDetails(long accountNumber) {
        Account account = getExistingAccountOrThrow(accountNumber);

        System.out.println("\n--- Account Details ---");
        System.out.println("Account Number : " + account.getAccountNumber());
        System.out.println("Customer Name  : " + account.getCustomerName());
        System.out.println("Current Balance: " + formatAmount(account.getBalance()));
    }

    /**
     * Feature 3: Displays the current balance for a verified account.
     */
    public void checkBalance(long accountNumber) {
        Account account = getExistingAccountOrThrow(accountNumber);

        System.out.println("\n--- Account Balance ---");
        System.out.println("Account Number : " + account.getAccountNumber());
        System.out.println("Current Balance: " + formatAmount(account.getBalance()));
    }

    /**
     * Feature 4: Deposits money into an existing account and displays updated balance.
     */
    public void depositMoney(long accountNumber, double amount) {
        Account account = getExistingAccountOrThrow(accountNumber);
        account.deposit(amount);

        System.out.println("Deposit successful!");
        System.out.println("Updated Balance: " + formatAmount(account.getBalance()));
    }

    /**
     * Feature 5: Withdraws money from an existing account and displays remaining balance.
     */
    public void withdrawMoney(long accountNumber, double amount) {
        Account account = getExistingAccountOrThrow(accountNumber);
        account.withdraw(amount);

        System.out.println("Withdrawal successful!");
        System.out.println("Remaining Balance: " + formatAmount(account.getBalance()));
    }

    /**
     * Feature 6: Displays chronological transaction history for the selected account.
     */
    public void displayTransactionHistory(long accountNumber) {
        Account account = getExistingAccountOrThrow(accountNumber);
        System.out.println();
        account.displayTransactionHistory();
    }

    /**
     * Formats monetary amounts to two decimal places for consistent output.
     */
    private String formatAmount(double amount) {
        return String.format("%.2f", amount);
    }
}
