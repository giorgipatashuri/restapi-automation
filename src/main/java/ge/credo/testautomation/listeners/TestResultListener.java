package ge.credo.testautomation.listeners;

import ge.credo.testautomation.utils.DatabaseHelper;
import lombok.extern.slf4j.Slf4j;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;


import java.text.SimpleDateFormat;
import java.util.Date;

@Slf4j
public class TestResultListener implements ITestListener {

    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    @Override
    public void onStart(ITestContext context) {
        log.info("Starting suite: {}", context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        log.info("Finish suite: {}", context.getName());
        log.info("Success : {}", context.getPassedTests().size());
        log.info("Failed : {}", context.getFailedTests().size());
        DatabaseHelper.printAllResults();
    }

    @Override
    public void onTestStart(ITestResult result) {
        log.info("Starting test: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String status = "PASSED";
        String executionTime = dateFormat.format(new Date());

        log.info("Test Passed: {}", testName);
        DatabaseHelper.saveOrUpdateTestResult(testName, status, executionTime);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String status = "FAILED";
        String executionTime = dateFormat.format(new Date());

        log.error("Test failed : {}", testName);
        log.error("error : {}", result.getThrowable().getMessage());
        DatabaseHelper.saveOrUpdateTestResult(testName, status, executionTime);
    }
}