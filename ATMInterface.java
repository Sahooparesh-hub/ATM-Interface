import java.util.Scanner;

public class ATMInterface {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        User user = new User("user123", 1234);
        Account account = new Account(5000);
        TransactionHistory history = new TransactionHistory();

        System.out.print("Enter User ID: ");
        String uid = sc.next();

        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();

        if (!uid.equals(user.getUserId()) || pin != user.getPin()) {
            System.out.println("Invalid Login Credentials!");
            return;
        }

        System.out.println("\nLogin Successful!");

        while (true) {
            System.out.println("\n--- ATM MENU ---");
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Quit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    history.showHistory();
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    ATMOperations.withdraw(account, history, sc.nextDouble());
                    break;

                case 3:
                    System.out.print("Enter amount to deposit: ");
                    ATMOperations.deposit(account, history, sc.nextDouble());
                    break;

                case 4:
                    System.out.print("Enter amount to transfer: ");
                    ATMOperations.transfer(account, history, sc.nextDouble());
                    break;

                case 5:
                    System.out.println("Thank you for using ATM.");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice.");
            }

            System.out.println("Current Balance: ₹" + account.getBalance());
        }
    }
}
