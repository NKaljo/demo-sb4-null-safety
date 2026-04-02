package dev.nkaljo.demo_sb4_null_safety.user;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private final List<User> users = new ArrayList<>();

    public UserService() {
        users.add(new User(1, "John", "Doe", "johndoe@email.com"));
        users.add(new User(2, "Jane", "Smith", "janesmith@email.com"));
    }

    @Nullable
    public User findUserByEmail(String email) {
        return users.stream()
                .filter(user -> user.email().equalsIgnoreCase(email))
                .findFirst()
                .orElse(null);
    }

}
