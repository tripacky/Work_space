package pages;

import com.microsoft.playwright.Page;

public class EmployeeListPagePlay {

    Page page;

    public EmployeeListPagePlay(Page page) {
        this.page = page;
    }

    public CreateEmployeePagePlay clickCreateNew() {
        page.click("text=New Employee");
        return new CreateEmployeePagePlay(page);
    }
}