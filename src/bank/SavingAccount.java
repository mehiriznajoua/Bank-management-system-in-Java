package bank;

public class SavingAccount extends Account {

    private double rate;

    public SavingAccount(String name, double balance, double rate) {
        super(name, balance);
        // FIX: validate rate
        if (rate < 0) throw new IllegalArgumentException("Rate cannot be negative");
        this.rate = rate;
    }

    @Override
    public void deposit(final double amount) {
        double amountWithInterest = amount + amount * rate;
        super.deposit(amountWithInterest);
    }

    public double getRate() { return rate; }

    @Override
    public String toString() {
        return super.toString() + " | Rate=" + (rate * 100) + "%";
    }
}