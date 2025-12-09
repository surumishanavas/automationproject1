package projectPagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Loginclass {
	WebDriver driver;
	@FindBy(name = "customer[email]")WebElement loem;
	@FindBy(id = "CustomerPassword")WebElement lopss;
	@FindBy(xpath = "//*[@id=\"customer_login\"]/button") WebElement losign;
	
	public void verifylogin(String loginemail,String Loginpassword) {
		loem.sendKeys(loginemail);
		lopss.sendKeys(Loginpassword);
	}
	public void verifyloginclick() {
		losign.click();
	}

}
