package utils;

import POM.pageobject;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;


import java.util.Random;

public class launch {

    private static WebDriver driver = new EdgeDriver();
    pageobject b = new pageobject();
    public void launchpage(String page) throws InterruptedException {
        System.setProperty("webdriver.edge.driver", "C:\\Users\\AC827PL\\edgedriver_win64\\msedgedriver.exe");

        // Instantiate the EdgeDriver
        //WebDriver driver = new EdgeDriver();
        driver.get(page);
        driver.manage().window().maximize();
        System.out.println("Page title is: " + driver.getTitle());


    }
     public  static void stringscroll()
     {
         WebElement e = driver.findElement(By.cssSelector("a[href='/inputs']"));
         JavascriptExecutor js = (JavascriptExecutor) driver;
         // Scroll to the specific position
         js.executeScript("arguments[0].scrollIntoView();", e);
     }
    public void afterLaunch() throws InterruptedException {

        b.HomePage(driver);
        stringscroll();
        b.clickLogin();

    }
    public void enter_all_mandatoryfeilds()
    {
        b.enter_the_details();

        driver.quit();
    }




}
