package day42testng;

import org.testng.annotations.Test;

public class FirstTestCases {

		@Test(priority=1)
		public void  login()
		{
		System.out.println("Login application..");	
		}
	
	@Test(priority=1)
	public void openapp()
	{
		System.out.println("Application is opened....");
	}
	
	@Test(priority=3)
	public void logout()
	{
		System.out.println("Logout from application....");
	}
}
