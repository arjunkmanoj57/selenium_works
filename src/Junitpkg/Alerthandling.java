package Junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerthandling {
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/User/OneDrive/Desktop/Alert.html");
		driver.manage().window().maximize();
	}
	@Test
	public void alertmthd() throws Exception
	{
	driver.findElement(By.xpath("/html/body/input[1]")).click();
	Alert alrt=driver.switchTo().alert();
	String text=alrt.getText();
	System.out.println("alert text=" + text);
	
	Thread.sleep(2000);
	alrt.accept();
	
	driver.findElement(By.xpath("/html/body/input[2]")).sendKeys("abc");
	driver.findElement(By.xpath("/html/body/input[3]")).sendKeys("abc");
	driver.findElement(By.xpath("/html/body/input[4]")).click();
	}
	}

