package domain;

public class Money {
    private final double amount;

    public Money(double amount) {
        this.amount = amount;
        }

    public double getAmount() {
            return amount;
        }

    public Money multiply(double discount) {
            return new Money(amount * discount);
        }

    public Money add(Money other) {
            return new Money(amount + other.amount);
        }

    @Override
    public String toString() {
        return " Money " + amount + "$";
        }
    }
