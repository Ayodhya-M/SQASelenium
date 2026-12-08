package TestNg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;

public class CartTest {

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

    @DataProvider(name = "loginData")
    public Object[][] loginDataProvider() {
        return new Object[][]{
                {"standard_user", "secret_sauce"}
        };
    }

    @Test(dataProvider = "loginData")
    public void testAddToCart(String username, String password) {
        // Login
        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();

        // Waiting products page to load
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_list")));

        // "Add to Cart" for Sauce Labs Backpack
        WebElement addToCartBtn = driver.findElement(By.id("add-to-cart-sauce-labs-backpack"));
        addToCartBtn.click();
        System.out.println("INFO: Clicked 'Add to Cart'");

        // Checking cart badge updated
        WebElement cartBadge = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("shopping_cart_badge")
        ));
        Assert.assertEquals(cartBadge.getText(), "1", "Cart badge should update to 1");
        System.out.println("SUCCESS: Cart badge updated to 1");

        // Checking button changed to "Remove"
        WebElement removeBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("remove-sauce-labs-backpack")
        ));
        Assert.assertEquals(removeBtn.getText(), "Remove", "Button should change to Remove after adding to cart");
        System.out.println("SUCCESS: Button changed to Remove");


        driver.findElement(By.className("shopping_cart_link")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("cart_item")));


        boolean productVisible = driver.findElement(
                By.xpath("//div[@class='inventory_item_name' and text()='Sauce Labs Backpack']")
        ).isDisplayed();

        Assert.assertTrue(productVisible, "Product is displayed in cart");
        System.out.println("SUCCESS: Product is added to cart page");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
