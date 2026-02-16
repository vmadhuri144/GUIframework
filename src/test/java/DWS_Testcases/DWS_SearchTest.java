package DWS_Testcases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import DWS_pages.DWS_HomePage;

public class DWS_SearchTest {
	@Test
	public void tc1() {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		//create object of homepage and call methods
		DWS_HomePage homepage=new DWS_HomePage(driver);
		homepage.entersearchtext("computers");
		homepage.clicksearchbtn();
		driver.quit();
	}

}
