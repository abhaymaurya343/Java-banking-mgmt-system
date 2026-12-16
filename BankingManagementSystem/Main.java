import java.util.Scanner;

/**
 * Entry point for the Banking Management System CLI.
 * Displays the menu, reads and validates user input, and delegates
 * all banking operations to the Bank class.
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Bank bank = new Bank();
        boolean running = true;

        while (running) {
            displayMenu();

            if (!scanner.hasNextLine()) {
                break;
            }

            String choiceInput = scanner.nextLine().trim();
            int choice;

            try {
                choice = Integer.parseInt(choiceInput);
            } catch (NumberFormatException e) {
                System.out.println("\nError: Invalid menu choice. Please enter a number between 1 and 7.");
                continue;
            }

            try {
                switch (choice) {
                    case 1:
                        handleCreateAccount(scanner, bank);
                        break;
                    case 2:
                        bank.displayAccountDetails(readValidAccountNumber(scanner));
                        break;
                    case 3:
                        bank.checkBalance(readValidAccountNumber(scanner));
                        break;
                    case 4:
                        handleDeposit(scanner, bank);
                        break;
                    case 5:
                        handleWithdraw(scanner, bank);
                        break;
                    case 6:
                        bank.displayTransactionHistory(readValidAccountNumber(scanner));
                        break;
                    case 7:
                        System.out.println("\nThank you for using the Banking Management System. Goodbye!");
                        running = false;
                        break;
                    default:
                        System.out.println("\nError: Invalid choice. Please select an option between 1 and 7.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("\nError: " + e.getMessage());
            }
        }

        scanner.close();
    }

    /**
     * Prints the main CLI menu.
     */
    private static void displayMenu() {
        System.out.println("\n========================================");
        System.out.println("       BANKING MANAGEMENT SYSTEM");
        System.out.println("========================================\n");
        System.out.println("1. Create Bank Account");
        System.out.println("2. Check Account Details");
        System.out.println("3. Check Balance");
        System.out.println("4. Deposit Money");
        System.out.println("5. Withdraw Money");
        System.out.println("6. Transaction History");
        System.out.println("7. Exit\n");
        System.out.print("Enter your choice: ");
    }

    /**
     * Handles Feature 1: Collecting validated inputs and creating a bank account.
     */
    private static void handleCreateAccount(Scanner scanner, Bank bank) {
        long accountNumber = readValidAccountNumber(scanner);
        if (bank.accountExists(accountNumber)) {
            throw new IllegalArgumentException(
                    "An account with Account Number " + accountNumber + " already exists."
            );
        }

        System.out.print("Enter customer name: ");
        String customerName = scanner.nextLine().trim();
        if (customerName.isEmpty()) {
            throw new IllegalArgumentException("Customer name cannot be empty.");
        }

        double initialDeposit = readDouble(scanner, "Enter initial deposit amount: ");
        bank.createAccount(accountNumber, customerName, initialDeposit);
    }

    /**
     * Handles Feature 4: Depositing money into a verified account.
     */
    private static void handleDeposit(Scanner scanner, Bank bank) {
        long accountNumber = promptExistingAccountNumber(scanner, bank);
        double amount = readDouble(scanner, "Enter deposit amount: ");
        bank.depositMoney(accountNumber, amount);
    }

    /**
     * Handles Feature 5: Withdrawing money from a verified account.
     */
    private static void handleWithdraw(Scanner scanner, Bank bank) {
        long accountNumber = promptExistingAccountNumber(scanner, bank);
        double amount = readDouble(scanner, "Enter withdrawal amount: ");
        bank.withdrawMoney(accountNumber, amount);
    }

    /**
     * Reads an account number and ensures it matches an existing account.
     */
    private static long promptExistingAccountNumber(Scanner scanner, Bank bank) {
        long accountNumber = readValidAccountNumber(scanner);
        if (!bank.accountExists(accountNumber)) {
            throw new IllegalArgumentException("Account not found for Account Number: " + accountNumber);
        }
        return accountNumber;
    }

    /**
     * Reads and parses a positive numeric account number from the user.
     */
    private static long readValidAccountNumber(Scanner scanner) {
        System.out.print("Enter account number: ");
        String input = scanner.nextLine().trim();
        try {
            long accountNumber = Long.parseLong(input);
            if (accountNumber <= 0) {
                throw new IllegalArgumentException("Account number must be greater than zero.");
            }
            return accountNumber;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid account number. Please enter numbers only.");
        }
    }

    /**
     * Reads and parses a numeric decimal value from the user.
     */
    private static double readDouble(Scanner scanner, String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        try {
            return Double.parseDouble(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid amount. Please enter a valid number.");
        }
    }
}
