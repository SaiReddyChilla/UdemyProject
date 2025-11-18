package day43;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class BeforeAfterClassAnnotations {

	
	@BeforeClass()
	public void login()
	{
		System.out.println("login application usin Before class");
	}
	
	@AfterClass()
	public void logout()
	{
		System.out.println("logout application using AfterClass");
	}
	
	
	@Test(priority=1)
	public void search()
	{
		System.out.println("this is search method...");
	}
	
	@Test(priority=2)
	public void advancedSearch()
	{
		System.out.println("this advanced search....");
	}
}
