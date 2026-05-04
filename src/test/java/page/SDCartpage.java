package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SDCartpage {
	WebDriver driver;
    @FindBy(xpath="//*[@id=\"header_container\"]/div[2]/span")
    WebElement urCart;
	@FindBy(xpath="//*[@id=\"continue-shopping\"]")
	WebElement continueShoppingBtn;
	
	@FindBy(xpath="//*[@id=\"remove-sauce-labs-onesie\"]")
	WebElement removeBtn;
	
	@FindBy(xpath="//*[@id=\"checkout\"]")
	WebElement checkOutBtn;
	


	
	public SDCartpage(WebDriver driver) {
	   this.driver=driver;
	   PageFactory.initElements(driver, this);
	}

	public void cartTextDisplay() {
		if(urCart.isDisplayed()) {
			System.out.println("Your Cart is displayed");
		}
		else {
			System.out.println("Your Cart not is displayed");

		}
	}
	public boolean continueShoppingbtnEnabled() {
	    return continueShoppingBtn.isEnabled();
	}
	
	public boolean removeBtnEnabled() {
	    return removeBtn.isEnabled();

	}
	public boolean checkOutBtnEnabled() {
	    return checkOutBtn.isEnabled(); 


	}
	public void checkOutClick() {
		checkOutBtn.click();

	}
}
