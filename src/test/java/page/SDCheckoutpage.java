package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
public class SDCheckoutpage {
	WebDriver driver;
	
        @FindBy(xpath="//*[@id=\"header_container\"]/div[2]/span")
        WebElement checkoutUrInfo;
		@FindBy(id="first-name")
		WebElement firstName;
		@FindBy(id="last-name")
		WebElement lastName;
		@FindBy(id="postal-code")
		WebElement pinCode;
		@FindBy(id="continue")
		WebElement continueBtn;
		@FindBy(id="finish")
		WebElement finishBtn;
		
		public SDCheckoutpage(WebDriver driver) {
			   this.driver=driver;
			   PageFactory.initElements(driver, this);
			}
		public void inputValues() {
			firstName.clear();
			firstName.sendKeys("Priya");
			lastName.clear();
			lastName.sendKeys("Haridas");
			pinCode.sendKeys("676523");

	}
		
		public void CheckoutTextDisplay() {
			if(checkoutUrInfo.isDisplayed()) {
				System.out.println("Checkout: Your Information is displayed");
			}
			else {
				System.out.println("Checkout: Your Information is not displayed");

			}}
		public void continueBtn() {
			continueBtn.click();
		}
		
		public void finishClick() {
			finishBtn.click();
		}
	

}
