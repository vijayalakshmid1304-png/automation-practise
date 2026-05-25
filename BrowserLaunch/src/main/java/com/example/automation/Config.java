package com.example.automation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;


public class Config {


    public static String url = "https://practicetestautomation.com/practice-test-login/";
    public static String username = "student";
    public static String password = "Password123";

    public static WebDriver launchBrowser(){
        // Let WebDriverManager download and set the matching ChromeDriver
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        return new ChromeDriver(options);
    }
}