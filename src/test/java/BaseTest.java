import ge.credo.testautomation.api.client.UserApiClient;
import ge.credo.testautomation.listeners.TestResultListener;
import ge.credo.testautomation.utils.DatabaseHelper;
import lombok.extern.slf4j.Slf4j;
import io.restassured.RestAssured;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;

import static ge.credo.testautomation.data.Constants.BASE_URL;

@Slf4j()
@Listeners(TestResultListener.class)
public abstract class BaseTest {
    protected final UserApiClient userApiClient = new UserApiClient();

    @BeforeSuite(alwaysRun = true)
    public void setUp() {
        log.info("Base test setup");
        RestAssured.baseURI = BASE_URL;
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
        DatabaseHelper.initializeDatabase();
        log.info("Base test setup complete.");
    }
}