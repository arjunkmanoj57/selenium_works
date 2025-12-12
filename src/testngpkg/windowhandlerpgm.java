package testngpkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class windowhandlerpgm {
	WebDriver driver;
	@BeforeTest
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("");
        driver.manage().window().maximize();
		
	}
	@Test
	public void test()
	{
		String parentwindow=driver.getWindowHandle();
		System.out.println("title of google" + driver.getTitle());
		
		
	}

}
