package dev.nkaljo.demo_sb4_null_safety.orders;

import org.jspecify.annotations.Nullable;

public record Order(String email, @Nullable String promoCode) {
}
