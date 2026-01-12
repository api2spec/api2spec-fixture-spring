# api2spec-fixture-spring

A Spring Boot API fixture for testing api2spec.

## Requirements

- Docker and Docker Compose

## Docker Development

### Build and run the application

```bash
docker compose up app
```

The application will be available at http://localhost:8080

### Development shell

To get an interactive shell with Maven and Java available:

```bash
docker compose run --rm dev
```

Inside the container, you can run:

```bash
# Build the project
mvn package

# Run the application
java -jar target/api2spec-fixture-spring-0.1.0.jar

# Run tests
mvn test
```

### Rebuild after changes

```bash
docker compose build
docker compose up app
```

## API Endpoints

### Health

- `GET /health` - Health check
- `GET /health/ready` - Readiness check

### Users

- `GET /users` - List all users
- `GET /users/{id}` - Get user by ID
- `POST /users` - Create a new user
- `PUT /users/{id}` - Update a user
- `DELETE /users/{id}` - Delete a user
- `GET /users/{userId}/posts` - Get posts by user

### Posts

- `GET /posts` - List all posts (supports `limit` and `offset` query params)
- `GET /posts/{id}` - Get post by ID
- `POST /posts` - Create a new post

## Project Structure

```
src/main/java/com/api2spec/fixture/
├── Application.java           # Spring Boot entry point
├── controller/
│   ├── HealthController.java  # Health endpoints
│   ├── UserController.java    # User CRUD endpoints
│   └── PostController.java    # Post CRUD endpoints
└── model/
    ├── User.java              # User record
    └── Post.java              # Post record
```
