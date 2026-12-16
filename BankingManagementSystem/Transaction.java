/**
 * Represents an individual bank transaction (Deposit or Withdrawal).
 * Once created, transaction details cannot be modified, ensuring record integrity.
 */
public class Transaction {
    private String type;
    private double amount;
    private String details;

    /**
     * Constructs a new Transaction record with validated fields.
     *
     * @param type    transaction type (e.g., "Deposit" or "Withdrawal")
     * @param amount  positive transaction amount
     * @param details brief description of the transaction
     */
    public Transaction(String type, double amount, String details) {
        if (type == null || type.trim().isEmpty()) {
            throw new IllegalArgumentException("Transaction type cannot be empty.");
        }
        if (Double.isNaN(amount) || Double.isInfinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Transaction amount must be greater than zero.");
        }
        if (details == null || details.trim().isEmpty()) {
            throw new IllegalArgumentException("Transaction details cannot be empty.");
        }

        this.type = type.trim();
        this.amount = amount;
        this.details = details.trim();
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public String getDetails() {
        return details;
    }

    /**
     * Displays the transaction in a clean, readable format.
     */
    public void displayTransaction() {
        System.out.println(
                "[" + type + "] Amount: " + String.format("%.2f", amount) + " | Details: " + details
        );
    }
}
