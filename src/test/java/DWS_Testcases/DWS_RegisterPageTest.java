package DWS_Testcases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import DWS_pages.DWS_HomePage;
import DWS_pages.DWS_RegisterPage;

public class DWS_RegisterPageTest {
	@Test
	public void tc2() throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		//create object of home page
		DWS_HomePage homepage=new DWS_HomePage(driver);
		homepage.clickregisterlink();
		//create object of registerpage
		DWS_RegisterPage registerpage=new DWS_RegisterPage(driver);
		registerpage.clickGender();
		Thread.sleep(2000);
		registerpage.enterfirstname("madhuri");
		Thread.sleep(2000);
		registerpage.enterlastname("vitta");
		Thread.sleep(2000);
		registerpage.enteremail("vittamadhusele@gmail.com");
		Thread.sleep(2000);
		registerpage.enterpassword("abc@123");
		registerpage.enterconfirmpassword("abc@123");
		Thread.sleep(2000);
		registerpage.clickregisterbtn();
		Thread.sleep(2000);
		driver.quit();
		
		
	}
	

}  
