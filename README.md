# demo-sb4-null-safety

A demo project showing how to apply compile-time null safety in a Spring Boot 4 application using [JSpecify](https://jspecify.dev/) annotations and [NullAway](https://github.com/uber/NullAway).

## What's in here

The project walks through several real-world patterns:

| Package | Demonstrates |
|---|---|
| `user` | `@Nullable` return type, intentional violation (build fails by design) |
| `menu` | Nullable constructor params and array elements |
| `orders` | Proper null-checking for optional fields |
| `reviews` | `List<@Nullable String>` with null-safe filtering |

All packages are annotated with `@NullMarked`, making every type non-null by default. Opt in to nullability explicitly with `@Nullable`.

## Stack

- Java 21 / Spring Boot 4
- [Google ErrorProne](https://errorprone.info/) — static analysis at compile time
- [Uber NullAway](https://github.com/uber/NullAway) 0.12.7 — null safety checker
- JSpecify annotations

## Running

```bash
./mvnw spring-boot:run
```

> The build will intentionally fail due to an unguarded nullable dereference in `UserController`. This is by design — it's what NullAway is meant to catch.

To see the violation, look at `UserController.java` and note the missing null check before dereferencing the result of `UserService#findUserByEmail`.

## Key config

NullAway is wired up in `pom.xml` as a compiler plugin with:

```
-Xep:NullAway:ERROR
-XepOpt:NullAway:OnlyNullMarked
```

This means violations in `@NullMarked` packages are treated as compile errors.