package StandardSelenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CallingBrowser
{
    static void main(String[] args) throws InterruptedException {
        //Create web driver object and assign it to the chrome driver
        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        //
        driver.get("https://www.sliit.lk/");

        Thread.sleep(5000);
        driver.quit();

    }


}
