package pages;

import com.microsoft.playwright.Page;

public class HomePagePlay {

	Page page;
     
	
	public HomePagePlay(Page page) {
		this.page=page;
	}
	
	
	public LoginPagePlay clickLogino() {
		page.click("text=Login");
		return new LoginPagePlay(page);
	}
	
	public EmployeeListPagePlay clickEmployeeLista() {
		page.click("text=View Employees");
        return new EmployeeListPagePlay(page);
	}
	
	
	}
	
	

	
