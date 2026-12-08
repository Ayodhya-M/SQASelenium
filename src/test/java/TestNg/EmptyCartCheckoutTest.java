package TestNg;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class EmptyCartCheckoutTest {

    WebDriver driver;
    WebDriverWait wait;
    String url = "https://www.saucedemo.com/";

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(url);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    @Test
    public void checkoutWithEmptyCart() throws InterruptedException {
        // Login
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();


        wait.until(ExpectedConditions.urlContains("inventory"));
        System.out.println("INFO: Inventory page loaded");

        // Go to cart (with 0 products)
        driver.get("https://www.saucedemo.com/cart.html");
        wait.until(ExpectedConditions.urlContains("cart"));
        System.out.println("INFO: Cart page loaded (empty)");

        // checkout
        var checkoutBtn = driver.findElement(By.id("checkout"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkoutBtn);


        Thread.sleep(1000);

        // Check whether the page is opened
        boolean checkoutPageOpened = driver.getCurrentUrl().contains("checkout-step-one");

         //negative test

        if (checkoutPageOpened) {
            // BUG: Checkout allowed even with empty cart → intentional fail
            System.out.println("FAILURE: Checkout page opened with empty cart (BUG)");
            Assert.fail("BUG: Checkout page opened even with empty cart!");
        } else {
            // PASS: Expected behavior
            System.out.println("SUCCESS: Checkout blocked on empty cart as expected");
        }
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
