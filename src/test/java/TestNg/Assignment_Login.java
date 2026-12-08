package TestNg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Assignment_Login {
    WebDriver driver;
    String url="https://www.saucedemo.com/";

    @BeforeMethod
    public void setUp(){
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(url);
    }

    @DataProvider(name="loginData")
    public Object [][] loginDataProvider(){
        return new Object[][]{
                {"standard_user","secret_sauce"},
                {"wrongUser","wrongPass"},
                {"standard_user","wrongPass"}

        };

    }

  @DataProvider(name="emptyData")
    public Object [][] emptyDataProvider() {
        return new Object[][]{
                {"", ""}
        };
    }

    @Test(dataProvider="loginData")
    public void testLogin(String data_username,String data_password) throws InterruptedException {
        Thread.sleep(5000);
        driver.findElement(By.id("user-name")).sendKeys(data_username);
        driver.findElement(By.id("password")).sendKeys(data_password);
        driver.findElement(By.id("login-button")).click();

    }

  @Test(dataProvider = "emptyData")
    public void testLogin2(String data_username,String data_password) throws InterruptedException {
        Thread.sleep(5000);
        driver.findElement(By.id("user-name")).sendKeys(data_username);
        driver.findElement(By.id("password")).sendKeys(data_password);
        driver.findElement(By.id("login-button")).click();


    }










}

