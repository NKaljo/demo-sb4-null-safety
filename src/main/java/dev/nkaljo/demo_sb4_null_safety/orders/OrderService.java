package dev.nkaljo.demo_sb4_null_safety.orders;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    public Order createOrder(String email, @Nullable String promoCode) {
        // no null check needed for email
        // marked the package as @NullMarked
        sendEmailConfirmation(email);

        if (promoCode != null) {
            applyDiscount(promoCode);
        }

        return new Order(email, promoCode);
    }

    private void applyDiscount(String promoCode) {
        System.out.println("Applying discount for promo code: " + promoCode);
    }

    private void sendEmailConfirmation(String email) {
        System.out.println("Sending email confirmation to: " + email);
    }
}
