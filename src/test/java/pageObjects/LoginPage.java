package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.DataProvider;

public class LoginPage {
	
	
	WebDriver driver;
	
	//Constructor
	
	public LoginPage( WebDriver driver)
	{
		 this.driver = driver;
		PageFactory.initElements(driver, this);
		
	
	}
	
	
	//Locators
	
	@FindBy(xpath = "//*[@name=\"username\"]") WebElement TxtUser;
	@FindBy(xpath = "//*[@name=\"password\"]") WebElement TxtPwd;
	@FindBy(xpath = "//*[@type=\"submit\"]") WebElement Login;
	
	
	//Methods
	
	
	public void username(String Username) {
		
		TxtUser.sendKeys(Username);
		
	}
	
	public void passwoed(String Password) {
		
		TxtPwd.sendKeys(Password);
		
	}
	
	public void login() {
		
		  Login.click();
	}
	
	
	
	
	
	}
	
	


