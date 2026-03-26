import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import pages.HomePage2;

public class FirsTest extends BaseTest  {
	
	@Test
	public void verifyTiyle() {
		page.navigate("http://eaapp.somee.com/");
	}
	protected ExtentReports extent;
	protected ExtentTest test;
	
	public static void main(String[] args) {
		
		try(Playwright playwright = Playwright.create()){
			Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
			Page page = browser.newPage();
			page.navigate("http://eaapp.somee.com/");
			System.out.println(page.title());
		//	browser.close();
	       }

		  
		
          }
	
	     
}