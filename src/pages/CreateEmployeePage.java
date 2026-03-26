
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class CreateEmployeePage {

    WebDriver driver;

    public CreateEmployeePage(WebDriver driver) {
        this.driver = driver;
    }

  //  By viewEmployees = By.partialLinkText("View Employees");
 //   By newEmployee = By.partialLinkText("+ New Employee");
    By name = By.id("Name");
    By salary = By.id("Salary");
    By duration = By.name("DurationWorked");
    By grade = By.id("Grade");
    By email = By.id("Email");
    By createButton = By.cssSelector(".btn-submit");
    By age = By.id("Age");
    

    public void createNewEmployee(String empName,String empAge, String empSalary, String durationWorked, String empgrade, String empEmail) {

      //  driver.findElement(viewEmployees).click();
      //  driver.findElement(newEmployee).click();

        driver.findElement(name).sendKeys(empName);
        WebElement ag = driver.findElement(age);
        ag.clear();
        ag.sendKeys(empAge);
        driver.findElement(salary).sendKeys(empSalary);

        WebElement dur = driver.findElement(duration);
        dur.clear();
        dur.sendKeys(durationWorked);

        Select categ1 = new Select(driver.findElement(grade));
        categ1.selectByVisibleText(empgrade);

        driver.findElement(email).sendKeys(empEmail);

        WebElement button = driver.findElement(createButton);
        JavascriptExecutor js = (JavascriptExecutor)driver;
        js.executeScript("arguments[0].click();", button);
   
    }
}