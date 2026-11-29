package ac.rca.oop.encapsulation.banking;

public class BankingApp {
    public static void main(String[] args) {
        Account acc = new Account(1, "Alice", "1199880012345678",
                "2000-05-10", "ACC001", 1000.0);

        System.out.println("Initial balance: " + acc.getBalance());

        acc.deposit(500);      // valid
        acc.deposit(-100);     // invalid: negative
        System.out.println("Balance: " + acc.getBalance());

        acc.withdraw(300);     // valid
        acc.withdraw(5000);    // invalid: more than balance
        System.out.println("Final balance: " + acc.getBalance());
    }
}
