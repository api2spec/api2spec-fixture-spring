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
class PostControllerTest {

    @Autowired
    private MockMvc mockMvc;

    // GET /posts - List posts
    @Test
    void listPosts_returnsPostList() throws Exception {
        mockMvc.perform(get("/posts"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$[0].id").value(1))
            .andExpect(jsonPath("$[0].userId").value(1))
            .andExpect(jsonPath("$[0].title").value("First Post"))
            .andExpect(jsonPath("$[0].body").value("Hello world"))
            .andExpect(jsonPath("$[1].id").value(2))
            .andExpect(jsonPath("$[1].title").value("Second Post"));
    }

    // GET /posts with query parameters
    @Test
    void listPosts_withLimitAndOffset_returnsPostList() throws Exception {
        mockMvc.perform(get("/posts")
                .param("limit", "10")
                .param("offset", "0"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$").isArray());
    }

    // GET /posts/{id} - Get single post
    @Test
    void getPost_returnsPost() throws Exception {
        mockMvc.perform(get("/posts/99"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.id").value(99))
            .andExpect(jsonPath("$.userId").value(1))
            .andExpect(jsonPath("$.title").value("Sample Post"))
            .andExpect(jsonPath("$.body").value("Post body"));
    }

    // POST /posts - Create post (201 Created)
    @Test
    void createPost_returnsCreatedPost() throws Exception {
        String postJson = """
            {"id": 0, "userId": 5, "title": "New Post", "body": "Post content here"}
            """;

        mockMvc.perform(post("/posts")
                .contentType(MediaType.APPLICATION_JSON)
                .content(postJson))
            .andExpect(status().isCreated())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.id").value(1))
            .andExpect(jsonPath("$.userId").value(5))
            .andExpect(jsonPath("$.title").value("New Post"))
            .andExpect(jsonPath("$.body").value("Post content here"));
    }

    // POST /posts - Invalid JSON body (400 Bad Request)
    @Test
    void createPost_withInvalidBody_returnsBadRequest() throws Exception {
        String invalidJson = "not a valid json";

        mockMvc.perform(post("/posts")
                .contentType(MediaType.APPLICATION_JSON)
                .content(invalidJson))
            .andExpect(status().isBadRequest());
    }

    // POST /posts - Empty body (400 Bad Request)
    @Test
    void createPost_withEmptyBody_returnsBadRequest() throws Exception {
        mockMvc.perform(post("/posts")
                .contentType(MediaType.APPLICATION_JSON)
                .content(""))
            .andExpect(status().isBadRequest());
    }

    // POST /posts - Missing content type (415 Unsupported Media Type)
    @Test
    void createPost_withMissingContentType_returnsUnsupportedMediaType() throws Exception {
        String postJson = """
            {"id": 0, "userId": 5, "title": "New Post", "body": "Content"}
            """;

        mockMvc.perform(post("/posts")
                .content(postJson))
            .andExpect(status().isUnsupportedMediaType());
    }

    // GET /posts/{id} - Invalid path variable type
    @Test
    void getPost_withNonNumericId_returnsBadRequest() throws Exception {
        mockMvc.perform(get("/posts/invalid"))
            .andExpect(status().isBadRequest());
    }

    // GET /posts - Invalid query parameter type
    @Test
    void listPosts_withInvalidLimit_returnsBadRequest() throws Exception {
        mockMvc.perform(get("/posts")
                .param("limit", "notanumber"))
            .andExpect(status().isBadRequest());
    }

    // PUT /posts/{id} - Update post
    @Test
    void updatePost_returnsUpdatedPost() throws Exception {
        String postJson = """
            {"id": 0, "userId": 3, "title": "Updated Title", "body": "Updated body content"}
            """;

        mockMvc.perform(put("/posts/5")
                .contentType(MediaType.APPLICATION_JSON)
                .content(postJson))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.id").value(5))
            .andExpect(jsonPath("$.userId").value(3))
            .andExpect(jsonPath("$.title").value("Updated Title"))
            .andExpect(jsonPath("$.body").value("Updated body content"));
    }

    // PUT /posts/{id} - Invalid request body (400 Bad Request)
    @Test
    void updatePost_withInvalidBody_returnsBadRequest() throws Exception {
        String invalidJson = "{invalid}";

        mockMvc.perform(put("/posts/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(invalidJson))
            .andExpect(status().isBadRequest());
    }

    // DELETE /posts/{id} - Delete post (204 No Content)
    @Test
    void deletePost_returnsNoContent() throws Exception {
        mockMvc.perform(delete("/posts/1"))
            .andExpect(status().isNoContent());
    }
}
