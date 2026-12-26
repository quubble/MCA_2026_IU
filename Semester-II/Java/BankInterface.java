
interface BankAccount {
    void deposit(double amount);
    void withdraw(double amount);
}

class Account implements BankAccount {
    double balance = 1000;

    public void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Amount deposited: " + amount);
        System.out.println("Balance: " + balance);
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Amount withdrawn: " + amount);
            System.out.println("Balance: " + balance);
        } else {
            System.out.println("Insufficient balance!");
        }
    }
}

public class BankInterface {
    public static void main(String[] args) {
        Account acc = new Account();

        acc.deposit(500);
        acc.withdraw(300);
    }
}
