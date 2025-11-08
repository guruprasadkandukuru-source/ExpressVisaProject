package comExpressVisa.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
 
	@FindBy (xpath = "//img[@src='themes/softed/images/user.PNG']") 
	private WebElement logintIcon ;
	@FindBy (linkText = "Sign Out") private WebElement signoutButton;
	
	@FindBy (linkText = "Calendar")
	private WebElement calenderlink;
	
	@FindBy (linkText = "Leads")
	private WebElement leadslink;
	
	@FindBy (linkText = "Organizations")
	private WebElement organizationlink;
	
	@FindBy (linkText = "Contacts")
	private WebElement conatctslink;
	
	@FindBy (linkText = "Opportunities")
	private WebElement opportunitieslink;
	
	@FindBy(linkText = "Products")
	private WebElement productslink;
	
	@FindBy (linkText="Documents")
	private WebElement documentslink;
	
	@FindBy (linkText = "Email")
	private WebElement emaillink;
	
	@FindBy (linkText ="Trouble Tickets")
	private WebElement troubleTicketslink;
	
	@FindBy(linkText ="Dashboard")
	private WebElement dashboardlink;
	
	@FindBy(linkText = "More")
	private WebElement morelink;
	
	
	
	public WebElement getCalenderlink() {
		return calenderlink;
	}

	public WebElement getLeadslink() {
		return leadslink;
	}

	public WebElement getOrganizationlink() {
		return organizationlink;
	}

	public WebElement getConatctslink() {
		return conatctslink;
	}

	public WebElement getOpportunitieslink() {
		return opportunitieslink;
	}

	public WebElement getProductslink() {
		return productslink;
	}

	public WebElement getDocumentslink() {
		return documentslink;
	}

	public WebElement getEmaillink() {
		return emaillink;
	}

	public WebElement getTroubleTicketslink() {
		return troubleTicketslink;
	}

	public WebElement getDashboardlink() {
		return dashboardlink;
	}

	public WebElement getMorelink() {
		return morelink;
	}

	public HomePage (WebDriver driver){
		PageFactory.initElements(driver,this);
	}

	public WebElement getLogintIcon() {
		return logintIcon;
	}

	public WebElement getSignoutButton() {
		return signoutButton;
	}
	
	
	
}
