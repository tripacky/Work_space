package pages;
import com.microsoft.playwright.Page;

public class CreateEmployeePagePlay {

    Page page;

    public CreateEmployeePagePlay(Page page) {
        this.page = page;
    }


    public void createNewEmployee(String name,String age, String salary, String duration, String grade, String email) {

        page.fill("#Name", name);
        page.fill("#Age", age);
        page.fill("#Salary", salary);
        page.fill("#DurationWorked", duration);

        page.selectOption("#Grade", grade);

        page.fill("#Email", email);

        page.click(".btn-submit");
    }
}

