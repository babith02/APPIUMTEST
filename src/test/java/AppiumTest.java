import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.URL;
import java.time.Duration;

public class AppiumTest {

    private AndroidDriver driver;
    private WebDriverWait wait;

    @BeforeClass
    public void setUp() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setDeviceName("device")
                .setAppPackage("com.example.jetsnack")
                .setAppActivity("com.example.jetsnack.ui.MainActivity")
                .setNoReset(true)
                .setFullReset(false);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test
    public void searchAppleSauceFlow() {

        // STEP 1: From Home, tap SEARCH in the bottom navigation
        wait.until(ExpectedConditions.elementToBeClickable(
                        AppiumBy.accessibilityId("SEARCH")))
                .click();

        // STEP 2: Tap the search box (EditText) to focus it / open recent searches
        WebElement searchBox = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.className("android.widget.EditText")));
        searchBox.click();

        // STEP 3: From the dropdown, tap "Apple Sauce"
        wait.until(ExpectedConditions.elementToBeClickable(
                        AppiumBy.androidUIAutomator(
                                "new UiSelector().text(\"Apple Sauce\")")))
                .click();

        // STEP 4: Validate the result page loaded the "Apple sauce" item
        WebElement result = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().textContains(\"Apple sauce\")")));

        Assert.assertTrue(result.isDisplayed(),
                "Apple sauce result page did not load!");

        // Extra validation: the "1 items" count is shown
        WebElement itemCount = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.androidUIAutomator(
                        "new UiSelector().textContains(\"items\")")));
        Assert.assertTrue(itemCount.getText().contains("1"),
                "Expected 1 item in results");

        System.out.println("SUCCESS: Result page loaded -> " + result.getText());
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}