package base;

import java.lang.reflect.Method;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import utils.ExtentReportManager;

public class BaseTest {

    @BeforeSuite
    public void beforeSuite() {

        ExtentReportManager.initReport();
    }

    @BeforeMethod
    public void beforeMethod(Method method) {

        ExtentReportManager.createTest(
                method.getName(),
                "API Test Execution");
    }

    @AfterMethod
    public void afterMethod() {

        ExtentReportManager.unload();
    }

    @AfterSuite
    public void afterSuite() {

        ExtentReportManager.flushReport();
    }
}