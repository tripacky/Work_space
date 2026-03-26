package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class HomePage2 {

    WebDriver driver;

    // Constructeur
    public HomePage2(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By loginLink = By.partialLinkText("Login");
    By viewEmployee = By.partialLinkText("View Employees");

    // Méthodes
    public LoginPage clickLogin() {
        driver.findElement(loginLink).click();
        return new LoginPage(driver);
    }
    
   

    public EmployeeListPage clickEmployeeList()     {
        driver.findElement(viewEmployee).click();
        	return new EmployeeListPage(driver);
		
    }

}
