package TestNg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class Assigment_Homepage {

    static WebDriver driver;
    static WebDriverWait wait;
    String url = "https://www.saucedemo.com/";

    @BeforeClass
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
    public void testHomepage(String username, String password) throws InterruptedException {
        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();

        // Wait for products page to load
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Products']")));
        System.out.println("SUCCESS: User logged in and Home page is visible");

        Thread.sleep(2000);
    }

    @Test(dependsOnMethods = {"testHomepage"})
    public void validateAllInventoryProducts() {


        List<WebElement> products = driver.findElements(By.className("inventory_item"));
        System.out.println("INFO: Total products found: " + products.size());

        for (WebElement product : products) {
            WebElement name = product.findElement(By.className("inventory_item_name"));
            WebElement image = product.findElement(By.tagName("img"));
            WebElement price = product.findElement(By.className("inventory_item_price"));

            // Validations for items
            Assert.assertTrue(name.isDisplayed(), "Product name is visible: " + name.getText());
            Assert.assertTrue(image.isDisplayed(), "Product image is visible for: " + name.getText());
            Assert.assertTrue(price.isDisplayed(), "Product price is visible for: " + name.getText());

            // Printing all item details
            System.out.println("PRODUCT DETAILS:");
            System.out.println("Name : " + name.getText());
            System.out.println("Price: " + price.getText());
            System.out.println("Image URL: " + image.getAttribute("src"));
            System.out.println("-------------------------------");
        }

        System.out.println("SUCCESS: All inventory products validated");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
