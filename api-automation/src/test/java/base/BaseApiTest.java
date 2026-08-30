package base;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeClass;
import utils.ConfigReader;

public class BaseApiTest {

    @BeforeClass
    public void setUp() {
        RestAssured.baseURI = ConfigReader.get("base.url");
        RestAssured.requestSpecification = new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .build();
    }
}
