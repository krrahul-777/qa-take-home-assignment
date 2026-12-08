package testcases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.instanceOf;
import static org.hamcrest.Matchers.notNullValue;

import org.testng.annotations.Test;

import testbase.ApiBaseTest;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class ReqResApiTest extends ApiBaseTest {

    // Scenario 1: Get list of users - Successful request
    @Test(priority = 1)
    public void verifyListUsers_200() 
    {

        given()
            .queryParam("page", 2)
        .when()
            .get("/api/users")
        .then()
            .statusCode(200)
            .body("page", equalTo(2))
            .body("data.size()", greaterThan(0))
            .body("data[0].id", instanceOf(Integer.class))
            .body("data[0].email", instanceOf(String.class));
    }

    // Scenario 2: Get single user - Successful request
    @Test(priority = 2)
    public void verifySingleUser_200() 
    {

        given()
        .when()
            .get("/api/users/2")
        .then()
            .statusCode(200)
            .body("data.id", equalTo(2))
            .body("data.email", notNullValue())
            .body("data.email", instanceOf(String.class));
    }

    // Scenario 3: Create user - Successful request
    @Test(priority = 3)
    public void verifyCreateUser_201() 
    {

        String requestBody = "{"
                + "\"name\": \"Alex\","
                + "\"job\": \"QA Engineer\""
                + "}";

        Response response =
            given()
                .contentType(ContentType.JSON)
                .body(requestBody)
            .when()
                .post("/api/users")
            .then()
                .statusCode(201)
                .body("name", equalTo("Alex"))
                .body("job", equalTo("QA Engineer"))
                .body("id", notNullValue())
                .body("createdAt", notNullValue())
                .extract().response();

        System.out.println("Created User ID: "
                + response.jsonPath().getString("id"));
    }

    // Scenario 4: Login without password - Failure request
    @Test(priority = 4)
    public void verifyLoginMissingPassword_400() 
    {

        String requestBody = String.format(
                "{\"email\": \"%s\"}",
                prop.getProperty("validEmail").trim()
        );

        given()
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/api/login")
        .then()
            .statusCode(400)
            .body("error", equalTo("Missing password"));
    }
}
