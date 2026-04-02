package ge.credo.testautomation.steps;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import ge.credo.testautomation.data.models.User;
import io.restassured.response.Response;
import org.testng.Assert;

import java.util.Arrays;

public class UserSteps {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private final Response response;
    private User[] users;

    public UserSteps(Response response) {
        this.response = response;
    }

    public UserSteps hasStatusCode(int expected) {
        Assert.assertEquals(response.getStatusCode(), expected, "Incorrect status code");
        return this;
    }


    public UserSteps hasErrorContaining(String expected) {
        String actual = response.jsonPath().getString("error");
        Assert.assertTrue(actual != null && actual.contains(expected),
                "Expected error to contain: " + expected + ", but was: " + actual);
        return this;
    }

    public UserSteps hasErrorField() {
        Assert.assertNotNull(response.jsonPath().get("error"), "Error field is missing");
        return this;
    }
    public UserSteps hasCount(int expected) {
        Assert.assertEquals(body().length, expected, "Incorrect number of users");
        return this;
    }

    public UserSteps eachUserMatchesFilterAge(int filterAge) {
        Arrays.stream(body()).forEach(u -> Assert.assertEquals(u.getAge(), filterAge,
                String.format("User %s age (%d) does not match filter (%d)",
                        u.getName(), u.getAge(), filterAge)));
        return this;
    }

    public UserSteps eachUserMatchesFilterGender(String filterGender) {
        Arrays.stream(body()).forEach(u -> Assert.assertEquals(u.getGender(), filterGender,
                String.format("User %s gender (%s) does not match filter (%s)",
                        u.getName(), u.getGender(), filterGender)));
        return this;
    }

    public UserSteps firstUserIs(String name, int age) {
        User user = body()[0];
        Assert.assertEquals(user.getName(), name);
        Assert.assertEquals(user.getAge(), age);
        return this;
    }

    public UserSteps firstUserIs(String name, String gender) {
        User user = body()[0];
        Assert.assertEquals(user.getName(), name);
        Assert.assertEquals(user.getGender(), gender);
        return this;
    }

    public UserSteps userAt(int index, String name, String gender) {
        User user = body()[index];
        Assert.assertEquals(user.getName(), name);
        Assert.assertEquals(user.getGender(), gender);
        return this;
    }
    public UserSteps validateUsers() {
        Arrays.stream(body()).forEach(user -> {
            Assert.assertTrue(user.isValid(), "Invalid user: " + user);
            Assert.assertNotNull(user.getName(), "Name must not be null");
            Assert.assertTrue(user.getId() > 0, "ID must be positive");
            Assert.assertTrue(user.getAge() > 0, "Age must be positive");
            Assert.assertTrue(
                    "male".equals(user.getGender()) || "female".equals(user.getGender()),
                    "Gender must be male or female"
            );
        });
        return this;
    }
    private User[] body() {
        if (users == null) {
            try {
                users = MAPPER.readValue(response.getBody().asString(), User[].class);
            } catch (JsonProcessingException e) {
                throw new RuntimeException("Failed to parse user list", e);
            }
        }
        return users;
    }
}
