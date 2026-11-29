package ac.rca.oop.encapsulation.banking;

public class Account extends Person {
    private String accountNumber;
    private double balance;

    public Account(int id, String name, String identity, String dob, String accountNumber, double balance){
        super(id, name, identity, dob);
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    public void deposit(double amount){
        if (amount > 0){
            balance += amount;
            System.out.println("Deposited: "+amount);
        }
        else{
            System.out.println("Deposited amount must be positive. ");
        }
    }

    public void withdraw(double amount){
        if(amount <= balance){
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        }
        else{
            System.out.println("Insufficient balance. ");
        }

    }
    public String getAccountNumber() {return accountNumber; }
    public double getBalance() {return balance; }
}
