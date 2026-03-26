package test;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import org.testng.Assert;
import org.testng.ITestResult;

import pages.CreateEmployeePage;
import pages.EmployeeListPage;
import pages.EmployeeListPagePlay;
import pages.HomePage2;
import pages.HomePagePlay;
import pages.LoginPage;
import pages.LoginPagePlay;
import utils.ExtentManager;
import utils.ScreenShotUtil;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import java.lang.reflect.Method;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestNG2 {

    WebDriver driver;
    private HomePagePlay homePagePlay;
    private LoginPagePlay loginPagePlay;
    private EmployeeListPagePlay employeeListPagePlay;
  // private EmployeeListPagePlay NewEmplyeePlay;
    protected Page page;
    //protected Page2 page2;
    protected WebDriver webdriver;
    protected Playwright playwright;
    protected Browser browser;
    protected ExtentReports extend;
    protected ExtentTest test;
    
 /*   public void SetUp() {

        System.out.println("Execute before any single method");
        
        playwright = Playwright.create();
		browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		page = browser.newPage();
		page.navigate("http://eaapp.somee.com/");
        
        //page.navigate("http://eaapp.somee.com/");
  //      driver = new ChromeDriver();
  //      driver.manage().window().maximize();
  //      driver.get("http://eaapp.somee.com/");
    }
    
 */   
    @BeforeMethod
    public void SetUp(Method method) {
    	extend = ExtentManager.getIntance();
    	test = extend.createTest(method.getName());
        try {
            playwright = Playwright.create();
            browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
            page = browser.newPage();
            test.info("Opening the Home page");
            page.navigate("http://eaapp.somee.com");
            System.out.println("Navigateur lancé avec succès");
        } catch (Exception e) {
            e.printStackTrace(); // Affichera l'erreur réelle si le lancement échoue
        }
    }
    
    

    @Test (priority = 1)
    public void BtestaLogin() {
    	homePagePlay = new HomePagePlay(page);
    	loginPagePlay = homePagePlay.clickLogino();
    	test.info("Clicking to Login button");
    //	Assert.assertTrue(driver.getCurrentUrl().contains("Login"));
    Assert.assertTrue(page.url().contains("Login") );  
    System.out.println("Login Page");
    }

    @Test(priority = 2, dependsOnMethods = "BtestaLogin")
    public void CtestaCreationUser() {
      // homePagePlay = new HomePagePlay(page);
    	    homePagePlay = loginPagePlay.logino("admin","password");
    	    System.out.println("Login OK");
    	    test.info("Executing the login action");
    	    employeeListPagePlay = homePagePlay.clickEmployeeLista();
    	    //Assert.assertTrue(driver.findElements("EmplyeeListPage").isDisplayed());
    	   // Assert.assertNotNull(EmplyeeListPage);
    	    test.info("Clicking to employee list");
        var createEmployeePage =employeeListPagePlay.clickCreateNew();
        test.info("Clicking to new employee button");
        //NewEmplyee.clickCreateNew();
        createEmployeePage.createNewEmployee("Marco Tota","54" ,"160000", "12", "Senior","Marco.tota@gmail.com");          
        test.info("Creating new employee");
    }
   
   /* @Test
    public void DtestaLogoff() {
        System.out.println("TestNG logoff");
    }
*/
    @AfterMethod // S'exécute après CHAQUE test pour noter le résultat
    public void recordResult(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            test.fail(result.getThrowable());
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.pass("Test passed");
            String screeshotPath = ScreenShotUtil.takeScreenShot(page, result.getName());
            String fileName = new java.io.File(screeshotPath).getName();
            test.addScreenCaptureFromPath("screenshots/" + fileName, "screenshot");
                     
        }
        // IMPORTANT : Flush doit être appelé pour écrire physiquement le fichier sur le disque
        extend.flush(); 
    }
    
    @AfterClass
    public void tearDown() {
    	      	    
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }
}