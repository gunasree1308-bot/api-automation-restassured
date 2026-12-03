package api.tests;

import api.support.ApiTestBase;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.notNullValue;

public class PostsTest extends ApiTestBase {

    @Test
    public void getPostById() {
        given()
                .when()
                .get("/posts/1")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("userId", equalTo(1))
                .body("title", notNullValue());
    }

    @Test
    public void filterPostsByUser() {
        given()
                .queryParam("userId", 1)
                .when()
                .get("/posts")
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0))
                .body("userId", everyItem(equalTo(1)));
    }

    @Test
    public void createPostEchoesTheBody() {
        given()
                .contentType(ContentType.JSON)
                .body("{\"title\":\"QA sample\",\"body\":\"portfolio check\",\"userId\":1}")
                .when()
                .post("/posts")
                .then()
                .statusCode(201)
                .body("title", equalTo("QA sample"))
                .body("userId", equalTo(1))
                .body("id", equalTo(101));
    }

    @Test
    public void missingPostIsNotFound() {
        given()
                .when()
                .get("/posts/999999")
                .then()
                .statusCode(404);
    }
}
