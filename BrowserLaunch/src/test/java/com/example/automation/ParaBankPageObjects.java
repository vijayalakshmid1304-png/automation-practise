package com.example.automation;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ParaBankPageObjects {

    @FindBy(xpath = "//input[@type='text']")
    WebElement username;

    @FindBy(xpath = "//input[@type='password']")
    WebElement password;

    @FindBy(xpath = "//input[@type='submit']")
    WebElement loginButton;

    public void login(String uname, String pwd){
        username.sendKeys(uname);
        password.sendKeys(pwd);
        loginButton.click();
    }
    
}
