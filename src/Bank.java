import java.util.HashMap;
public class Bank {
    private HashMap<Integer, Account> accounts;

    public Bank(){
        accounts = new HashMap<>();
    }

    public void createAccount(int accountNumber, String owner, double balance){
        Account account = new Account(accountNumber, owner, balance);
        accounts.put(accountNumber, account);
        System.out.println("Account was created successfully.");
    }

    public Account getAccount(int accountNumber){
        return accounts.get(accountNumber);
    }

}
