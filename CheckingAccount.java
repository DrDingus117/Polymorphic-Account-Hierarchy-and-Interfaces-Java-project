public class CheckingAccount extends Account {

    public CheckingAccount(String owner, double balance) {
        super(owner, balance);
    }

    @Override
    public void withdraw(double amount) {
        // Allow overdraft up to -100
        if (balance - amount < -100) {
            System.out.println("Overdraft limit reached.");
        } else {
            balance -= amount;
        }
    }
}