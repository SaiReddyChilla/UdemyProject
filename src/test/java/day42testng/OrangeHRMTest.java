package day42testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class OrangeHRMTest {

	WebDriver driver;
	
	@Test(priority=1)
	public void login()
	{
		driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	
	@Test(priority=2)
	public void testlog() throws InterruptedException
	{
		Thread.sleep(3000);
	boolean status = driver.findElement(By.xpath("//img[contains(@alt,'company-branding')]")).isDisplayed();
		System.out.println(status);
	}
	
	@Test(priority=3)
	public void testlogin()
	{
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[text()=' Login ']")).click();
	}

	@Test(priority=4)
	public void logout()
	{
	driver.quit(); 
	}
	
}
