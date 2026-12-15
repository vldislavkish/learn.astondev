package lesson_8;

import org.junit.jupiter.api.*;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;

public class PostFormDataTest {
    @Test
    public void postFormDataTest() {
        given().contentType("application/x-www-form-urlencoded;charset=UTF-8").
                formParam("name", "John").
                when().post("https://postman-echo.com/post").
                then().statusCode(200).
                body("data", equalTo(""),
                        "form.name", equalTo("John"),
                        "json.name", equalTo("John"),
                        "url", equalTo("https://postman-echo.com/post"));
    }
}
