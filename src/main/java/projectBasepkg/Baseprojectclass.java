package projectBasepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeMethod;

public class Baseprojectclass {
	public static WebDriver driver;
	@BeforeMethod
	public void browserSetup() {
		driver=new EdgeDriver();
		driver.get("https://foesta-demo.myshopify.com/password");
		driver.manage().window().maximize();
	}
	


}
