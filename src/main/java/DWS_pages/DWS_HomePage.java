package DWS_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DWS_HomePage {
	//construtor
	public DWS_HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		
	}
	//webelements
	@FindBy(id="small-searchterms")
	WebElement searchtxt;
	//search btn
	@FindBy(xpath="//input[@type='submit']")
	WebElement searchbtn;
	//register web element
	@FindBy(linkText ="Register")
	WebElement registerlink;
	
	@FindBy(linkText="Log in")
	WebElement loginlink;
	
	
	
	//Actions or methods of webelement
	public void entersearchtext(String value) {
	//searchtxt.sendKeys("mobiles");	
	searchtxt.sendKeys(value);
	
	}
	public void clicksearchbtn() {
		searchbtn.click();
	}
	
	public void clickregisterlink() {
		registerlink.click();
	}
	public void clickloginlink() {
		loginlink.click();
	}
	
	
}
