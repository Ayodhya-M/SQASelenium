package TestNg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class ProductDetailAndQuantityTest {

    WebDriver driver;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");


        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        System.out.println("INFO: Logged in and inventory page loaded");
    }

    @Test(priority = 1)
    public void validateSingleProductDetails() {

        // Click a single product
        driver.findElement(By.id("item_4_title_link")).click();
        System.out.println("INFO: Opened single product page");

        // Retrieve product details
        String productName =
                driver.findElement(By.className("inventory_details_name")).getText();

        String productPrice =
                driver.findElement(By.className("inventory_details_price")).getText();

        String productDescription =
                driver.findElement(By.className("inventory_details_desc")).getText();

        //Image validation
        WebElement productImage =
                driver.findElement(By.className("inventory_details_img"));

        Assert.assertTrue(productImage.isDisplayed(),
                "Product image is not displayed");

        String imageSrc = productImage.getAttribute("src");
        Assert.assertTrue(imageSrc != null && imageSrc.length() > 0,
                "Product image source is missing");

        // Printing  all product details
        System.out.println("----- PRODUCT DETAILS -----");
        System.out.println("Name        : " + productName);
        System.out.println("Price       : " + productPrice);
        System.out.println("Description : " + productDescription);
        System.out.println("Image SRC   : " + imageSrc);
        System.out.println("---------------------------");

        // Validations of a single product
        Assert.assertTrue(productName.length() > 0, "Product name is missing");
        Assert.assertTrue(productPrice.contains("$"), "Product price not displayed");
        Assert.assertTrue(productDescription.length() > 0, "Product description is missing");

        System.out.println("SUCCESS: Product details including image validated");
    }

    @Test(priority = 2)
    public void validateQuantityIncreaseNotAvailable() {


        boolean quantityOptionAvailable =
                driver.findElements(By.name("quantity")).size() > 0;

        // Known bug so expected to fail deliberately
        Assert.assertTrue(
                quantityOptionAvailable,
                "BUG FOUND: No option to increase quantity for a single product"
        );
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
