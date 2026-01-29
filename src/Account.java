public class Account {
    private int accountNumber;
    private String accountHolder;
    private double balance;

    public Account(int accountNumber, String accountHolder, double balance){
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;

    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount){
        if(amount >= 0){
            throw new IllegalArgumentException("Deposit must be positive.");
        }
        balance += amount;
    }

    public boolean withdraw(double amount){
        if(amount <= 0){
            throw new IllegalArgumentException("Withdrawal must be positive.");
        }
        if(amount > balance){
            return false;
        }
        balance -= amount;
        return true;
    }

}
