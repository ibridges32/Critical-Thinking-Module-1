/*
 * CSC372 Programming II - Module 1 Critical Thinking
 * Superclass representing a general bank account.
 */
public class BankAccount {
    private String firstName;
    private String lastName;
    private int accountID;
    private double balance;

    /* Default constructor: balance starts at $0. */
    public BankAccount() {
        this.firstName = "";
        this.lastName = "";
        this.accountID = 0;
        this.balance = 0.0;
    }

    /* Constructor with account holder information; balance starts at $0. */
    public BankAccount(String firstName, String lastName, int accountID) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.accountID = accountID;
        this.balance = 0.0;
    }

    /* Adds the deposit amount to the balance. */
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.printf("Deposited: $%.2f%n", amount);
        } else {
            System.out.println("Deposit amount must be greater than zero.");
        }
    }

    /* Subtracts the withdrawal amount from the balance. */
    public void withdrawal(double amount) {
        if (amount > 0) {
            balance -= amount;
            System.out.printf("Withdrew: $%.2f%n", amount);
        } else {
            System.out.println("Withdrawal amount must be greater than zero.");
        }
    }

    /* Returns the current balance. */
    public double getBalance() {
        return balance;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAccountID() {
        return accountID;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setAccountID(int accountID) {
        this.accountID = accountID;
    }

    /* Prints the account holder name, account ID, and balance. */
    public void accountSummary() {
        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        System.out.println("Account ID: " + accountID);
        System.out.printf("Balance: $%.2f%n", balance);
    }
}
