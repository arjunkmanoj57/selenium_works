package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class paramspgm2 {
	ChromeDriver driver;
	@BeforeTest
	public void setup() {
		driver =new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}
     @Parameters({"Username","Password"})                                                                                   	
	@Test
	public void login(String Username,String Password)
	{
    	 
		WebElement user=driver.findElement(By.xpath("//input[@id='email']"));
		user.sendKeys("abc");
		WebElement pass=driver.findElement(By.xpath("//input[@id='pass']"));
		pass.sendKeys("123");
		WebElement submit=driver.findElement(By.xpath("//button[@name='login']"));
		submit.click();
	}
    @AfterTest
	public void teardown()
	{
		driver.quit();
	}
}
	

