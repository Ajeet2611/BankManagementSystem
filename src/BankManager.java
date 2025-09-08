import java.util.ArrayList;
import java.util.List;

public class BankManager {
    private List<Account> accounts = new ArrayList<>();

    public void createAccount(Account account) {
        accounts.add(account);
        System.out.println("Account created successfully!");
    }

    public void viewAccounts() {
        if(accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }
        System.out.println("AccNo\t\tName\tBalance");
        for(Account a : accounts) {
            System.out.println(a.getAccountNumber() + "\t" + a.getName() + "\t" + a.getBalance());
        }
    }

    public void deposit(long accNo, double amount) {
        for(Account a : accounts) {
            if(a.getAccountNumber() == accNo) {
                a.deposit(amount);
                System.out.println("Amount deposited successfully!");
                return;
            }
        }
        System.out.println("Account not found!");
    }

    public void withdraw(long accNo, double amount) {
        for(Account a : accounts) {
            if(a.getAccountNumber() == accNo) {
                if(a.withdraw(amount)) {
                    System.out.println("Amount withdrawn successfully!");
                } else {
                    System.out.println("Insufficient balance!");
                }
                return;
            }
        }
        System.out.println("Account not found!");
    }
}
