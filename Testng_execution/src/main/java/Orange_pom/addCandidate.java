package Orange_pom;



import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class addCandidate{

	public addCandidate(WebDriver driver) {
		PageFactory.initElements(driver, this);
	} // Locators
	
	@FindBy(xpath="//button[.=' Add ']")
	private WebElement addButton;

	@FindBy(css = "[placeholder='First Name']")
	private WebElement firstName;
	@FindBy(css = "[placeholder='Middle Name']")
	private WebElement middleName;
	@FindBy(css = "[placeholder='Last Name']")
	private WebElement lastName;
	@FindBy(css = "[class='oxd-select-text-input']")
	private WebElement vacancyDropdown;
	@FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
	private WebElement email;
	@FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[3]")
	private WebElement contact;
	@FindBy(css = "[class='oxd-file-input']")
	private WebElement resumeUpload;
	@FindBy(css = "[placeholder='yyyy-dd-mm']")
	private WebElement date;
	@FindBy(xpath = "//button[.=' Save ']")
	private WebElement saveBtn;
	@FindBy(linkText = "Candidates")
	private WebElement candidatesTab; // ---------- GETTERS ----------
	@FindBy(xpath = "//div[@role='row']//div[3]")
	private List<WebElement> candidateList;
	// List next button
	@FindBy(xpath = "//button[.//i[contains(@class,'bi-chevron-right')]]")
	private WebElement nextbtn;

	public List<WebElement> getCandidateList() {
		return candidateList;
	}

	public WebElement getAddbutton() {
		return addButton;
	}
	
	public void clickAddButton() {
		getAddbutton().click();
	}
	public WebElement getNextBtn() {
		return nextbtn;
	}

	public WebElement getFirstName() {
		return firstName;
	}

	public WebElement getMiddleName() {
		return middleName;
	}

	public WebElement getLastName() {
		return lastName;
	}

	public WebElement getVacancyDropdown() {
		return vacancyDropdown;
	}

	public WebElement getEmail() {
		return email;
	}

	public WebElement getContact() {
		return contact;
	}

	

	
	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public WebElement getCandidatesTab() {
		return candidatesTab;
	} // ----------

	public void setFirstName(String fname) {
		getFirstName().sendKeys(fname);
	}

	public void setMiddleName(String mname) {
		getMiddleName().sendKeys(mname);
	}

	public void setLastName(String lname) {
		getLastName().sendKeys(lname);
	}

	public void selectVacancy() throws InterruptedException {
		getVacancyDropdown().click();
		Thread.sleep(3000);
		getVacancyDropdown().sendKeys(Keys.ARROW_DOWN, Keys.ARROW_DOWN, Keys.ENTER);
	}

	public void setEmail(String mail) {
		getEmail().sendKeys(mail);
	}

	public void setContact(String number) {
		getContact().sendKeys(number);
	}

	

	
	public void clickSaveBtn() {
		getSaveBtn().click();
	}

	public void clickCandidatesTab() {
		getCandidatesTab().click();
	} //

	public void addCandidate(String fname, String mname, String lname, String mail, String contactNo) {
		setFirstName(fname);
		setMiddleName(mname);
		setLastName(lname);
		setEmail(mail);
		setContact(contactNo);
		clickSaveBtn();
	}

	public void verifyCandidate() {
		clickCandidatesTab();
	}
	public  boolean ValidateCandidateList() {
		boolean flag = false;

		while (true) {
			List<WebElement> rows = getCandidateList();

			for (WebElement row : rows) {
				if (row.getText().contains("bhai")) {
					flag = true;
					break;
				}
			}

			if (flag) {
				break;
			}
			WebElement nextBtn = getNextBtn();

			if (nextBtn.isEnabled() || nextBtn.isDisplayed()) {
				nextBtn.click();
			} else {
				break;
			}
		}

		return flag;
	}
}


