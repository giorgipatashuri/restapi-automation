package ge.credo.testautomation.data.providers;

import org.testng.annotations.DataProvider;

public class UserTestDataProvider {
    /**
     * @return expected user count, expected first user name
     */
    @DataProvider(name = "positiveGetAllUsers")
    public Object[][] positiveGetAllUsers() {
        return new Object[][]{
                {2, "Alice", "Bob"}
        };
    }

    @DataProvider(name = "filterByAge")
    public Object[][] filterByAge() {
        return new Object[][]{
                {30, 1, 30, "Alice"},
                {25, 1, 25, "Bob"}
        };
    }

    /**
     * @return gender value, expected count, expected gender in response, expected name
     */
    @DataProvider(name = "filterByGender")
    public Object[][] filterByGender() {
        return new Object[][]{
                {"male", 1, "male", "Bob"},
                {"female", 1, "female", "Alice"}
        };
    }

    /**
     * @return invalid age value, expected status code, expected error message
     */
    @DataProvider(name = "invalidAge")
    public Object[][] invalidAge() {
        return new Object[][]{
                {-1, 400, "Invalid age parameter"},
                {0, 400, "Invalid age parameter"},
                {999, 400, "Invalid age parameter"}
        };
    }

    /**
     * @return invalid gender value, expected status code, expected error message
     */
    @DataProvider(name = "invalidGender")
    public Object[][] invalidGender() {
        return new Object[][]{
                {"unknown", 422, "Invalid gender value"},
                {"other", 422, "Invalid gender value"},
                {"xyz", 422, "Invalid gender value"}
        };
    }
}