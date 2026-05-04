package test;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.SDBaseclass;
import utility.ConfigReader;
import utility.ExcelUtilisSD;


public class SDLogintest extends SDBaseclass {
	
	@Test
	public void test() {
		
		//test=extent.createTest("ValidloginTest");

		sdlogin.setValue(ConfigReader.getProperty("username"),ConfigReader.getProperty("password"));
		sdlogin.login();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.urlContains("inventory"));
		String expurl="https://www.saucedemo.com/inventory.html";
		String acturl=driver.getCurrentUrl();
		Assert.assertEquals(expurl, acturl);
	}
	  
    @DataProvider(name = "loginData")
    public Object[][] getData() throws Exception {
        String path = "C:\\Users\\harip\\Desktop\\Demo.xlsx"; // Excel file path
        return ExcelUtilisSD.getTestData(path, "Sheet1"); // Read data from Excel
    }

    
    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password) {

    	sdlogin.setValue(username,password);
		sdlogin.login();
		

        
        System.out.println("Executed for: " + username);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("inventory"));

        
        String currentUrl = driver.getCurrentUrl();
        System.out.println("Redirected to: " + currentUrl);

       
        Assert.assertEquals(currentUrl,
                "https://www.saucedemo.com/inventory.html",
                "Login may have failed for: " + username);
    }
   

}
