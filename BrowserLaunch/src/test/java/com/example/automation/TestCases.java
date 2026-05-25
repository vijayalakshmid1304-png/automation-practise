package com.example.automation;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TestCases {

   PageObjects p1;
   WebDriver driver;
   //Map<String, String> contactData = TestData.contactsTestData();
    
    @BeforeClass
    public void loginPage(){
        driver = Config.launchBrowser();
        driver.manage().window().maximize();
        p1 = PageFactory.initElements(driver, PageObjects.class);
        driver.get(Config.url);
        p1.loginMethod(Config.username, Config.password); 
        //p1.verifyDashboardPage();    
        //p1.contactMethod(contactData);
    
    }

    @Test
    public void dashboardPage(){
        p1.verifyDashboardPage();

    }
    
    @Test
    public void contactPage(){
        // Map<String, String> contacts = new HashMap<>();
        // contacts.put("firstName", "Laxmi");
        // contacts.put("lastName", "Devaraj");
        // contacts.put("email", "laxmi.devaraj@example.com");
        // contacts.put("message", "Hello Selenium");

       //p1.contactMethod();
       // p1.contactMethod("laxmi", "Devaraj","laxmi.Devaraj@example.com", "Hello Selenium");
        Map<String, String> contacts = TestData.contactsTestData();
        p1.contactMethod(contacts);
    }
}
