public class CheckoutService {

    // Calculates total after discount
    public double applyDiscount(double cartTotal, double discountPercent) {
        // Intentionally flawed: no checks for negative numbers or discounts > 100%
        return cartTotal - (cartTotal * (discountPercent / 100));
    }
}