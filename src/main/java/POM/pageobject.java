package POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;
import java.util.Random;

public class pageobject {

   // public static By inputs = By.xpath("//section[@id=\"examples\"]//following::div[@class='card-footer d-flex justify-content-between align-items-center'][1]");

    WebDriver driver;

    //Constructor that will be automatically called as soon as the object of the class is created
    public void HomePage(WebDriver driver) {
        this.driver=driver;
    }

    //Locator for login button
    By LoginBtn = By.cssSelector("a[href='/inputs']");

    //Method to click login button
    public void clickLogin() throws InterruptedException {
        driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(10));
        driver.findElement(LoginBtn).click();
    }

    //enter all the input to the page
    By input_number=By.xpath("//div[@class='row mb-2']//following::div//child::input");
    By input_Text=By.xpath("//div[@class='row mb-2'][2]//following::div//child::input");
    By pass=By.xpath("//div[@class='row mb-2'][3]//following::div//child::input");
    By date=By.xpath("//div[@class='row mb-2'][4]//following::div//child::input");
    By display = By.xpath("//div[@class='col-md-6 d-flex']//button[@id='btn-display-inputs']");
    By getInput_number=By.id("output-number");
    By getInput_Text = By.id("");
    By getPass=By.id("");

    public  void enter_the_details()
    {
        driver.findElement(input_number).sendKeys("1313843124");
        driver.findElement(input_Text).sendKeys("eiugwef");
        driver.findElement(pass).sendKeys("ajdjunh");
        driver.findElement(date).sendKeys("23-03-1998");
        driver.findElement(display).click();




    }





}
