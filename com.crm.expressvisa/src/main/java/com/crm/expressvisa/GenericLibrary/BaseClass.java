package com.crm.expressvisa.GenericLibrary;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

import comExpressVisa.ObjectRepository.HomePage;
import comExpressVisa.ObjectRepository.LoginPage;

public class BaseClass {
   public WebDriver driver;
    FileUtility f = new FileUtility();
	seleniumUtitlity sutil = new seleniumUtitlity();
	
	
    @Test 
    @BeforeSuite
    public void dataBaseConnection() {
    	Reporter.log("database connected",true);
    }
    
    
    @BeforeTest
    public void launchBrowser(@Optional("chrome") String BROWSER, Object url) throws IOException {
    	if(BROWSER.equals("chrome"))
    	  driver = new ChromeDriver();
    
    else if(BROWSER.equals("firefox")) {
    driver = new FirefoxDriver();
    	
    } else if(BROWSER.equals("edge")) {
    	driver = new EdgeDriver();
    }else {
    	   driver = new ChromeDriver();
    }
    
    	sutil.maximize(driver);
    	sutil.implicitWait(driver);
    	FileUtility f = new FileUtility();
    	String URL =f.readDatafromProperty("url");
    	sutil.navigateToApplication(driver, URL);
	Reporter.log("Browser launched",true);
} 
    
    
    @BeforeMethod
    public void logIn() throws IOException {
    	String un = f.readDatafromProperty("username");
    	String pwd = f.readDatafromProperty("password");
    	LoginPage lp = new LoginPage(driver);
    	lp.Login(driver,un,pwd);
    	Reporter.log("Login Successfully",true);
    }
    
    
    @AfterMethod
    public void logOut() {
    	HomePage hp = new HomePage(driver);
    WebElement element = hp.getLogintIcon();
    sutil.mouseover(driver, element);
    hp.getSignoutButton().click();
    Reporter.log("Successfully logOut",true);
    
    }
    
    
    @AfterTest
    public void browserClosed() {
    	sutil.closeBrowser(driver);
    	Reporter.log("Browser closed",true);
    }
    
    
    @AfterSuite
    public void databaseDisConnected() {
    	
    	Reporter.log("Database Disconnected",true);
    }
    
}
