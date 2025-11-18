package day43.pack;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class C1 {

	
	@Test
	public void abc()
	{
		System.out.println("this is abc from c1 class");
	}
	@BeforeTest
	public void setup()
	{
		System.out.println("this is Before method....");
	}
}
