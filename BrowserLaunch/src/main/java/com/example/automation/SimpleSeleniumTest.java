package com.example.automation;
// import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.support.*;

public class SimpleSeleniumTest {


    @FindBy(xpath = "//input[@id='username']")
    static WebElement username;

    @FindBy(xpath = "//input[@id='password']")
    static WebElement password;

    @FindBy(xpath = "//button[text()='Submit']")
    static WebElement login;

    @FindBy(xpath = "//a[text()='Log out']")
    static WebElement logout;





    public static void main(String[] args) {

        //WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        PageFactory.initElements(driver, SimpleSeleniumTest.class);
        

        driver.get("https://practicetestautomation.com/practice-test-login/");
        //WebElement username = driver.findElement(By.xpath("//input[@id='username']"));
        //WebElement password = driver.findElement(By.xpath("//input[@id='password']"));
        //WebElement login = driver.findElement(By.xpath("//button[text()='Submit']"));
        //WebElement logout = driver.findElement(By.xpath("//a[text()='Log out']"));

        // username.sendKeys("student");
        // password.sendKeys("Password123");
        // login.click();
        // logout.click();

     
            loginTest();
        

        }

    public static void loginTest(){
        username.sendKeys("student");
        password.sendKeys("Password123");
        login.click();
        logout.click();


    }

}
 