package test;

import org.testng.annotations.Test;
import org.testng.Assert;

import pages.CreateEmployeePage;
import pages.EmployeeListPage;
import pages.HomePage2;
import pages.LoginPage;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestNGTest {

    WebDriver driver;
    private HomePage2 homePage2;
    private LoginPage loginPage;
    private EmployeeListPage employeepage;
    private EmployeeListPage NewEmplyee;

    @BeforeTest
    public void AexcuteBeforeTest() {

        System.out.println("Execute before any single method");

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://eaapp.somee.com/");
    }

    @Test
    public void BtestLogin() {
    	homePage2 = new HomePage2(driver);
    	loginPage = homePage2.clickLogin();
    	Assert.assertTrue(driver.getCurrentUrl().contains("Login"));
           
    }

    @Test
    public void CtestCreationUser() {

    	    homePage2 = loginPage.login("admin","password");
    	    var EmplyeeListPage = homePage2.clickEmployeeList();
    	    //Assert.assertTrue(driver.findElements("EmplyeeListPage").isDisplayed());
    	    Assert.assertNotNull(EmplyeeListPage);
        var createEmployeePage =EmplyeeListPage.clickCreateNew(); 
        //NewEmplyee.clickCreateNew();
        createEmployeePage.createNewEmployee("Marco Tota","54" ,"160000", "12", "Senior", "marco.tota@gmail.com");          
 
    }
   
    @Test
    public void DtestLogoff() {
        System.out.println("TestNG logoff");
    }

    @AfterTest
    public void EtearDown() {
        driver.quit();
    }
}