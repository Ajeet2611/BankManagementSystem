import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BankManager bank = new BankManager();
        Scanner sc = new Scanner(System.in);

        while(true) {
            System.out.println("\n=== Bank Management System ===");
            System.out.println("1. Create Account");
            System.out.println("2. View Accounts");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch(choice) {
                case 1:
                    System.out.print("Enter Account Number: ");
                    long accNo = sc.nextLong(); sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();
                    bank.createAccount(new Account(accNo, name, balance));
                    break;
                case 2:
                    bank.viewAccounts();
                    break;
                case 3:
                    System.out.print("Enter Account Number: ");
                    long depAcc = sc.nextLong();
                    System.out.print("Enter Amount to deposit: ");
                    double depAmount = sc.nextDouble();
                    bank.deposit(depAcc, depAmount);
                    break;
                case 4:
                    System.out.print("Enter Account Number: ");
                    long withAcc = sc.nextLong();
                    System.out.print("Enter Amount to withdraw: ");
                    double withAmount = sc.nextDouble();
                    bank.withdraw(withAcc, withAmount);
                    break;
                case 5:
                    System.out.println("Exiting... Bye!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
