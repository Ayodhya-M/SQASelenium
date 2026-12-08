package Resuse;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


public class DataProviderExample {
    WebDriver driver;
    String url="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";

    @BeforeMethod
    public void setUp(){
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(url);
    }

    @DataProvider(name="loginData")
        public Object [][] loginDataProvider(){
            return new Object[][]{
                    {"Admin","admin123"},
                    {"wrongUser","wrongPass"},
                    {"Admin","wrongPass"}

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
           driver.findElement(By.name("username")).sendKeys(data_username);
           driver.findElement(By.name("password")).sendKeys(data_password);
           driver.findElement(By.cssSelector("button[type='submit']")).click();
    }




}
