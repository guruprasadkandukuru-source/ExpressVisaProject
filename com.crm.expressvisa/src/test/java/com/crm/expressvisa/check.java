package com.crm.expressvisa;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.expressvisa.GenericLibrary.BaseClass;
import com.crm.expressvisa.GenericLibrary.ListenerImplementation;

import comExpressVisa.ObjectRepository.HomePage;
import comExpressVisa.ObjectRepository.OrgPage;
import comExpressVisa.ObjectRepository.WaitingTime;
@Listeners(ListenerImplementation.class)
public class check extends BaseClass {
	@Test
	public void test() throws InterruptedException {
		HomePage hp = new HomePage(driver) ;
		hp.getOrganizationlink().click();
		OrgPage op = new OrgPage(driver);
		op.getPlusIcon().click();
		
		
		
	}

}
