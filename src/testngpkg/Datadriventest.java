package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class Datadriventest {
	ChromeDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
	}
	@Test
	public void login()
	{
		WebElement user=driver.findElement(By.xpath("//*[@id=\"username\"]"));
		user.sendKeys("student");
		
		WebElement password=driver.findElement(By.xpath("//*[@id=\"password\"]"));
		password.sendKeys("Password123");
		
		WebElement submit=driver.findElement(By.xpath("//*[@id=\"submit\"]"));
		submit.click();
		
		String Expected=("https://practicetestautomation.com/logged-in-successfully/");
		String actual=driver.getCurrentUrl();
		
		//if(Expected.equals(actual))
		//{
		//System.out.println("Login successfully");
		//}
		//else
		//{
			//System.out.println("Login failed");
		//}
       Assert.assertEquals(Expected,actual);
       System.out.println("Login passed");
    }
}
