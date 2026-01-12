package com.api2spec.fixture.controller;

import com.api2spec.fixture.model.User;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/users")
public class UserController {

    @GetMapping
    public List<User> list() {
        return List.of(
            new User(1, "Alice", "alice@example.com"),
            new User(2, "Bob", "bob@example.com")
        );
    }

    @GetMapping("/{id}")
    public User get(@PathVariable int id) {
        return new User(id, "Sample User", "user@example.com");
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public User create(@RequestBody User user) {
        return new User(1, user.name(), user.email());
    }

    @PutMapping("/{id}")
    public User update(@PathVariable int id, @RequestBody User user) {
        return new User(id, user.name(), user.email());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) {}

    @GetMapping("/{userId}/posts")
    public List<Map<String, Object>> userPosts(@PathVariable int userId) {
        return List.of(Map.of("id", 1, "userId", userId, "title", "Post"));
    }
}
