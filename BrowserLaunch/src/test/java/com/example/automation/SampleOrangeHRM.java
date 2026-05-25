package com.example.automation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.support.*;

public class SampleOrangeHRM {

    @FindBy(xpath ="//input[@name='username']")
    static WebElement username;

    @FindBy(xpath ="//input[@type='password']")
    static WebElement password;

    @FindBy(xpath = "//button[text() =\" Login \"]")
    static WebElement loginButton;

    

    public static void main(String args[]){

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        PageFactory.initElements(driver, SampleOrangeHRM.class);
        username.sendKeys("Admin");
        password.sendKeys("admin123");
        loginButton.click();
    }
    
}
