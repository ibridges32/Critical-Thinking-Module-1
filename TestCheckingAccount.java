/*
 * CSC372 Programming II - Module 1 Critical Thinking
 * Test class for CheckingAccount: creates an account, sets the
 * interest rate, makes a deposit and withdrawals (including one
 * that overdrafts), and displays the account information.
 */
public class TestCheckingAccount {
    public static void main(String[] args) {
        CheckingAccount account =
            new CheckingAccount("Issiah", "Bridges", 12345, 0.0);
        account.setInterestRate(1.5);

        System.out.println("--- Initial Account ---");
        account.displayAccount();

        System.out.println("\n--- Deposit ---");
        account.deposit(500.00);
        account.displayAccount();

        System.out.println("\n--- Withdrawal ---");
        account.processWithdrawal(150.00);
        account.displayAccount();

        System.out.println("\n--- Overdraft Withdrawal ---");
        account.processWithdrawal(400.00);
        account.displayAccount();
    }
}
