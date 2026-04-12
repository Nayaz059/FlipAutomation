package demo.wrappers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here


     */
    
    public void NavigateToSite(WebDriver driver,String url)
    {   
        driver.get(url);
    }

    public void closePopUp(WebDriver driver)
    {
        driver.findElement(By.xpath("//span[@role='button']")).click();
       // click();klm
    }

    public void searchByPorduct(WebDriver driver, String productName)
    {
        driver.findElement(By.xpath("//input[@title='Search for Products, Brands and More']")).sendKeys(productName);


        
        driver.findElement(By.xpath("//input[@title='Search for Products, Brands and More']")).sendKeys(Keys.RETURN);

    }

    public void clickOnFilter(WebDriver driver, String filter)
    {
        driver.findElement(By.xpath("//div[text()='"+filter+"']")).click();
    }

    public String getrating(WebDriver driver)
    {
        return driver.findElement(By.xpath("//div[@class='MKiFS6']")).getText();
    }

   


}
