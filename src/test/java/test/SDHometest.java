package test;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.SDBaseclass;

public class SDHometest extends SDBaseclass {
	@Test
	public void test() {
		//test=extent.createTest("ValidHomeTest");

		String actualtitle=sdhome.homePageTitleVerify();
		System.out.println(actualtitle);
		Assert.assertEquals(actualtitle,
				"Swag Labs");
		
		sdhome.totalNoOfLinks();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.urlContains("inventory"));
		
		boolean status = sdhome.isMyPropertyDisplayed();
	    Assert.assertTrue(status, "Product text is not displayed");
	    
        sdhome.dropDownSelect();   
        sdhome.addTocartSelect();
        
	}

}
