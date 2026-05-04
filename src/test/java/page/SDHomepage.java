package page;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class SDHomepage {
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"header_container\"]/div[1]/div[2]/div")
	WebElement swagLabs;

	@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/span")
	WebElement products;
	
	@FindBy(xpath="//select[@class=\"product_sort_container\"]")
	WebElement dropDown;
	
	@FindBy(xpath="//*[@id=\"add-to-cart-sauce-labs-onesie\"]")
	WebElement addToCart;
	
	@FindBy(xpath="//*[@id=\"shopping_cart_container\"]/a")
	WebElement cart;
	public SDHomepage(WebDriver driver) {
	   this.driver=driver;
	   PageFactory.initElements(driver, this);
	}

	public String homePageTitleVerify()
	{
		return driver.getTitle();
	}
	
	public void totalNoOfLinks() {
		List<WebElement>li=driver.findElements(By.tagName("a"));
		System.out.println("Total no of links="+li.size());
	}
	
	public boolean isMyPropertyDisplayed() {
	    return products.isDisplayed();
	}
	public void  dropDownSelect() {
		dropDown.click();
		 Select dD = new Select(dropDown);
dD.selectByValue("lohi");
	}
	public void addTocartSelect() {
		boolean display =addToCart.isDisplayed();
		if (display) {
			addToCart.click();
			System.out.println("Add To Cart displayed successfully");
			cart.click();
		}
		else {
			System.out.println("Add To Cart  not displayed");
		}
	}
	
	
	
     
	
	

}
