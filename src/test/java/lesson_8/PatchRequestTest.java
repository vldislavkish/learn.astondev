package lesson_8;

import org.junit.jupiter.api.*;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;

public class PatchRequestTest {
    @Test
    public void patchRequestTest(){
        given().body("qwerty").
                when().patch("https://postman-echo.com/patch").
                then().statusCode(200).
                body("data", equalTo("qwerty"),
                        "json", equalTo(null),
                        "url", equalTo("https://postman-echo.com/patch"));
    }
}
