package LabTask3;

class ShippingCostCalculator {
    private ShippingStrategy strategy;

    public void setShippingStrategy(ShippingStrategy strategy) {
        this.strategy = strategy;
    }

    public double calculate(double weight) {
        if (strategy == null) {
            System.out.println("Shipping strategy must be set before calculating");
        }
        return strategy.calculateCost(weight);
    }
}
