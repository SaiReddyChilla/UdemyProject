package day42testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AdactinHotelapp {
WebDriver driver;

@Test
public void login()
{
	driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://adactinhotelapp.com/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
}

@Test(priority=2)
public void launchApp()
{
	driver.findElement(By.xpath("//input[@name='username']")).sendKeys("reyaz0806");
	driver.findElement(By.xpath("//input[@name='password']")).sendKeys("reyaz123");
	driver.findElement(By.xpath("//input[@name='login']")).click();
}

@Test(priority=3)
public void logout()
{
	driver.quit();
}


}
