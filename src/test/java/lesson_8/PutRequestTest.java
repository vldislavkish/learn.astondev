package lesson_8;

import org.junit.jupiter.api.*;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;

public class PutRequestTest {
    @Test
    public void putRequestTest() {
        given().body("qwerty").
                when().put("https://postman-echo.com/put").
                then().statusCode(200).
                body("data", equalTo("qwerty"),
                        "url", equalTo("https://postman-echo.com/put"),
                        "json", equalTo(null));
    }
}
