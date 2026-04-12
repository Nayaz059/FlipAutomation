package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.*;
import java.beans.Transient;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.time.Duration;
import org.openqa.selenium.WebElement;


// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */

     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @Test
    public void testCase01() throws InterruptedException
    
    {
        Wrappers wrap= new Wrappers();
        String url="https://www.flipkart.com/";
        String productName= "Washing Machine";
        String filteString="Popularity";
        //.get(url);

        wrap.NavigateToSite(driver, url);
        //Thread.sleep(1000);


//         wrap.closePopUp(driver);

        Thread.sleep(1000);

        wrap.searchByPorduct(driver, productName);

        Thread.sleep(1000);

        wrap.clickOnFilter(driver, filteString);

        Thread.sleep(30000);
        
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
 wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@title,'1')]/div/label/div")));
        driver.findElement(By.xpath("//div[contains(@title,'1')]/div/label/div")).click();

        Thread.sleep(1000);

        
        int page=2;
        for(int i=2;i<=15;i++)
        {
            List<WebElement> ratingList= driver.findElements(By.xpath("//div[@class='MKiFS6']"));
        
            List<WebElement> itemDescription= driver.findElements(By.xpath("//div[@class='RG5Slk']"));
            for(int j=0;j<itemDescription.size();j++)
            {
                String rating=ratingList.get(j).getText();
                double ratingNumber= Double.parseDouble(rating);
                if(ratingNumber<=4)
                {
                    System.out.println(itemDescription.get(j).getText());
                }           
            }


            driver.findElement(By.xpath("//a[text()='"+i+"']")).click();
            System.out.println(i);
           // page=page+1;
           Thread.sleep(5000);
        }
    }


     @Test
    public void testCase02() throws InterruptedException
    
    {
        Wrappers wrap= new Wrappers();
        String url="https://www.flipkart.com/";
        String productName= "iPhones";
        String filteString="Popularity";
        //.get(url);

        wrap.NavigateToSite(driver, url);
        //Thread.sleep(1000);

//         WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
// wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@title='Search for Products, Brands and More']")));

//         wrap.closePopUp(driver);

        Thread.sleep(1000);

        wrap.searchByPorduct(driver, productName);

        Thread.sleep(1000);

        //wrap.clickOnFilter(driver, filteString);

        Thread.sleep(3000);

        driver.findElement(By.xpath("//div[@title='10% or more']/div/label/div")).click();

        Thread.sleep(2000);



        
        int page=2;

        String numberPages= driver.findElement(By.xpath("//div[@class='FF6GgS']/span[1]")).getText();

        int pages= Integer.parseInt(numberPages.substring(numberPages.length() - 1));

        for(int i=2;i<=6;i++)
        {
            List<WebElement> discountList= driver.findElements(By.xpath("//div[@class='HQe8jr']/span"));

        List<WebElement> itemDescription= driver.findElements(By.xpath("//div[@class='RG5Slk']"));
            for(int j=0;j<itemDescription.size();j++)
            {
                String discount=discountList.get(j).getText();
                int discountnumber= Integer.parseInt(discount.replace("% off", ""));;
                if(discountnumber>=17)
                {
                    System.out.println(itemDescription.get(j).getText());
                }           
            }
            driver.findElement(By.xpath("//a[text()='"+i+"']")).click();
           // page=page+1;
         //  System.out.println(i);
           Thread.sleep(3000);
        }
    }

@Test
    public void testCase03() throws InterruptedException
    
    {
        Wrappers wrap= new Wrappers();
        String url="https://www.flipkart.com/";
        String productName= "Coffee Mug";
        String filteString="Popularity";
        //.get(url);

        wrap.NavigateToSite(driver, url);
        //Thread.sleep(1000);

//         WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
// wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@title='Search for Products, Brands and More']")));

//         wrap.closePopUp(driver);

        Thread.sleep(1000);

        wrap.searchByPorduct(driver, productName);

        Thread.sleep(1000);

        //wrap.clickOnFilter(driver, filteString);

        Thread.sleep(3000);

        driver.findElement(By.xpath("//div[contains(@title,'4')]/div/label/div")).click();

        Thread.sleep(2000);

     
        int page=2;

        String numberPages= driver.findElement(By.xpath("//div[@class='FF6GgS']/span[1]")).getText();

        int pages= Integer.parseInt(numberPages.substring(numberPages.length() - 1));

         HashMap<String, Integer> itemsViews = new HashMap<>();

        for(int i=2;i<=pages;i++)
        {           
            
            List<WebElement> views= driver.findElements(By.xpath("//div[@class='a7saXW WDsrYC']/span[2]"));

            List<WebElement> itemDescription= driver.findElements(By.xpath("//*[@id=\"container\"]/div/div[3]/div/div[2]/div/div/div/div/a[2]") );
            
            //System.out.println(itemDescription.size());
            for(int j=0;j<itemDescription.size();j++)
            {
                String tempview=views.get(j).getText();
                // System.out.println("insinsindin");
                // System.out.println(itemDescription);
                tempview=tempview.replace("(", "");
                tempview=tempview.replace(")","");
                tempview=tempview.replace(",","");
                
                int viewInt= Integer.parseInt(tempview);

               itemsViews.put(itemDescription.get(j).getText(), viewInt);  
               
              
            }
            driver.findElement(By.xpath("//a[text()='"+i+"']")).click();
           // page=page+1;
         //  System.out.println(i);
         // System.out.println(itemsViews.size());
           Thread.sleep(3000);
        }
        
          List<Map.Entry<String, Integer>> entryList = new ArrayList<>(itemsViews.entrySet());

        // Sort the list by value using Map.Entry.comparingByValue()
        entryList.sort(Map.Entry.comparingByValue());

        for(int i=0;i<5;i++)
        {
            System.out.println(entryList.get(i));
        }

    }

     

    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}