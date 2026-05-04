package base;

import java.io.IOException;
import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import page.SDCartpage;
import page.SDCheckoutpage;
import page.SDHomepage;
import page.SDLoginpage;
import utility.ConfigReader;



public class SDBaseclass {
	public static WebDriver driver;
	
	public SDLoginpage sdlogin;
	public SDHomepage sdhome;
	public SDCartpage sdcart;
	public SDCheckoutpage sdcheckout;
	
	public static ExtentSparkReporter reporter;
    public static ExtentTest test;
    public  static ExtentReports extent;

	@BeforeTest
	public void setUp() {
		
		 reporter = new ExtentSparkReporter("./Reports/myreport1.html");

	        reporter.config().setDocumentTitle("Automationreport");
	        reporter.config().setReportName("functional test");
	        reporter.config().setTheme(Theme.DARK);

	        extent = new ExtentReports();
	        extent.attachReporter(reporter);

	        extent.setSystemInfo("hostname", "localhost");
	        extent.setSystemInfo("os", "windows10");
	        extent.setSystemInfo("testername", "abc");
	        extent.setSystemInfo("Browser Name", "edge");
		driver=new EdgeDriver();
		driver.get(ConfigReader.getProperty("url"));
		driver.manage().window().maximize();
	
	}
	@BeforeMethod
	public void beforemthd(Method mthd) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		sdlogin=new SDLoginpage(driver);
		sdhome=new SDHomepage(driver);
		sdcart=new SDCartpage(driver);
		sdcheckout=new SDCheckoutpage(driver);
	    test = extent.createTest(mthd.getName());

	}
	
	@AfterTest
	public void down()
	{
	    extent.flush();
	}

	@AfterMethod
	public void browserclose(ITestResult result) throws IOException
	{
	    if(result.getStatus()==ITestResult.FAILURE)
	    {
	        test.log(Status.FAIL, "test case failed is" + result.getName());
	        test.log(Status.FAIL, "test case failed is" + result.getThrowable());
	    }
	    else if(result.getStatus()==ITestResult.SKIP)
	    {
	        test.log(Status.SKIP, "test case skipped is" + result.getName());
	    }
	    else if(result.getStatus()==ITestResult.SUCCESS)
	    {
	        test.log(Status.PASS, "test case passed is" + result.getName());
	    }
	    
	    
	}
	

}
