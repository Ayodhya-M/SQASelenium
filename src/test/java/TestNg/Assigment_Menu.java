package TestNg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Assigment_Menu {
    WebDriver driver;
    String url = "https://www.saucedemo.com/";

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(url);
    }

    @DataProvider(name = "loginData")
    public Object[][] loginDataProvider() {
        return new Object[][]{
                {"standard_user", "secret_sauce"}
        };
    }

    @Test(dataProvider = "loginData")
    public void testLogin(String data_username, String data_password) throws InterruptedException {

        // Login
        driver.findElement(By.id("user-name")).sendKeys(data_username);
        driver.findElement(By.id("password")).sendKeys(data_password);
        driver.findElement(By.id("login-button")).click();

        // Open hamburger menu
        driver.findElement(By.id("react-burger-menu-btn")).click();
        Thread.sleep(1000); // wait for menu animation


            // Verify menu is visible
            boolean menuVisible = driver
                    .findElement(By.xpath("//*[@id=\"menu_button_container\"]/div/div[2]/div[1]/nav"))
                    .isDisplayed();

            Assert.assertTrue(menuVisible, "Login successful - Menu is displayed");
            System.out.println("SUCCESS: Hamburger menu opened successfully");

            // Click close button

    }
}
