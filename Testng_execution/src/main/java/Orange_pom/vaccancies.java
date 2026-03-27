package Orange_pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class vaccancies {
	WebDriver driver;
	dashBoardPage dbp;
	public vaccancies(WebDriver driver){
		this.driver = driver;
		PageFactory.initElements(driver,this);
		  dbp = new dashBoardPage(driver);
			
	}
	
	@FindBy(xpath="//a[.='Vacancies']")
	WebElement Vacancies;
	public void click_recruitment() {
		dbp.clickRecruitmentlink();
	}
	public void click_vacancies() {
		Vacancies.click();
	}
}
