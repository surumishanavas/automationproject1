package projectPagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Checkoutclasses {
	WebDriver driver;
	@FindBy(name = "email")WebElement contact;
	@FindBy(name = "firstName")WebElement fnm;
	@FindBy(name = "lastName")WebElement lnm;
	@FindBy(name = "address1")WebElement add;
	@FindBy(name = "address2")WebElement apar;
	@FindBy(name = "city")WebElement cit;

	

	public Checkoutclasses(WebDriver driver) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
	}
	public void verifyCheckout(String con,String fist,String last,String address,String apart,String city) {
		contact.sendKeys(con);
		fnm.sendKeys(fist);
		lnm.sendKeys(last);
		add.sendKeys(address);
		apar.sendKeys(apart);
		cit.sendKeys(city);
	}
	


}
