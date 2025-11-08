package comExpressVisa.ObjectRepository;

import java.net.http.WebSocket;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class OrgPage {

	@FindBy (xpath = "//img[@alt='Create Organization...']")
	private WebElement PlusIcon;
	
	@FindBy (xpath = "//input[@name='accountname']")
	private WebElement OrgName;
	
	@FindBy (xpath = "//input[@name='website']")
	private WebElement Website;
	
	@FindBy (xpath = "//input[@name='tickersymbol']")
	private WebElement tickersymbol;
	
	@FindBy (xpath = "//input[@id='employees']")
	private WebElement employees;
	
	@FindBy (xpath = "//input[@id='email2']")
	private WebElement Otheremail;
	
	@FindBy (xpath = "//select[@name='industry']")
	private WebElement industry;
	
	@FindBy (xpath = "//select[@name='accounttype']")
	private WebElement Type;
	
	@FindBy (xpath = "//input[@name='emailoptout']")
	private WebElement emailoptout;
	
	@FindBy (xpath = "//input[@value='U']")
	private WebElement assignedToUser;
	
	@FindBy (xpath = "//input[@value='T']")
	private WebElement assignedToGoup;
	
	@FindBy (xpath = "//select[@name='assigned_group_id']")
	private WebElement assToGroupDropDown;
	
	
	
	public WebElement getOrgName() {
		return OrgName;
	}

	public WebElement getWebsite() {
		return Website;
	}

	public WebElement getTickersymbol() {
		return tickersymbol;
	}

	public WebElement getEmployees() {
		return employees;
	}

	public WebElement getOtheremail() {
		return Otheremail;
	}

	public WebElement getIndustry() {
		return industry;
	}

	public WebElement getType() {
		return Type;
	}

	public WebElement getEmailoptout() {
		return emailoptout;
	}

	public WebElement getAssignedToUser() {
		return assignedToUser;
	}

	public WebElement getAssignedToGoup() {
		return assignedToGoup;
	}

	public WebElement getAssToGroupDropDown() {
		return assToGroupDropDown;
	}

	public OrgPage(WebDriver driver) {
		PageFactory.initElements(driver, PlusIcon);
	}

	public WebElement getPlusIcon() {
		return PlusIcon;
	}
}
