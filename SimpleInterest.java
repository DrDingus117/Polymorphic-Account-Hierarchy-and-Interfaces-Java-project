public class SimpleInterest implements InterestStrategy {

    @Override
    public double calculate(double balance) {
        return balance * 0.02; // 2% interest
    }
}