package pages;

import com.microsoft.playwright.Page;

public class LoginPagePlay {
	
	protected Page page;
	
	public LoginPagePlay(Page page) {
		this.page= page;
		
	}
	
	 public HomePagePlay logino(String user, String pass) {

	        page.fill("#UserName", user);
	        page.fill("#Password", pass);
	        //page.click("input[type='submit']"); 
	        page.click("button.btn-signin");
	        
	        return new HomePagePlay(page);
	    }

}
