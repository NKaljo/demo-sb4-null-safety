package dev.nkaljo.demo_sb4_null_safety.reviews;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class ReviewService {

    // Collections with Nullable Elements

    public List<@Nullable String> getResponses() {
        final var responses = new ArrayList<@Nullable String>();
        responses.add("Excellent Service");
        responses.add(null);
        responses.add("Great product");
        responses.add(null);
        responses.add("Will buy again");
        return responses;
    }

    public int calculateResponseRate(List<@Nullable String> responses) {
        long answered = responses.stream()
                .filter(Objects::nonNull)
                .count();
        return (int) ((answered / (double) responses.size()) * 100);
    }
}
