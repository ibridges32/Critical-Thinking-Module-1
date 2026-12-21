/*
 * CSC372 Programming II - Module 1 Critical Thinking
 * Subclass of BankAccount that adds an interest rate and
 * overdraft handling for withdrawals.
 */
public class CheckingAccount extends BankAccount {
    private double interestRate;
    private static final double OVERDRAFT_FEE = 30.00;

    /* Default constructor. */
    public CheckingAccount() {
        super();
        this.interestRate = 0.0;
    }

    /* Constructor with account holder information and interest rate. */
    public CheckingAccount(String firstName, String lastName, int accountID,
                           double interestRate) {
        super(firstName, lastName, accountID);
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    /*
     * Processes a withdrawal. If the withdrawal makes the balance
     * negative, a $30 overdraft fee is also deducted and a message
     * is printed.
     */
    public void processWithdrawal(double amount) {
        withdrawal(amount);
        if (getBalance() < 0) {
            withdrawal(OVERDRAFT_FEE);
            System.out.printf(
                "Overdraft fee of $%.2f charged. Your balance is negative.%n",
                OVERDRAFT_FEE);
        }
    }

    /* Prints the account summary plus the interest rate. */
    public void displayAccount() {
        accountSummary();
        System.out.printf("Interest Rate: %.2f%%%n", interestRate);
    }
}
