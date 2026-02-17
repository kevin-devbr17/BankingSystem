public class Main {
    public static void main(String[] args){
        Bank bank = new Bank();
        bank.createAccount(2003, "Kevin", 3000.00);

        Account account1 = bank.getAccount(2003);
        account1.deposit(500.00);
        account1.withdraw(200.00);



    }
}
