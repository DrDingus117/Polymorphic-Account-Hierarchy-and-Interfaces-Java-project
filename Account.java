public class Account {
    protected String owner;
    protected double balance;

    private InterestStrategy interestStrategy;

    public Account(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        balance -= amount;
    }

    public double getBalance() {
        return balance;
    }

    public void setInterestStrategy(InterestStrategy interestStrategy) {
        this.interestStrategy = interestStrategy;
    }

    public void applyInterest() {
        if (interestStrategy != null) {
            balance += interestStrategy.calculate(balance);
        }
    }
}