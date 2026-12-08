package StandardSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class WebElementsAutomation {
    public static WebDriver driver;

    static void main(String[] args) {
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("file:///C:/Users/mitho/OneDrive/Desktop/QA-Course/Lecture_Slides/Web%20Test%20Automation-20251217T082016Z-1-001/Web%20Test%20Automation/Web%20Test%20Automation/Practical%20Resources/Web%20Elements.html");


        OptionButton();
        CheckBox();
        ComboArray();
        Button();
        TextBox();



    }
    public static void OptionButton(){
        WebElement option1=driver.findElement(By.id("vfb-7-1"));
        WebElement option2=driver.findElement(By.id("vfb-7-2"));
        WebElement option3=driver.findElement(By.id("vfb-7-3"));

        //Trigger the action
        option1.click();
        if(option1.isSelected()){
            System.out.println("Option 1 has been selected");
        }
        else{
            System.out.println("Option button 1 is not selected");
        }
    }

    public static void CheckBox(){
        WebElement check1=driver.findElement(By.id("vfb-6-0"));
        WebElement check2=driver.findElement(By.id("vfb-6-1"));
         check1.click();
         //check2.click();
         if(check1.isSelected()){
             System.out.println("Checkboz 1 has been selected");
         } else if (check1.isSelected()&&check2.isSelected()) {
             System.out.println("Both are selected");

         }
    }

    public static void ComboArray() {
        Select comboBox_fruits = new Select(driver.findElement(By.id("fruits")));

        comboBox_fruits.selectByVisibleText("Banana");
        System.out.println("Banana was select");

        comboBox_fruits.selectByIndex(0);
        System.out.println("Banana by id");


    }

    public static void Button(){
        WebElement btn=driver.findElement(By.name("submit"));
        btn.click();
        System.out.println("Button was clicked");

    }
    public static void TextBox(){
        WebElement text=driver.findElement(By.name("userName"));
        text.sendKeys("Harsha");
    }








}
