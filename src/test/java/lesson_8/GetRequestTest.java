package lesson_8;

import org.junit.jupiter.api.*;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItem;

public class GetRequestTest {

    @Test
    public void statusCode200Test() {
        when().get("https://postman-echo.com/get?foo1=bar1").
                then().statusCode(200).
                body("url", equalTo("https://postman-echo.com/get?foo1=bar1"),
                        "args.foo1", equalTo("bar1"));
    }
}
