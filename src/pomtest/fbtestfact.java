package pomtest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pomclass.fbloginfact;


public class fbtestfact {
	WebDriver driver;
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}

	@Test
	public void testlogin() {
		fbloginfact ob=new fbloginfact(driver);//call constructor of fbloginpage,
		ob.setvalues("bv@gmail.com","abcd");
		ob.login();
		//fbcreatepage ob1=new fbcreatepage(driver);
	}
	}


