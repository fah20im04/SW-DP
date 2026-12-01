// Strategy Design Pattern example
interface PaymentStrategy {
    void pay(double amount);
}

class CreditCardPayment implements PaymentStrategy {
    private final String cardHolder;

    public CreditCardPayment(String cardHolder) {
        this.cardHolder = cardHolder;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paid $" + amount + " by credit card for " + cardHolder + ".");
    }
}

class CashPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Paid $" + amount + " in cash.");
    }
}

class ShoppingCart {
    public void checkout(double amount, PaymentStrategy paymentStrategy) {
        paymentStrategy.pay(amount);
    }
}

public class Main {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();

        // The payment behavior can be selected or changed without changing the cart.
        PaymentStrategy card = new CreditCardPayment("Alex");
        cart.checkout(49.99, card);

        PaymentStrategy cash = new CashPayment();
        cart.checkout(15.00, cash);
    }
}
