package LabTask3;

class DroneShipping implements ShippingStrategy {
    @Override
    public double calculateCost(double weight) {
        return (weight * 70) + 100; // cost = weight * 70 + 100 Taka handling fee
    }
}
