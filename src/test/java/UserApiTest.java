import ge.credo.testautomation.steps.UserSteps;
import ge.credo.testautomation.data.providers.UserTestDataProvider;
import org.testng.annotations.Test;

public class UserApiTest extends BaseTest {

    @Test(dataProvider = "positiveGetAllUsers", dataProviderClass = UserTestDataProvider.class, description = "GET /users - get all users")
    public void testGetAllUsers_Positive(int expectedCount, String firstName, String secondName) {
        new UserSteps(userApiClient.getUsers())
                .hasStatusCode(200)
                .hasCount(expectedCount)
                .userAt(0, firstName, "female")
                .userAt(1, secondName, "male")
                .validateUsers();
    }

    @Test(dataProvider = "filterByAge", dataProviderClass = UserTestDataProvider.class, description = "GET /users?age={age} - filter by age")
    public void testFilterByAge_Positive(int filterAge, int expectedCount,
                                         int expectedAge, String expectedName) {
        new UserSteps(userApiClient.getUsersByAge(filterAge))
                .hasStatusCode(200)
                .hasCount(expectedCount)
                .firstUserIs(expectedName, expectedAge)
                .eachUserMatchesFilterAge(filterAge);
    }

    @Test(dataProvider = "filterByGender", dataProviderClass = UserTestDataProvider.class, description = "GET /users?gender={gender} - filter by gender")
    public void testFilterByGender_Positive(String filterGender, int expectedCount,
                                            String expectedGender, String expectedName) {

        new UserSteps(userApiClient.getUsersByGender(filterGender))
                .hasStatusCode(200)
                .hasCount(expectedCount)
                .firstUserIs(expectedName, expectedGender)
                .eachUserMatchesFilterGender(filterGender);
    }

    @Test(dataProvider = "invalidAge", dataProviderClass = UserTestDataProvider.class, description = "GET /users?age={invalid} - invalid age")
    public void testInvalidAge_Negative(int invalidAge, int expectedStatusCode, String expectedError) {
        new UserSteps(userApiClient.getUsersByAge(invalidAge))
                .hasStatusCode(expectedStatusCode)
                .hasErrorContaining(expectedError);
    }

    @Test(description = "GET /users/error - internal server error")
    public void testInternalServerError_Negative() {
        new UserSteps(userApiClient.getUsersError())
                .hasStatusCode(500)
                .hasErrorField();
    }

    @Test(dataProvider = "invalidGender", dataProviderClass = UserTestDataProvider.class, description = "GET /users?gender={invalid} - invalid gender")
    public void testInvalidGender_Negative(String invalidGender, int expectedStatusCode,
                                           String expectedError) {
        new UserSteps(userApiClient.getUsersByGender(invalidGender))
                .hasStatusCode(expectedStatusCode)
                .hasErrorContaining(expectedError);
    }
}
