package digitalreading;

public enum PlanType {
    FREE(0.0, 2),
    BASIC(4.99, 5),
    UNLIMITED(9.99, Integer.MAX_VALUE);

    private final double monthlyPrice;
    private final int maxItems;

    PlanType(double monthlyPrice, int maxItems) {
        this.monthlyPrice = monthlyPrice;
        this.maxItems = maxItems;
    }

    public double getMonthlyPrice() {
        return monthlyPrice;
    }

    public int getMaxItems() {
        return maxItems;
    }
}
