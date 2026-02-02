import java.util.ArrayList;

public class TransactionHistory {
    private ArrayList<String> history = new ArrayList<>();

    public void addTransaction(String transaction) {
        history.add(transaction);
    }

    public void showHistory() {
        if (history.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            System.out.println("Transaction History:");
            for (String t : history) {
                System.out.println(t);
            }
        }
    }
}
