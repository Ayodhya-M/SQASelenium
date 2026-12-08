package TestNg;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class MenuNavigationTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Login
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // Wait for Products page
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[text()='Products']")));
    }

    /* ------------------ HELPER METHODS ------------------ */

    private void openMenu() {
        WebElement menuBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("react-burger-menu-btn")));
        menuBtn.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("bm-menu-wrap")));
    }

    private void jsClick(By locator) {
        WebElement element = wait.until(
                ExpectedConditions.presenceOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    /* ------------------ TEST CASES ------------------ */

    @Test
    public void verifyAllItemsMenu() throws InterruptedException {
        openMenu();
        jsClick(By.id("inventory_sidebar_link"));

        Assert.assertTrue(
                driver.findElement(By.xpath("//span[text()='Products']")).isDisplayed());

        System.out.println("PASS: All Items menu navigates to Products page");
        Thread.sleep(1000);
    }

    @Test
    public void verifyAboutMenu() throws InterruptedException {
        openMenu();
        jsClick(By.id("about_sidebar_link"));

        wait.until(ExpectedConditions.urlContains("saucelabs"));
        Assert.assertTrue(driver.getCurrentUrl().contains("saucelabs"));

        System.out.println("PASS: About menu navigates correctly");
        Thread.sleep(1000);
    }

    @Test
    public void verifyResetAppStateMenu() throws InterruptedException {
        openMenu();
        jsClick(By.id("reset_sidebar_link"));

        System.out.println("PASS: Reset App State clicked successfully");
        Thread.sleep(1000);
    }

    @Test
    public void verifyLogoutMenu() throws InterruptedException {
        openMenu();
        jsClick(By.id("logout_sidebar_link"));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("login-button")));

        Assert.assertTrue(
                driver.findElement(By.id("login-button")).isDisplayed());

        System.out.println("PASS: Logout redirects to Login page");
        Thread.sleep(1000);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
