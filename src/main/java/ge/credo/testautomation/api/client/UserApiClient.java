package ge.credo.testautomation.api.client;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class UserApiClient {

    private RequestSpecification base() {
        return RestAssured.given()
                .log().all()
                .accept(ContentType.JSON);
    }

    public Response getUsers() {
        return base().when().get("/users");
    }

    public Response getUsersByAge(int age) {
        return base().queryParam("age", age).when().get("/users");
    }

    public Response getUsersByGender(String gender) {
        return base().queryParam("gender", gender).when().get("/users");
    }

    public Response getUsersError() {
        return base().when().get("/users/error");
    }
}
