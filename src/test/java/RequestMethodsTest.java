import io.restassured.http.ContentType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class RequestMethodsTest {

    private static final String BASE_URL = "https://postman-echo.com";

    @Test
    @DisplayName("GET Request: проверка кода ответа и всех полей тела")
    void testGetRequest() {
        given()
                .baseUri(BASE_URL)
                .queryParam("foo1", "bar1")
                .queryParam("foo2", "bar2")
                .when()
                .get("/get")
                .then()
                .statusCode(200)
                .body("args.foo1", equalTo("bar1"))
                .body("args.foo2", equalTo("bar2"));
    }

    @Test
    @DisplayName("POST Raw Text (JSON): проверка кода ответа и поля data")
    void testPostRawJson() {

        String jsonPayload = "{\"test\": \"value\"}";

        given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(jsonPayload)
                .when()
                .post("/post")
                .then()
                .log().all()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("data.test", notNullValue())
                .body("data.test", equalTo("value"));
    }

    @Test
    @DisplayName("POST Form Data: проверка кода ответа и объекта form")
    void testPostFormData() {
        given()
                .baseUri(BASE_URL)
                .formParam("foo1", "bar1")
                .formParam("foo2", "bar2")
                .when()
                .post("/post")
                .then()
                .log().all()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("form.foo1", equalTo("bar1"))
                .body("form.foo2", equalTo("bar2"));
    }

    @Test
    @DisplayName("PUT Request: проверка кода ответа и поля data")
    void testPutRequest() {
        String rawText = "This is expected to be sent back as part of response body.";

        given()
                .baseUri(BASE_URL)
                .contentType(ContentType.TEXT)
                .body(rawText)
                .when()
                .put("/put")
                .then()
                .log().all()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("data", equalTo("This is expected to be sent back as part of response body."));
    }

    @Test
    @DisplayName("PATCH Request: проверка кода ответа и поля data")
    void testPatchRequest() {
        String rawText = "This is expected to be sent back as part of response body.";

        given()
                .baseUri(BASE_URL)
                .contentType(ContentType.TEXT)
                .body(rawText)
                .when()
                .patch("/patch")
                .then()
                .log().all()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("data", equalTo("This is expected to be sent back as part of response body."));
    }

    @Test
    @DisplayName("DELETE Request: проверка кода ответа и поля data")
    void testDeleteRequest() {
        String rawText = "This is expected to be sent back as part of response body.";

        given()
                .baseUri(BASE_URL)
                .contentType(ContentType.TEXT)
                .body(rawText)
                .when()
                .delete("/delete")
                .then()
                .log().all()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("data", equalTo("This is expected to be sent back as part of response body."));
    }
}

