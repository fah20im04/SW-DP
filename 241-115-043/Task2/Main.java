package LabTask3;

public class Main {
    public static void main(String[] args) {
        ShippingCostCalculator calculator = new ShippingCostCalculator();
        double packageWeight = 5.5;

        System.out.println("--- Shipping Cost Calculator (Package Weight: " + packageWeight + " kg) ---");

        calculator.setShippingStrategy(new StandardShipping());
        System.out.printf("Standard Shipping Cost  : %.2f Taka%n", calculator.calculate(packageWeight));

        calculator.setShippingStrategy(new ExpressShipping());
        System.out.printf("Express Shipping Cost   : %.2f Taka%n", calculator.calculate(packageWeight));

        calculator.setShippingStrategy(new OvernightShipping());
        System.out.printf("Overnight Shipping Cost : %.2f Taka%n", calculator.calculate(packageWeight));

        calculator.setShippingStrategy(new DroneShipping());
        System.out.printf("Drone Shipping Cost     : %.2f Taka%n", calculator.calculate(packageWeight));
    }
}
