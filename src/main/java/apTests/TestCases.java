
package apTests;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
//Selenium Imports
import java.util.logging.Level;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

///

public class TestCases {
    WebDriver driver;

    public TestCases() {
        System.out.println("Constructor: TestCases");

        WebDriverManager.chromedriver().timeout(30).setup();
        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        // Set log level and type
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);

        // Set path for log file
        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "chromedriver.log");

        driver = new ChromeDriver(options);

        // Set browser to maximize and wait
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();
    }

    public void testCase01() {
        System.out.println("Start Test case: testCase01");
        driver.get("https://www.amazon.in/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.titleContains("Amazon"));
        System.out.println("end Test case: testCase01");
    }
    
    public void testCase02(){
        System.out.println("Start Test case: testCase02");
        WebElement searchbox = driver.findElement(By.id("twotabsearchtextbox"));
        searchbox.sendKeys("Text: laptop");
        WebElement submitBtn = driver.findElement(By.id("nav-search-submit-button"));
        submitBtn.click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        List<WebElement> productCards= wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@data-component-type='s-search-result']")));

        for(WebElement card: productCards){
            String visibleText = card.getText();
            if(visibleText.toLowerCase().contains("laptop")){
                System.out.println("Laptop");
                System.out.println("end Test case: testCase02");
                return;
            }
        }
    }

    public void testCase03(){
        System.out.println("Start Test case: testCase03");
        WebElement navlist = driver.findElement(By.xpath("//div[@id='nav-xshop']//a[contains(text(),'Electronics')]"));
        navlist.click();
        System.out.println("URL: "+driver.getCurrentUrl());
        System.out.println("end Test case: testCase03");
    }

}

