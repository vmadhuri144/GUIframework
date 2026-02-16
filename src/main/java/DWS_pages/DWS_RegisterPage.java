package DWS_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DWS_RegisterPage {
	public DWS_RegisterPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		
	}

	@FindBy(id="gender-female")
	WebElement gender;
	
	@FindBy(name="FirstName")
	WebElement firstname;
	
	@FindBy(id="LastName")
	WebElement lastname;
	
	@FindBy(id="Email")
	WebElement email;

	@FindBy(id="Password")
	WebElement password;
	
	@FindBy(id="ConfirmPassword")
	WebElement confirmpassword;
	
	@FindBy(name="register-button")
	WebElement registerbtn;
	
	
	public void clickGender() {
		gender.click();
		
	}
	public void enterfirstname(String enterfirstnamevalue) {
		firstname.sendKeys(enterfirstnamevalue);
	}
	public void enterlastname(String enterlastnamevalue) {
		lastname.sendKeys(enterlastnamevalue);
	}
	public void enteremail(String enteremailvalue) {
		email.sendKeys(enteremailvalue);
		
	}
	public void enterpassword(String enterpasswd) {
		password.sendKeys(enterpasswd);
		
	}
	public void enterconfirmpassword(String enterconfirmpasswd) {
		confirmpassword.sendKeys(enterconfirmpasswd);
		
	}
	public void clickregisterbtn() {
		registerbtn.click();
	}
	
}
