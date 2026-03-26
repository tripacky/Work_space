package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EmployeeListPage {

    WebDriver driver;

    public EmployeeListPage(WebDriver driver) {
        this.driver = driver;
    }

    By newEmployee = By.partialLinkText("+ New Employee");

    public CreateEmployeePage clickCreateNew() {
        driver.findElement(newEmployee).click();
		return new CreateEmployeePage(driver);
    }

		
		
	}

	
		

