package projectTestpkg;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Reporttest {
	public class foestashop {

		WebDriver driver;

		String url="https://foesta-demo.myshopify.com/password";

		ExtentSparkReporter reporter;

		ExtentReports extent;

		ExtentTest test;



		@BeforeTest

		public void configSystem()

		{

			reporter=new ExtentSparkReporter(".\\Reports\\demoreport.html");//set path

			reporter.config().setDocumentTitle("Automation report");

			reporter.config().setReportName("Functional test");

			reporter.config().setTheme(Theme.DARK);

			

			extent=new ExtentReports();

			extent.attachReporter(reporter);

			extent.setSystemInfo("hostname", "localhost");

			extent.setSystemInfo("os", "windows11");

			extent.setSystemInfo("teste namer", "abc");

			extent.setSystemInfo("browsername", "chrome");

			driver=new ChromeDriver();

			

	}

		@BeforeMethod

		public void eg()

		{

			  driver.get(url);

		}

		 @Test

		 public void titlerverification()

		 {

			 test=extent.createTest("title verification ");

			 String exp="Foesta - Fashion Shopify Theme Foesta Demo (Password: 1)";

			 String act=driver.getTitle();

			 Assert.assertEquals(act, exp);

		 }

		 @Test 

		 public void buttontextverification()

		 {

			  test=extent.createTest("button verification");

		 }

		 @AfterTest

		 public void teardown() {

			 extent.flush();

		 }

		 @AfterMethod

		 public void brrowserclose(ITestResult result) throws IOException

		 {

			if(result.getStatus()==ITestResult.FAILURE) 

			{

				test.log(Status.FAIL, "test case failed is "+result.getName());

				test.log(Status.FAIL, "test case failed is"+ result.getThrowable());

				

				   String screenshotpath = screenshotMethod(driver,result.getName());

				   test.addScreenCaptureFromPath(screenshotpath);

				   

			}

			else if(result.getStatus()== ITestResult.SKIP) {

				test.log(Status.SKIP,"test case skipped is "+ result.getName());

				

			}

			else if(result.getStatus()==ITestResult.SUCCESS) {

				test.log(Status.PASS,"test case Passed is "+ result.getName());

				

			}

		}

		  public String screenshotMethod(WebDriver driver, String screenshotname) throws IOException {

			  File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

			  String destination =".//Reports//screenshot//"+ screenshotname + ".png";

			  File dest =new File(destination);

			  FileHandler.copy(src, dest);

			  return dest.getAbsolutePath();

			  

		  }

	}



}




