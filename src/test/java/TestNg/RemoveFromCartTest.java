package TestNg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class RemoveFromCartTest {

    WebDriver driver;
    WebDriverWait wait;
    String url = "https://www.saucedemo.com/";

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(url);

        // Initialize wait
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Login before testing remove
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
    }

    @Test
    public void testRemoveFromCart() {
        // Add an selected item to cart
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        System.out.println("INFO: Added item to cart");

        // Navigate to cart
        driver.findElement(By.id("shopping_cart_container")).click();

        // Remove item from the cart
        driver.findElement(By.id("remove-sauce-labs-backpack")).click();
        System.out.println("INFO: Removed item from cart");

        // Waiting until cart is empty
        wait.until(driver -> driver.findElements(By.className("cart_item")).isEmpty());

        // Checking whether the cart is empty
        List<WebElement> cartItems = driver.findElements(By.className("cart_item"));
        Assert.assertTrue(cartItems.isEmpty(), "Cart should be empty after removing item");

        System.out.println("SUCCESS: Cart is empty");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
