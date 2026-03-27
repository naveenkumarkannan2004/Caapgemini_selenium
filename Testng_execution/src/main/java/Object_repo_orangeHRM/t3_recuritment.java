package Object_repo_orangeHRM;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class t3_recuritment {
	WebDriver driver;
	public t3_recuritment(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath="//span[.='Recruitment']")
	WebElement recuritment;
	@FindBy(xpath="//a[.='Vacancies']")
	WebElement vacancy;
	@FindBy(xpath="//button[.=' Add ']")
	WebElement add;
	@FindBy(xpath="//label[.='Vacancy Name']/../..//input")
	WebElement vacname;
	@FindBy(xpath="//label[.='Job Title']/../..//div[@class='oxd-select-wrapper']//div//div[@class='oxd-select-text-input']")
	WebElement jobtitle;
	@FindBy(css="textarea[class='oxd-textarea oxd-textarea--active oxd-textarea--resize-vertical']")
	WebElement desc;
	public void recuritment() {
		recuritment.click();
		vacancy.click();
		add.click();
		vacname.sendKeys("bhai");
		Actions act=new Actions(driver);
		act.click(jobtitle).pause(1000).sendKeys(Keys.ARROW_DOWN,Keys.ARROW_DOWN,Keys.ENTER).perform();
		desc.sendKeys("bhai is a goat");
	}
	

}
