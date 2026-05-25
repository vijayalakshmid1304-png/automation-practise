package com.example.automation;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.testng.Assert;


public class PageObjects{


    @FindBy(xpath = "//input[@id='username']")
    WebElement username;

    @FindBy(xpath = "//input[@id='password']")
    WebElement password;

    @FindBy(xpath = "//button[text()='Submit']")
    WebElement login;

    @FindBy(xpath = "//a[text()='Log out']")
    WebElement logout;

    @FindBy(xpath = "//a[text()='Contact']")
    WebElement contact;

    @FindBy(xpath ="//input[@id='wpforms-161-field_0']")
    WebElement name;

    @FindBy(xpath = "//input[@id='wpforms-161-field_0-last']")
    WebElement lastname;

    @FindBy(xpath = "//input[@id='wpforms-161-field_1']")
    WebElement email;

    @FindBy(xpath = "//textarea[@id='wpforms-161-field_2']")
    WebElement message;

    @FindBy(xpath = "//button[@id='wpforms-submit-161']")
    WebElement submit;

    @FindBy(xpath = "//h1[text()='Logged In Successfully']")
    WebElement loginSuccessMessage;

    @FindBy(xpath = "//strong[text()='Congratulations student. You successfully logged in!']")
    WebElement loginCongratsText;

    @FindBy(xpath = "//a[text()='Home']")
    WebElement homeButton;

    @FindBy(xpath = "//a[text()='Practice']")
    WebElement practiceButton;

    @FindBy(xpath = "//a[text()='Courses']")
    WebElement courseButton;

    @FindBy(xpath = "//a[text()='Blog']")
    WebElement blogButton;



    public void loginMethod(String uname, String pwd){
        username.sendKeys(uname);
        password.sendKeys(pwd);
        login.click();
        
    }

    public void verifyDashboardPage(){
        Assert.assertTrue(loginSuccessMessage.isDisplayed(), "Login success measage is not displayed, login might have failed.");
        Assert.assertTrue(loginCongratsText.isDisplayed(), "Congratulations text is not displayed, login might have failed.");
        Assert.assertTrue(homeButton.isDisplayed(), "Home button is not displayed, login might have failed.");
        Assert.assertTrue(practiceButton.isDisplayed(), "Practice button is not displayed, login might have failed.");
        Assert.assertTrue(courseButton.isDisplayed(), "Course button is not displayed, login might have failed.");
        Assert.assertTrue(blogButton.isDisplayed(), "Blog button is not displayed, login might have failed.");
        Assert.assertTrue(contact.isDisplayed(), "contact field is not displayed, login might have failed.");
        Assert.assertTrue(logout.isDisplayed(), "Logout button is not displayed, login might have failed.");
    }


    /*
        inside method  we are directly passing values.
    */

    // public void contactMethod(){
    //     contact.click();
    //     name.sendKeys("Laxmi");
    //     lastname.sendKeys("Devaraj");
    //     email.sendKeys("laxmi.devaraj@example.com");
    //     message.sendKeys("Hello Selenium");
    //     submit.click();
    //     logout.click();
    // }

    /*
        using parameterization we can pass values from test cases.
    */
    // public void contactMethod(String fname,String lname,String emailId,String msg){
    //     contact.click();
    //     name.sendKeys(fname);
    //     lastname.sendKeys(lname);
    //     email.sendKeys(emailId);
    //     message.sendKeys(msg);
    //     submit.click();
    // }

    /*
        using map we can pass multiple values in single parameter and we can also use same method for different set of data.
     */
    // public void contactMethod(){
    //     Map<String, String> contacts = new HashMap<>();
    //     contacts.put("firstName", "LAxmi");
    //     contacts.put("lastname", "Devaraj");
    //     contacts.put("email", "laxmi.devaraj@example.com");
    //     contacts.put("msg", "hello selenium java");

    //     contact.click();
    //     name.sendKeys(contacts.get("firstName"));
    //     lastname.sendKeys(contacts.get("lastname"));
    //     email.sendKeys(contacts.get("email"));
    //     message.sendKeys(contacts.get("msg"));
    //     submit.click();
    // }

    /*
        using map from test data class we can pass multiple values in single parameter and we can also use same method for different set of data.
     */
       
        public void contactMethod(Map<String, String> contacts){
      
        contact.click();
        name.sendKeys(contacts.get("firstName"));
        lastname.sendKeys(contacts.get("lastName"));
        email.sendKeys(contacts.get("email"));
        message.sendKeys(contacts.get("message"));
        submit.click();
        }
    }
