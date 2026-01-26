package com.api2spec.fixture.controller;

import com.api2spec.fixture.model.Post;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {

    @GetMapping
    public List<Post> list(
        @RequestParam(required = false) Integer limit,
        @RequestParam(required = false) Integer offset
    ) {
        return List.of(
            new Post(1, 1, "First Post", "Hello world"),
            new Post(2, 1, "Second Post", "Another post")
        );
    }

    @GetMapping("/{id}")
    public Post get(@PathVariable int id) {
        return new Post(id, 1, "Sample Post", "Post body");
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Post create(@Valid @RequestBody Post post) {
        return new Post(1, post.userId(), post.title(), post.body());
    }

    @PutMapping("/{id}")
    public Post update(@PathVariable int id, @Valid @RequestBody Post post) {
        return new Post(id, post.userId(), post.title(), post.body());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) {}
}
