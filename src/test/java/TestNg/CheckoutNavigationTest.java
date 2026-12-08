package TestNg;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class CheckoutNavigationTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(25));
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @Test
    public void testCompleteCheckoutFlow() {
        login();
        addProductToCart();
        goToCart();
        goToCheckout();
        fillCheckoutForm();
    }



    public void login() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")))
                .sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        System.out.println("INFO: Logged in successfully");
    }

    public void addProductToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("add-to-cart-sauce-labs-backpack"))).click();
        System.out.println("INFO: Product added to cart");
    }

    public void goToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.className("shopping_cart_link"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("checkout")));
        System.out.println("INFO: Cart page loaded");
    }

    public void goToCheckout() {

        var checkoutBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("checkout")));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", checkoutBtn);


        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("first-name")));
        System.out.println("INFO: Checkout form displayed");
    }

    public void fillCheckoutForm() {
        driver.findElement(By.id("first-name")).sendKeys("Ayodhya");
        driver.findElement(By.id("last-name")).sendKeys("Mithodani");
        driver.findElement(By.id("postal-code")).sendKeys("12345");


        driver.findElement(By.id("continue")).click();
        System.out.println("INFO: Checkout form submitted");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
