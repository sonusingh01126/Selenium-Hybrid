package tests;

import java.io.IOException;
import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pageObjects.BasePage;
import pageObjects.LoginPage;
import utility.ScreenShot;

public class Login  {
	
	private static final Logger log = LogManager.getLogger(Login.class);
	
	WebDriver driver;
	
	@BeforeClass
	void setUp() { 
		
	       driver = new ChromeDriver();
		
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		log.info("browser launch");
	}
	 
	  
	   
	          
	
	@Test
	void testLogin()  throws IOException, InterruptedException {
		
		LoginPage lp = new LoginPage(driver);
		
		lp.username("Admin");
		lp.passwoed("admin123");
		lp.login();
		log.info("Login succesfull");
		Assert.assertEquals(driver.getTitle(), "OrangeHRM");
		
		log.info("assertion Pass");
		
		System.out.println(driver.getTitle());
		
		Thread.sleep(5000);
		
		ScreenShot shot = new ScreenShot(driver);
		shot.screenshot();
	}
	
	
	@AfterClass 
	void tearDown() throws InterruptedException {
		
		Thread.sleep(5000);
		driver.quit();
	}
	
    

	
	
   }

