import java.util.ArrayList;
import java.util.Arrays;
import java.time.LocalDateTime;

public class Account {

    private String acc_holder;
    private double balance;
    ArrayList<String> history = new ArrayList<>();
    ArrayList<String> existingUsers = new ArrayList<>(Arrays.asList("NagaSai", "Saketh", "Harsha", "varshith"));

    public String getAcc_holder() {
        return acc_holder;
    }

    public void setAcc_holder(String acc_holder) {
        this.acc_holder = acc_holder;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        this.balance += amount;
        System.out.println("Deposit Done.");
    }

    public void withDraw(double amount) throws insufficientBalanceException {
            if (this.balance < amount) {
                throw new insufficientBalanceException("Insufficient Balance.");
            }
            else {
                this.balance -= amount;
                System.out.println("withdraw done");
            }
    }

    public void processTransaction(String sender, double amount) throws insufficientBalanceException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount 0 cant transfer.");
        }
        if (this.balance < amount) {
            throw new insufficientBalanceException("Insufficient Balance to Transfer.");
        } else {
            if(!existingUsers.contains(sender)){
                System.out.println("No such User Account Found.");
                return;
            }
            this.balance -= amount;
            LocalDateTime now = LocalDateTime.now();
            this.history.add(this.acc_holder + " transfered " + amount + " to " + sender + " on " + now);
            System.out.println("Transaction done.");
        }
    }

    public void printMiniStatement() {
        int i = 0;
        int j = history.size() - 1;
        while (i != 5 && j != -1) {
            System.out.println(history.get(j--));
            i++;
        }
    }

}
