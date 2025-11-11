public class BankAccount {
    int accountNumber;
    double balance;


    public BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }


    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;

            System.out.println("Deposited: " + amount + " MAD");
            System.out.println("new balance: " + this.balance + " MAD");


        } else {
            System.out.println("Invalid amount");
        }
    }


    public void withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            this.balance -= amount;

            System.out.println("withdraw: " + amount + " MAD");
            System.out.println("new balance: " + this.balance + " MAD");
        } else {
            System.out.println("Insufficient funds");
        }
    }

    // Method to display current balance
    public void displayBalance() {
        System.out.println("Your balance is: " + this.balance + " MAD");
    }


}
