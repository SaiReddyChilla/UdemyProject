package day43.pack;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class C2 {

	
	@Test
	public void xyz()
	{
		System.out.println("this is xyz from c2 classess....");
	}
	
	@AfterTest
	public void teardown()
	{
		System.out.println("this is  AfterTest method ");
		
	}
}
