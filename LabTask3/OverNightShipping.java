package LabTask3;

class OvernightShipping implements ShippingStrategy {
    @Override
    public double calculateCost(double weight) {
        return weight * 50;
    }
}