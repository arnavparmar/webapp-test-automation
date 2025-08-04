package com.setup;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;

public class LoginPage {

    WebDriver wldriver;

    public LoginPage(WebDriver wrdriver) {
        System.out.println("In Login Page object class");
        wldriver = wrdriver;
        PageFactory.initElements(wldriver, this);
    }

    @FindBy(xpath = "//input[@id='username']")
    public WebElement txtUsername;

    @FindBy(xpath = "//input[@id='password']")
    public WebElement txtPassword;

    @FindBy(xpath = "//button[@id='submit']")
    public WebElement btnLogin;

    @FindBy(xpath = "//a[text()='Log out']")
    public WebElement logOut;

    public void setUserName(String uname) {
        System.out.println("in set user name " + uname);
       wldriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        txtUsername.sendKeys(uname);
        System.out.println("After enter in user name");
    }

    //Function to Enter password
    public void setPwd(String pwd) {
        System.out.println("in set password" + pwd);
        txtPassword.sendKeys(pwd);
    }

    public void logout() {

        logOut.click();
        System.out.println("Logout");
    }
}








