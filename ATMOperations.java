public class ATMOperations {

    public static void deposit(Account account, TransactionHistory history, double amount) {
        account.deposit(amount);
        history.addTransaction("Deposited: ₹" + amount);
        System.out.println("Deposit successful.");
    }

    public static void withdraw(Account account, TransactionHistory history, double amount) {
        if (account.withdraw(amount)) {
            history.addTransaction("Withdrawn: ₹" + amount);
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    public static void transfer(Account account, TransactionHistory history, double amount) {
        if (account.withdraw(amount)) {
            history.addTransaction("Transferred: ₹" + amount);
            System.out.println("Transfer successful.");
        } else {
            System.out.println("Insufficient balance for transfer.");
        }
    }
}
