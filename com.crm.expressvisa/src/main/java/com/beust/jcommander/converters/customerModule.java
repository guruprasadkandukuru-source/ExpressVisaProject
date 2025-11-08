package com.beust.jcommander.converters;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class customerModule {
 
	@Test(priority=1,invocationCount=2)
	public void editCustomer() {
		Reporter.log("editCustomer",true);
	}
	@Test
	public void register() {
		Reporter.log("registerCusstomer",true);
	}
	@Test
	 public void delete() {
		Reporter.log("delete Customer",true);
	}
	@BeforeMethod
	public void login() {
		Reporter.log("Login",true);
	}
	@AfterMethod
	public void logout() {
		Reporter.log("logout",true);
	}
	@BeforeClass
	public void open() {
		Reporter.log("openBrowser",true);
	}
	@AfterClass
	public void close() {
		Reporter.log("browser closed",true);
	}
	
}
