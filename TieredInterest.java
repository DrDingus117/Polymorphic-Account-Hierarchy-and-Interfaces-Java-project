public class TieredInterest implements InterestStrategy {

    @Override
    public double calculate(double balance) {
        if (balance > 1000) {
            return balance * 0.05;
        } else {
            return balance * 0.02;
        }
    }
}