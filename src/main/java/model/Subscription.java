package model;

public class Subscription {

    private static final double MONTHLY_PRICE = 199.0;
    private static final double DISCOUNT = 0.10;

    public double price(int months) {
        return price(months, MONTHLY_PRICE);
    }

    public double price(int months, double monthlyPrice) {

        if (months < 1 || months > 12) {
            throw new IllegalArgumentException(
                    "Months must be between 1 and 12"
            );
        }

        if (!Double.isFinite(monthlyPrice) || monthlyPrice < 0) {
            throw new IllegalArgumentException("Invalid price");
        }

        double total = months * monthlyPrice;

        if (months >= 6) {
            total *= (1 - DISCOUNT);
        }

        return total;
    }
}