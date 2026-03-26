package test.java;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 WebDriver driver = new ChromeDriver();
	     driver.manage().window().maximize();
	     driver.navigate().to("http://eaapp.somee.com/");       
         driver.findElement(By.partialLinkText("Login")).click();
         driver.findElement(By.id("UserName")).sendKeys("admin"); 
         driver.findElement(By.id("Password")).sendKeys("password");
         driver.findElement(By.cssSelector("button.btn-signin")).click();
         driver.findElement(By.partialLinkText("View Employees")).click();
         driver.findElement(By.partialLinkText("+ New Employee")).click();
         driver.findElement(By.id("Name")).sendKeys("Jean Laporte");
         driver.findElement(By.id("Salary")).sendKeys("30000");
         WebElement duration = driver.findElement(By.name("DurationWorked"));
         duration.clear();
         duration.sendKeys("5");
         Select Categ1 = new Select(driver.findElement(By.id("Grade")));     	  
         Categ1.selectByVisibleText("Senior");
         driver.findElement(By.id("Email")).sendKeys("jean.laporte@gmail.com");
         WebElement button = driver.findElement(By.cssSelector(".btn-submit"));

         JavascriptExecutor js = (JavascriptExecutor) driver;
         js.executeScript("arguments[0].click();", button);
	}

}
