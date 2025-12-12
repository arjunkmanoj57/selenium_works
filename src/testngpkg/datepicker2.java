package testngpkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class datepicker2 {
	WebDriver driver;
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.redbus.in/");
		driver.manage().window().maximize();
	}
	
	@Test
	public void datepicker()
	{
		
	}

}
