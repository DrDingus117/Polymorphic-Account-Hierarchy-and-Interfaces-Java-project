import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Account savings = new SavingsAccount("Marcus", 1000);
        Account checking = new CheckingAccount("Alex", 500);

        savings.deposit(200);
        checking.withdraw(600);

        savings.setInterestStrategy(new SimpleInterest());
        savings.applyInterest();

        checking.setInterestStrategy(new TieredInterest());
        checking.applyInterest();

        ArrayList<Account> accounts = new ArrayList<>();
        accounts.add(savings);
        accounts.add(checking);

        for (Account acc : accounts) {
            System.out.println(acc.owner + " balance: " + acc.getBalance());
        }
    }
}