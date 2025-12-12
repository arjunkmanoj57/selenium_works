package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class groupingpgm2 {
	ChromeDriver driver;
	@BeforeTest(alwaysRun=true)
	public void setup() {
		System.out.println("@beforetest method");
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
	}
	@Test(priority=1,groups="verify")
	public void urlvalidation() 
	{
		System.out.println("url validation");
		String url=driver.getCurrentUrl();
		System.out.println(url);
	}
	@Test(priority=2,groups="verify")
	public void titleval()
	{
		System.out.println("title validation");
		String title=driver.getTitle();
		System.out.println(title);
	}
	
	@Test(priority=3,groups={"logingrp","verify"})
	public void login()
	{
		WebElement user=driver.findElement(By.xpath("//input[@id='email']"));
	    user.sendKeys("abc");
		WebElement pass=driver.findElement(By.xpath("//input[@id='pass']"));
		pass.sendKeys("123");
		WebElement submit=driver.findElement(By.xpath("//button[@name='login']"));
		submit.click();
				
	}
	@AfterTest(alwaysRun=true)
	public void teardown()
	{
		driver.quit();
	}
}
