package com.api2spec.fixture.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    // GET /users - List users
    @Test
    void listUsers_returnsUserList() throws Exception {
        mockMvc.perform(get("/users"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$[0].id").value(1))
            .andExpect(jsonPath("$[0].name").value("Alice"))
            .andExpect(jsonPath("$[0].email").value("alice@example.com"))
            .andExpect(jsonPath("$[1].id").value(2))
            .andExpect(jsonPath("$[1].name").value("Bob"));
    }

    // GET /users/{id} - Get single user
    @Test
    void getUser_returnsUser() throws Exception {
        mockMvc.perform(get("/users/42"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.id").value(42))
            .andExpect(jsonPath("$.name").value("Sample User"))
            .andExpect(jsonPath("$.email").value("user@example.com"));
    }

    // POST /users - Create user (201 Created)
    @Test
    void createUser_returnsCreatedUser() throws Exception {
        String userJson = """
            {"id": 0, "name": "Charlie", "email": "charlie@example.com"}
            """;

        mockMvc.perform(post("/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(userJson))
            .andExpect(status().isCreated())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.name").value("Charlie"))
            .andExpect(jsonPath("$.email").value("charlie@example.com"));
    }

    // POST /users - Invalid request body (400 Bad Request)
    @Test
    void createUser_withInvalidBody_returnsBadRequest() throws Exception {
        String invalidJson = "not valid json";

        mockMvc.perform(post("/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(invalidJson))
            .andExpect(status().isBadRequest());
    }

    // POST /users - Missing content type
    @Test
    void createUser_withMissingContentType_returnsUnsupportedMediaType() throws Exception {
        String userJson = """
            {"id": 0, "name": "Charlie", "email": "charlie@example.com"}
            """;

        mockMvc.perform(post("/users")
                .content(userJson))
            .andExpect(status().isUnsupportedMediaType());
    }

    // PUT /users/{id} - Update user
    @Test
    void updateUser_returnsUpdatedUser() throws Exception {
        String userJson = """
            {"id": 0, "name": "Updated Name", "email": "updated@example.com"}
            """;

        mockMvc.perform(put("/users/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(userJson))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.name").value("Updated Name"))
            .andExpect(jsonPath("$.email").value("updated@example.com"));
    }

    // PUT /users/{id} - Invalid request body (400 Bad Request)
    @Test
    void updateUser_withInvalidBody_returnsBadRequest() throws Exception {
        String invalidJson = "{invalid}";

        mockMvc.perform(put("/users/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(invalidJson))
            .andExpect(status().isBadRequest());
    }

    // DELETE /users/{id} - Delete user (204 No Content)
    @Test
    void deleteUser_returnsNoContent() throws Exception {
        mockMvc.perform(delete("/users/1"))
            .andExpect(status().isNoContent());
    }

    // GET /users/{userId}/posts - Get user's posts
    @Test
    void getUserPosts_returnsPostList() throws Exception {
        mockMvc.perform(get("/users/5/posts"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$[0].id").value(1))
            .andExpect(jsonPath("$[0].userId").value(5))
            .andExpect(jsonPath("$[0].title").value("Post"))
            .andExpect(jsonPath("$[0].body").value("Post body"));
    }

    // Invalid path variable type - test with non-numeric id
    @Test
    void getUser_withNonNumericId_returnsBadRequest() throws Exception {
        mockMvc.perform(get("/users/abc"))
            .andExpect(status().isBadRequest());
    }
}
