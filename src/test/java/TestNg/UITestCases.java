package TestNg;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class UITestCases {
    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

   //Testing the error msg validation
    @Test
    public void verifyLoginErrorMessageUI() {
        driver.findElement(By.id("user-name")).sendKeys("wrong_user");
        driver.findElement(By.id("password")).sendKeys("wrong_pass");
        driver.findElement(By.id("login-button")).click();

        WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-test='error']")));
        Assert.assertTrue(errorMsg.isDisplayed(), "Error message not visible");

        String errorText = errorMsg.getText();
        System.out.println("Error Message Text: " + errorText);

        Dimension size = errorMsg.getSize();
        System.out.println("Error Box Width: " + size.width);
        System.out.println("Error Box Height: " + size.height);

        // Fail intentionally if height < 80
        Assert.assertTrue(size.height > 80, "UI BUG: Error message appears cut off or cramped");
    }

    //Verifying Log in  button
    @Test
    public void verifyLoginButtonUI() throws InterruptedException {
        WebElement loginBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-button")));
        Assert.assertTrue(loginBtn.isDisplayed(), "Login button not visible");
        Assert.assertTrue(loginBtn.isEnabled(), "Login button disabled");

        Point location = loginBtn.getLocation();
        System.out.println("Login button position: " + location);

        Assert.assertTrue(location.getY() > 0, "UI BUG: Login button misplaced on screen");
        Thread.sleep(1000
        );
    }

//Log out without confirmation msg test
    @Test
    public void verifyLogoutConfirmationUI() {
        // Login
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // Open menu
        WebElement menuBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("react-burger-menu-btn")));
        menuBtn.click();

        // Wait until logout link is clickable
        WebElement logoutLink = wait.until(ExpectedConditions.elementToBeClickable(By.id("logout_sidebar_link")));
        logoutLink.click();

        // Check for confirmation message (does not exist, fail intentionally)
        boolean confirmationDisplayed = false;
        try {
            WebElement confirm = driver.findElement(By.id("logout-confirmation")); // hypothetical
            confirmationDisplayed = confirm.isDisplayed();
        } catch (NoSuchElementException e) {
            confirmationDisplayed = false;
        }

        Assert.assertTrue(confirmationDisplayed,
                "UI BUG: Logout confirmation message missing! Test failed as expected.");
    }
    //Testing the  item sorting drop down
    @Test
    public void verifyProductFilterDropDownUI() {
        // Login first
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_list")));

        WebElement dropDown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.className("product_sort_container"))
        );

        System.out.println("Drop-down arrow clickable: " + dropDown.isEnabled());
        System.out.println("Before selection: " + new Select(dropDown).getFirstSelectedOption().getText());


        boolean selectionChanged = false;
        int attempts = 0;

        while (!selectionChanged && attempts < 2) {
            try {
                Select select = new Select(dropDown);

                String beforeSelection = select.getFirstSelectedOption().getText();


                select.selectByIndex(1);

                String afterSelection = select.getFirstSelectedOption().getText();

                selectionChanged = !beforeSelection.equals(afterSelection);

            } catch (StaleElementReferenceException e) {

                dropDown = wait.until(
                        ExpectedConditions.visibilityOfElementLocated(By.className("product_sort_container"))
                );
            }
            attempts++;
        }

        // Assert to fail intentionally if drop-down does not respond
        Assert.assertTrue(selectionChanged, "UI BUG: Drop-down did not respond to selection!");
    }




    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
