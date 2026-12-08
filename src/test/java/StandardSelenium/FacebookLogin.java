package StandardSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookLogin {
    public static WebDriver driver;

    static void main(String[] args) {

        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.facebook.com/");


        driver.findElement(By.id("email")).sendKeys("chandana@gmail.com");
        driver.findElement(By.name("pass")).sendKeys("chandana");
        driver.findElement(By.name("login")).click();

    }








}
