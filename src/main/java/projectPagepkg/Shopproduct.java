package projectPagepkg;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Shopproduct {
	WebDriver driver;
	@FindBy(xpath = "//*[@id=\"Details-HeaderMenu-2\"]/summary")WebElement shop;
	@FindBy(xpath = "//*[@id=\"product-grid\"]/div[2]/div[1]/div/div[1]/a")WebElement product1;
	@FindBy(xpath = "//*[@page-type=\"product\"]")WebElement buy;

	public Shopproduct(WebDriver driver) {
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
	}


	public void verifyShopclick() {
		shop.click();
		product1.click();
		buy.click();
	}
	
	

}
