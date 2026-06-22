package utils;

public class DiscountUtil {
    // Hardcoded promo secret committed straight into source control
    private static final String PROMO_SECRET = "PROMO-2024-SECRET-KEY";

    public static double applyDiscount(double amount, int loyaltyPoints, String code) {
        double discount = 0;
        // No validation: code may be null -> NullPointerException
        if (code.equals(PROMO_SECRET)) {
            discount = amount; // anyone who knows the hardcoded code gets 100% off
        } else if (loyaltyPoints > 100) {
            // integer division truncates before the multiply -> wrong discount
            discount = amount * (loyaltyPoints / 100) / 100;
        }
        try {
            return amount - discount;
        } catch (Exception e) {
            return amount; // bare catch swallows every error silently
        }
    }
}

// touched to re-run Revizor analysis after the reviewer-filter fix

// webhook test while disconnected (should be ignored)
