package projectPagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
	WebDriver driver;
	@FindBy(id = "password") WebElement pass;
	@FindBy(xpath = "/html/body/div/div[2]/div[2]/form/button")WebElement enter;
	@FindBy(xpath = "//*[@id=\"shopify__header__section\"]/div/div/div/div[3]/a[2]")WebElement signin;
	@FindBy(xpath = "//*[@id=\"customer_login\"]/a[2]")WebElement acc;
	public Homepage(WebDriver driver) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
	}
	public void setpass(String pss) {
		pass.sendKeys(pss);
		
 		System.out.println("Home page successfull");
  
		
	}

     public void setclick() {
    	  enter.click();
    	  signin.click();
    	  acc.click();

     }
}
