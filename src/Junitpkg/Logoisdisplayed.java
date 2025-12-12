package Junitpkg;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Logoisdisplayed {
	ChromeDriver driver;
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
  @Test
  public void logomethod()
  {
	  WebElement logo=driver.findElement(By.xpath("//img[@title=\"Rediffmail\"]"));
	  boolean a =logo.isDisplayed();
	  System.out.println("logo is displayed" + a);
  }
  @Test
  public void radiobutton()
  {
	  WebElement radio=driver.findElement(By.xpath("//input[@value='f']"));
	  radio.click();
	  boolean b=radio.isSelected();
	  System.out.println("radio button is selected" + b);
  }
  
  @Test
  public void checkbox()
  {
	  WebElement checkbox=driver.findElement(By.xpath("//input[@class='nomargin']"));
	  checkbox.click();
	  boolean c=checkbox.isSelected();
	  System.out.println("checkbox is selected" + c);
  }
  
  @After
  public void closemthd() {
	  driver.quit();
  }
  }


