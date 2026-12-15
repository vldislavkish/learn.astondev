package lesson_8;

import org.junit.jupiter.api.*;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;

public class PostRawTextTest {

    @Test
    public void statusCode200Test() {
        given().body("This is expected to be sent back as part of response body.").
                when().post("https://postman-echo.com/post").then().statusCode(200).
                body("data", equalTo("This is expected to be sent back as part of response body."),
                        "json", equalTo(null),
                        "url", equalTo("https://postman-echo.com/post"));
    }
}
