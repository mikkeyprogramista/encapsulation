package pl.gornik.bank;

public class Main {
    public static void main(String[] args) {
        Account[] accounts = new Account[5];
        Account account1 = new Account(
                "Mikołaj",
                1040.00,
                200.00);
        Account account2 = new Account(
                "Wojtek",
                0.00,
                25.00);
        Account account3 = new Account(
                "Michał",
                420.00,
                150.00);
        Account account4 = new Account(
                "Nikodem",
                100.00,
                90.00);
        Account account5 = new Account(
                "Andrzej",
                690.00,
                180.00);

        accounts[0] = account1;
        accounts[1] = account2;
        accounts[2] = account3;
        accounts[3] = account4;
        accounts[4] = account5;

        for (Account account : accounts) {
            System.out.println(account);
        }

        account2.withdraw(200.00);
        account2.deposit(100.00);
        account2.transfer(account1, 50.00);
        account2.setLimit(150.00);
        System.out.println("Account1 balance: " + account1.getBalance());
        account2.transfer(account1, 50.00);
        System.out.println("Account1 balance: " + account1.getBalance());
    }
}
