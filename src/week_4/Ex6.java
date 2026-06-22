package week_4;

class BankAccountEx6 {
    private String ownerName;
    private double balance;

    BankAccountEx6(String ownerName, double balance) {
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount < 0) {
            System.out.println("Deposit: " + (int) amount + " -> Invalid amount");
            return;
        }
        balance += amount;
        System.out.println("Deposit: " + (int) amount);
    }

    public void withdraw(double amount) {
        if (amount < 0) {
            System.out.println("Withdraw: " + (int) amount + " -> Invalid amount");
            return;
        }

        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdraw: " + (int) amount);
        } else {
            System.out.println("Withdraw: " + (int) amount + " -> Insufficient funds");
        }
    }
}

class SavingsAccountEx6 extends BankAccountEx6 {
    private double interestRate;

    SavingsAccountEx6(String ownerName, double balance, double interestRate) {
        super(ownerName, balance);
        setInterestRate(interestRate);
    }

    public void setInterestRate(double interestRate) {
        if (interestRate >= 0 && interestRate <= 1) {
            this.interestRate = interestRate;
        }
    }
}

class CheckingAccountEx6 extends BankAccountEx6 {
    private double overdraftLimit;

    CheckingAccountEx6(String ownerName, double balance, double overdraftLimit) {
        super(ownerName, balance);
        setOverdraftLimit(overdraftLimit);
    }

    public void setOverdraftLimit(double overdraftLimit) {
        if (overdraftLimit >= 0) {
            this.overdraftLimit = overdraftLimit;
        }
    }

    public void withdraw(double amount) {
        if (amount < 0) {
            System.out.println("Withdraw: " + (int) amount + " -> Invalid amount");
            return;
        }

        if (getBalance() + overdraftLimit >= amount) {
            setBalance(getBalance() - amount);
            System.out.println("Withdraw: " + (int) amount + " -> Allowed (overdraft)");
        } else {
            System.out.println("Withdraw: " + (int) amount + " -> Exceeds overdraft limit");
        }
    }
}

public class Ex6 {
    public static void main(String[] args) {
        CheckingAccountEx6 acc = new CheckingAccountEx6("Alex", 500, 200);

        acc.deposit(-100);
        acc.deposit(500);
        acc.withdraw(700);
        System.out.println("Balance: " + (int) acc.getBalance());
        acc.withdraw(400);
    }
}