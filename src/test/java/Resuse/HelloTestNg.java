package Resuse;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HelloTestNg {
    @Test
    public void FacebookLogin(){
        WebDriver driver;
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");


        WebElement email_phone= driver.findElement(By.id("email"));
        WebElement passcode= driver.findElement(By.id("pass"));
        WebElement log= driver.findElement(By.name("login"));


        email_phone.sendKeys("Chandana");
        passcode.sendKeys("Chandana123456");
        log.click();
    }
}
