package Orange_pom;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Pim_configuration {
	public Pim_configuration(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath="//span[.='Configuration ']")
	private WebElement configuration;
	
	@FindBy(xpath="//a[.='Termination Reasons']")
	private WebElement termination;
	
	@FindBy(xpath="//button[.=' Add ']")
	private WebElement add;
	
	@FindBy(xpath="//label[.='Name']/../..//input")
	private WebElement reason;
	
	@FindBy(xpath="//button[.=' Save ']")
	private WebElement save;
	
	@FindBy(xpath = "//div[@role='row']//div[2]")
	private List<WebElement> reasonList;
	
	
	public WebElement getConfiguartion() {
		return configuration;
	}
	
	public void clickConfiguration() {
		getConfiguartion().click();
	}
	
	public WebElement getTermination() {
		return termination;
	}
	
	public void clickTermination() {
		getTermination().click();
	}
	
	public WebElement getAdd() {
		return add;
	}
	
	public void clickAdd() {
		getAdd().click();
	}
	
	public WebElement getReason() {
		return reason;
	}
	
	public void sendReason(String s) {
		getReason().sendKeys(s);
	}
	
	public WebElement getSave() {
		return save;
	}
	
	public void clickSave() {
		getSave().click();
	}
	
	public List<WebElement> getReasonList() {
		return reasonList;
	}

	public boolean verifyTerminationReason(String expectedReason) throws InterruptedException {

		Thread.sleep(4000);

		for (WebElement ele : getReasonList()) {
			if (ele.getText().contains(expectedReason)) {
				return true;
			}
		}
		return false;
	}
	
	
	
	
	
	
	

}
