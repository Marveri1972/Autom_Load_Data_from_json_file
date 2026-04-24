package souceDemoPOM;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.Reporter;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.time.Duration;

import static org.testng.Reporter.log;

public class Base {
    private static final Logger log = LoggerFactory.getLogger(Base.class);
    private WebDriver driver;
    /*Acciones general a los elementos: click, sendkeys, selectdropdown, checkbox, launchbrowser
      chromedriver set up, waits, methods,  */

    //Constructor
    public Base(WebDriver driver) {
        this.driver = driver;
    }

    //Method set up Webdriver
    public WebDriver setupChromedriver() {
        ChromeOptions chromeOptions = new ChromeOptions();
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver(chromeOptions);
        return driver;
    }

    //Lounch browser method
    public void lounchBrowser(String url){
        try {
            //Block code
            driver.get(url);
            log(">>>> Info: Launching.... " + url);
        }catch(TimeoutException e){  //TODO: cambiar la exception por la correcta
            //Block code
            e.printStackTrace();
        }
    }
    //Reporting Log
    public void log(String message){
        Reporter.log(message);
    }
    //Type
    public void type(String inputText, By locator){
        try {
            driver.findElement(locator).sendKeys(inputText);
            
        }catch (NoSuchElementException e){
            e.printStackTrace();
        }
    }
    //Click
    public void click(By locator){
        try {
            driver.findElement(locator).click();
        }catch(NoSuchElementException e){
            e.printStackTrace();
        }
    }
    //Implicit wait
    public void implicitWait(){
        try {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(GlobalVariables.GENERAL_TIMEOUT));
        }catch(TimeoutException e){
            e.printStackTrace();
        }
    }
    //implicit wait (Overloading)
    public void implicitWait(int timeout){
        try {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeout));
        }catch(TimeoutException e){
            e.printStackTrace();
        }
    }
    //Explicit Wait element present
    public void waitForElementPresent(By locator){
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(GlobalVariables.GENERAL_TIMEOUT));
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        }catch(TimeoutException e){
            e.printStackTrace();
        }
    }
    //Explicit Wait element Not present
    public void waitForElementNotPresent(By locator){
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(GlobalVariables.GENERAL_WAIT_FOR_ELEMENT_NOT_PRESENT));
            wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
        }catch(TimeoutException e){
            e.printStackTrace();
        }
    }
    public boolean isElementDisplayed(By locator) {
        try{
           return driver.findElement(locator).isDisplayed();
        }catch(Exception e) {
            e.printStackTrace();
           return false;
        }
    }
    public void close(){
        driver.close();
    }
    public String getText(By locator){
        try {
            return driver.findElement(locator).getText();
        }catch(NoSuchElementException e){
            e.printStackTrace();
            return null;
      }

    }
    public String getJSONValue(String fileName, String jsonFileObj, String jsonKey){
        try {
            //JSON data
            InputStream inputStream = new FileInputStream(GlobalVariables.PATH_JSON_DATA + fileName +".json");
            JSONObject jsonObject = new JSONObject(new JSONTokener(inputStream));
            //get DATA
            String sjonValue = (String) jsonObject.getJSONObject(jsonFileObj).get(jsonKey);
            return sjonValue;

        } catch (FileNotFoundException e) {
            Assert.fail("JSON file is not found");
            return null;
        }

    }

}

