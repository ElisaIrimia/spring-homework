package week_4;

class BankAccount {
    String ownerName;
    double balance;

    BankAccount(String ownerName, double balance) {
        this.ownerName = ownerName;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposit: " + (int) amount);
        System.out.println("Balance: " + (int) balance);
    }

    void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdraw: " + (int) amount);
        } else {
            System.out.println("Withdraw: " + (int) amount + " ->Fonduri Insuficiente");
        }
        System.out.println("Balance: " + (int) balance);
    }
}

public class Ex2 {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("John", 0);

        acc.deposit(500);
        acc.withdraw(200);
        acc.withdraw(400);
    }
}