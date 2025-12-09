package projectPagepkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Registerpage {
	WebDriver driver;
	@FindBy(id = "RegisterForm-FirstName")WebElement fst;
	@FindBy(name = "customer[last_name]")WebElement lst;
	@FindBy(name = "customer[email]")WebElement eml;
	@FindBy(name = "customer[password]")WebElement pss;
	@FindBy(xpath = "//*[@id=\"create_customer\"]/button")WebElement create;

	public Registerpage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
	}
	public void verifyRegister(String firstname,String last,String email,String password) throws InterruptedException {
		Thread.sleep(1000);
		fst.sendKeys(firstname);
		lst.sendKeys(last);
		eml.sendKeys(email);
		pss.sendKeys(password);
		
	}
	public void verifyClick() {
		create.click();
		
	}
 
	

}
