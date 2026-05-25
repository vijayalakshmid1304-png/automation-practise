package com.example.automation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

public class ParaBankTestCase {

    ParaBankPageObjects paraBank;
    WebDriver driver;

    @Test
    public void login(){
        driver = Config.launchBrowser();
        driver.manage().window().maximize();
        paraBank = PageFactory.initElements(driver, ParaBankPageObjects.class);
        driver.get(Config.url);
        paraBank.login(Config.username, Config.password);

    }
    
}
