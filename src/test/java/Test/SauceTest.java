package Test;

import org.testng.annotations.Test;

import Base.SauceBase;


import utilities.Excelutilities;

public class SauceTest extends SauceBase {

	@Test(priority = 0)
	public void logintest()
	{
		
		
		String xl="C:\\Users\\Admin\\Documents\\Book3.xlsx";
		String sheet="Sheet1";
		int rowcount=Excelutilities.getRowCount(xl, sheet);
		for(int i=1;i<=rowcount;i++)
		{
			String username=Excelutilities.getCellValue(xl, sheet, i, 0);
			System.out.println("username"+username);
			String pwd=Excelutilities.getCellValue(xl, sheet, i, 1);
			System.out.println("password"+pwd);
			sp.setValues(username, pwd);
			sp.buttonClick();
		}
	}
	
	@Test(priority = 1)
	public void addProduct() 
	{
		sp.addtocart();
		sp.checkoutmthd();
	}
	
	@Test(priority = 2)
	public void infotest() throws Exception 
	{
		sp.information("krishna", "priya","653423");
		sp.clickcontinue();
		
	}
	@Test(priority = 3)
	public void logouttest() 
	{
		
		sp.logoutclick();
	}
	
}
