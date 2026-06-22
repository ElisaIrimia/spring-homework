package week_4;
class BankAccountEx5 {
    String ownerName;
    double balance;

    BankAccountEx5(String ownerName, double balance) {
        this.ownerName = ownerName;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
    }

    void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
        }
    }

    void displayBalance() {
        System.out.println("Balance: " + (int) balance);
    }
}

class SavingsAccount extends BankAccountEx5 {
    double interestRate;

    SavingsAccount(String ownerName, double balance, double interestRate) {
        super(ownerName, balance);
        this.interestRate = interestRate;
    }

    void addInterest() {
        balance += balance * interestRate;
        System.out.println("Interest added");
    }
}

class CheckingAccount extends BankAccountEx5 {
    double overdraftLimit;

    CheckingAccount(String ownerName, double balance, double overdraftLimit) {
        super(ownerName, balance);
        this.overdraftLimit = overdraftLimit;
    }

    void withdraw(double amount) {
        if (balance + overdraftLimit >= amount) {
            balance -= amount;
            System.out.println("Withdraw: " + (int) amount + " (Allowed with overdraft)");
        } else {
            System.out.println("Withdraw: " + (int) amount + " -> Exceeds overdraft limit");
        }
    }
}

public class Ex5 {
    public static void main(String[] args) {
        SavingsAccount sa = new SavingsAccount("Ana", 1000, 0.05);
        System.out.println("Savings Account:");
        sa.displayBalance();
        sa.addInterest();
        sa.displayBalance();

        CheckingAccount ca = new CheckingAccount("Ion", 500, 200);
        System.out.println("Checking Account:");
        ca.displayBalance();
        ca.withdraw(600);
        ca.displayBalance();
        ca.withdraw(500);
    }
}