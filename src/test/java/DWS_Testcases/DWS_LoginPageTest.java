package DWS_Testcases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import DWS_pages.DWS_HomePage;
import DWS_pages.DWS_LoginPage;

public class DWS_LoginPageTest {
	
	@Test
	public void TC3() throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		
		//create object of homepage
		DWS_HomePage homepage=new DWS_HomePage(driver);
		homepage.clickloginlink();
		Thread.sleep(2000);
		//create objcet of login link;
		DWS_LoginPage loginpage=new DWS_LoginPage(driver);
		loginpage.enteremailid("vittamadhusele@gmail.com");
		Thread.sleep(2000);
		loginpage.enterpassword("abc@123");
		Thread.sleep(2000);
		loginpage.clickonloginbtn();
		Thread.sleep(2000);
		driver.quit();
		
	}
	
	
	
	@Test
	public void sample() {
		System.out.println("ok");
		String URL=System.getProperty("url");
		String BROWSER=System.getProperty("browser");
		String USERNAME=System.getProperty("username");
		String PASSWORD=System.getProperty("password");
		System.out.println(URL);
		System.out.println(BROWSER);
		System.out.println(BROWSER);
		System.out.println(USERNAME);
		System.out.println(PASSWORD);
	}
	public void sample2() {
		System.out.println("ok");
	}

}
