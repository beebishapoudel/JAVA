
abstract class BankAccount {
    private int accountNumber;
    private String accountHolder;
    protected double balance;

    // Constructor
    BankAccount(int accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Getter methods (Encapsulation)
    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    // Abstract methods (Abstraction)
    abstract void deposit(double amount);

    abstract void withdraw(double amount);

    // Display account details
    public void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Current Balance: " + balance);
    }
}

// Inheritance
class SavingsAccount extends BankAccount {

    private double interestRate;

    SavingsAccount(int accountNumber, String accountHolder,
                   double balance, double interestRate) {
        super(accountNumber, accountHolder, balance);
        this.interestRate = interestRate;
    }

    // Method overriding (Polymorphism)
    @Override
    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    @Override
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Amount withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    public void calculateInterest() {
        double interest = balance * interestRate / 100;
        balance += interest;
        System.out.println("Interest added: " + interest);
    }
}

// Inheritance
class CurrentAccount extends BankAccount {

    private double overdraftLimit;

    CurrentAccount(int accountNumber, String accountHolder,
                   double balance, double overdraftLimit) {
        super(accountNumber, accountHolder, balance);
        this.overdraftLimit = overdraftLimit;
    }

    // Method overriding (Polymorphism)
    @Override
    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    @Override
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance + overdraftLimit) {
            balance -= amount;
            System.out.println("Amount withdrawn: " + amount);
        } else {
            System.out.println("Overdraft limit exceeded or invalid amount.");
        }
    }
}

// Main class
public class Main {
    public static void main(String[] args) {

        // Runtime polymorphism
        BankAccount account1 = new SavingsAccount(101, "Ram", 10000, 5);
        BankAccount account2 = new CurrentAccount(102, "Shyam", 15000, 5000);

        System.out.println("----- Savings Account -----");
        account1.displayDetails();
        account1.deposit(2000);
        account1.withdraw(1000);

        // Accessing subclass-specific method
        ((SavingsAccount) account1).calculateInterest();

        System.out.println("Final Balance: " + account1.getBalance());

        System.out.println();

        System.out.println("----- Current Account -----");
        account2.displayDetails();
        account2.deposit(3000);
        account2.withdraw(20000);

        System.out.println("Final Balance: " + account2.getBalance());
    }
}
import period1.OS;
import period2.DBMS;
public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        System.out.println("Hello,World!");
        OS os = new OS();
        DBMS dbms = new DBMS();

        System.out.println("OS teacher name" + os.teacherName);
        System.out.println("DBMS teachername " +dbms.teacherName);
    }
}
