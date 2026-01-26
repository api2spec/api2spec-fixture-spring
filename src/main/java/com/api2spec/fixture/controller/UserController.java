package com.api2spec.fixture.controller;

import com.api2spec.fixture.model.Post;
import com.api2spec.fixture.model.User;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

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
    public User create(@Valid @RequestBody User user) {
        return new User(1, user.name(), user.email());
    }

    @PutMapping("/{id}")
    public User update(@PathVariable int id, @Valid @RequestBody User user) {
        return new User(id, user.name(), user.email());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) {}

    @GetMapping("/{userId}/posts")
    public List<Post> userPosts(@PathVariable int userId) {
        return List.of(new Post(1, userId, "Post", "Post body"));
    }
}
