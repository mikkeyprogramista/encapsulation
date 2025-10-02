package pl.gornik.bank;

import java.util.UUID;

public class Account {
    private final UUID number;
    private String owner;
    private double balance;
    private double limit;

    public Account(String owner) {
        this.number = UUID.randomUUID();
        this.owner = owner;
        this.balance = 0.00;
        this.limit = 200.00;
    }

    public Account(
            String owner,
            double balance) {
        this(owner);
        this.balance = balance;
    }

    public Account(
            String owner,
            double balance,
            double limit) {
        this(owner, balance);
        this.limit = limit;
    }

    public void transfer(Account otherAccount, double amount) {
        if (hasEnoughMoney(amount)
                && amount <= limit
                && amount > 0.00) {
            balance -= amount;
            otherAccount.balance += amount;
        } else {
            System.out.println("Błąd przelewu!");
        }
    }

    public void deposit(double amount) {
        if (amount > 0.00) {
            balance += amount;
        } else {
            System.out.println("Bład wpłaty na konto!");
        }
    }

    public void withdraw(double amount) {
        if (hasEnoughMoney(amount) && amount > 0.00) {
            balance -= amount;
        } else {
            System.out.println("Błąd wypłaty z konta!");
        }
    }

    private boolean hasEnoughMoney(double amount) {
        return balance >= amount;
    }

    public UUID getNumber() {
        return number;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public double getBalance() {
        return balance;
    }

    public double getLimit() {
        return limit;
    }

    public void setLimit(double limit) {
        this.limit = limit;
    }

    @Override
    public String toString() {
        return "Account{" +
                "number=" + number +
                ", owner='" + owner + '\'' +
                ", balance=" + balance +
                ", limit=" + limit +
                '}';
    }
}
