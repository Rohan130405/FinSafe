import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Account obj = new Account();
        obj.setAcc_holder("Rohan");
        obj.setBalance(10000);
        while (true) {
            System.out.println("1. Deposit\n" +
                    "2. Withdraw\n" +
                    "3. View Balance\n" +
                    "4. Mini Statement\n" +
                    "5. Transaction\n" +
                    "6. Exit");
            System.out.print("Please select: ");
            int n = sc.nextInt();
            sc.nextLine();
            switch (n) {
                case 1: {
                    System.out.print("Enter amount to deposit: ");
                    int amount = sc.nextInt();
                    obj.deposit(amount);
                    break;
                }
                case 2: {
                    System.out.println("Enter amount to withdraw: ");
                    int amount = sc.nextInt();
                    try{
                        obj.withDraw(amount);
                    }
                    catch(insufficientBalanceException e){
                        System.out.println(e.getMessage());
                    }
                    break;
                }
                case 3: {
                    System.out.println("your acc has balance of " + obj.getBalance());
                    break;
                }
                case 4: {
                    System.out.println("your last 5 transactions:");
                    obj.printMiniStatement();
                    break;
                }
                case 5: {
                    System.out.print("to whom you want to transact the money: ");
                    String receiver = sc.nextLine();
                    System.out.print("Enter amount to transfer: ");
                    int amount = sc.nextInt();
                    try{
                        obj.processTransaction(receiver, amount);
                    }
                    catch(insufficientBalanceException e){
                        System.out.println(e.getMessage());
                    }
                    break;
                }
                case 6: {
                    sc.close();
                    return;
                }
                default: {
                    System.out.println("select valid option");
                }
            }
        }
    }
}
