package lesson_8;

import org.junit.jupiter.api.*;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;

public class DeleteRequestTest {
    @Test
    void deleteRequestTest(){
        given().body("qwerty").
                when().delete("https://postman-echo.com/delete").
                then().body("data", equalTo("qwerty"),
                        "json", equalTo(null),
                        "url", equalTo("https://postman-echo.com/delete"));

    }
}
