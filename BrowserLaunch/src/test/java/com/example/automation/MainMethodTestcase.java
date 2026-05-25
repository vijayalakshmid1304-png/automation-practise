package com.example.automation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.PageFactory;

public class MainMethodTestcase {
    
       static PageObjects p1;
    
    public static void main(String[] args){
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        p1 = PageFactory.initElements(driver, PageObjects.class);
        

        driver.get(Config.url);
        p1.loginMethod(Config.username, Config.password);
    }
}