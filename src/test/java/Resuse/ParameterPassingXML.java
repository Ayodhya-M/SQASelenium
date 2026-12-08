package Resuse;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParameterPassingXML {

    String BaseURL="https://www.facebook.com/";
    WebDriver driver;

    @BeforeTest
    public void BeforeTestMethod(){
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(BaseURL);
    }

    @Test
    @Parameters({"username","password"})
    public void LoginUi(String username,String password) {
        WebElement email=driver.findElement(By.id("email"));
        WebElement Password=driver.findElement(By.id("pass"));
        WebElement login_btn=driver.findElement(By.name("login"));

        email.sendKeys(username);
        Password.sendKeys(password);
        login_btn.click();
    }




}
