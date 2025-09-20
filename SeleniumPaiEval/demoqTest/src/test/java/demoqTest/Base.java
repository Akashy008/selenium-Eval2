package demoqTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Base {
    public WebDriver driver;
    
    @BeforeMethod
    
    public void first () {
    	WebDriverManager.chromedriver().setup();
    	driver = new ChromeDriver();
    	driver.manage().window().maximize();
    	driver.get("https://demoqa.com/");
    }
    @AfterMethod
    public void second() {
    	if(driver != null) {
    		driver.quit();
    	}
    }
}
