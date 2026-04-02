package dev.nkaljo.demo_sb4_null_safety.menu;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

@Service
public class MenuService {

    // Arrays with Null Safety

    public @Nullable String[] getCategories() {
        return new @Nullable String[]{"Coffee", null, "Beverages"};
    }
}
