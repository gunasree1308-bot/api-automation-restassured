# API automation with REST Assured

Contract checks against [JSONPlaceholder](https://jsonplaceholder.typicode.com/), a public fake REST API. REST Assured and TestNG. No API key.

Portfolio sample. Point `baseUrl` in `src/test/resources/config.properties` at another service when you want the same style of checks on a real API.

## Checks

| Class | What it asserts |
| --- | --- |
| `PostsTest` | One post, a user filter, create, missing id |
| `UsersTest` | User 1 id, name, and email |
| `CommentsTest` | Comments for post 1 belong to that post |

## Run

Java 17 and Maven 3.9. The machine needs network access to JSONPlaceholder.

```bash
mvn -B test
```

## Layout

```
src/test/java/api/support   base URI
src/test/java/api/tests     TestNG classes
testng.xml
```
