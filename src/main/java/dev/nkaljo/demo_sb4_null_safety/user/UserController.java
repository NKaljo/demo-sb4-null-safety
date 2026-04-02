package dev.nkaljo.demo_sb4_null_safety.user;

import org.jspecify.annotations.Nullable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.logging.Logger;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private static final Logger logger = Logger.getLogger(UserController.class.getName());
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/find-by-email")
    @Nullable
    public User findByEmail(String email) {
        final var user = userService.findUserByEmail(email);

        // Build should fail here with "[NullAway] dereferenced expression user is @Nullable"
        // Uncomment user != null check for build to pass
        if (// user != null &&
                user.firstName().equalsIgnoreCase("John")) {
            logger.info("Found user with first name John: " + user);
        }

        return user;
    }

}
