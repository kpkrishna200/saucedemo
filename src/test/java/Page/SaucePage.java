package Page;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SaucePage {

	
WebDriver driver;
	
	@FindBy(id = "user-name")
	WebElement username;
	@FindBy(id="password")
	WebElement password;
	@FindBy(id= "login-button")
	WebElement button;
	@FindBy(xpath = "//*[@id=\"add-to-cart-sauce-labs-backpack\"]")
	WebElement add1;
	@FindBy(xpath = "//*[@id=\"add-to-cart-sauce-labs-bolt-t-shirt\"]")
	WebElement add2;
	@FindBy(xpath = "//*[@id=\"add-to-cart-sauce-labs-onesie\"]")
	WebElement add3;
	@FindBy(xpath = "//*[@id=\"add-to-cart-sauce-labs-bike-light\"]")
	WebElement add4;
	@FindBy(xpath = "//*[@id=\"add-to-cart-sauce-labs-fleece-jacket\"]")
	WebElement add5;
	@FindBy(xpath = "//*[@id=\"add-to-cart-test.allthethings()-t-shirt-(red)\"]")
	WebElement add6;
	@FindBy(xpath = "//*[@id=\"shopping_cart_container\"]/a")
	WebElement cart;
	@FindBy(id = "checkout")
	WebElement checkout;
	@FindBy(name = "firstName")
	WebElement fn;
	@FindBy(name = "lastName")
	WebElement ln;
	@FindBy(name = "postalCode")
	WebElement zipcode;
	@FindBy(name = "continue")
	WebElement continu;
	@FindBy(id = "finish")
	WebElement finish;
	@FindBy(id = "back-to-products")
	WebElement back;
	@FindBy(id = "react-burger-menu-btn")
	WebElement hamburger;
	@FindBy(id = "logout_sidebar_link")
	WebElement logout;
	
	
	
	public SaucePage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	public void setValues(String unvalue,String pswd)
	{
		username.clear();
		username.sendKeys(unvalue);
		password.clear();
		password.sendKeys(pswd);
	}
	
	public void buttonClick()
	{
		button.click();
	}
	
//	public void addToCart() throws Exception
//	{
//		int total=add.size();
//		
//		for(int i=0;i<total;i++)
//		{
//			
//			WebElement product= add.get(i);
//			Thread.sleep(2000);
//			try {
//				product.click();
//				
//			} catch (Exception e) {
//				
//				System.out.println( e.getMessage());
//			}
//			
//		}
//	}
	
	public void addtocart()
	{
		
		add1.click();
		add2.click();
		add3.click();
		add4.click();
		add5.click();
		add6.click();
		cart.click();
	}
	
	public void checkoutmthd()
	{
		checkout.click();
	}
	
	public void information(String fname, String lname,String zip)
	{
		fn.sendKeys(fname);
		ln.sendKeys(lname);
		zipcode.sendKeys(zip);
	}
	
	public void clickcontinue() throws Exception
	{
		continu.click();
		Thread.sleep(2000);
		finish.click();
		back.click();
		hamburger.click();
	}
		
	public void logoutclick()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    // Open menu first
	    WebElement logout = wait.until(ExpectedConditions.elementToBeClickable(By.xpath( "//a[@id='logout_sidebar_link']")));
	    
		logout.click();
	}
}
