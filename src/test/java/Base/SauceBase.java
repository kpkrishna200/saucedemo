package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;


import Page.SaucePage;

public class SauceBase {

	
	public static WebDriver driver;
	public SaucePage sp;
	
	@BeforeTest
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
	}
	
	@BeforeMethod
	public void mthd()
	{
		sp=new SaucePage(driver);
	}
	
	
}
