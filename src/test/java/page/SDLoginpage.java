package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SDLoginpage {
WebDriver driver;
@FindBy(id="user-name")
WebElement sdusername;
@FindBy(id="password")
WebElement sdpassword;
@FindBy(id="login-button")
WebElement loginbtn;
public SDLoginpage(WebDriver driver) {
	
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
public void setValue(String username,String pswd) {

      sdusername.clear();
	  sdusername.sendKeys(username);
	  sdpassword.clear();
	  sdpassword.sendKeys(pswd);
	}

	public void login() {
		
		
		
		loginbtn.click();
		
		
	}

}
