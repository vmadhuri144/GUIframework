package DWS_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DWS_LoginPage {
public DWS_LoginPage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}
  @FindBy(id="Email")
  WebElement emailtextfeild;
  @FindBy(id="Password")
  WebElement passwordtextfeild;
  @FindBy(xpath = "(//input[@type='submit'])[2]")
  WebElement loginbtn;
  
  
  public void enteremailid(String value) {
	  emailtextfeild.sendKeys(value);
  }
  public void enterpassword(String value) {
	  passwordtextfeild.sendKeys(value);
  }
  public void clickonloginbtn() {
	  loginbtn.click();
  }
}
