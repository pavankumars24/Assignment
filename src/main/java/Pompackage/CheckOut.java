package Pompackage;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckOut {



	@FindBy(id="first-name")
	private WebElement firstName1;

	@FindBy(id="last-name")
	private WebElement lastName2;

	@FindBy(id="postal-code")
	private WebElement zipCode3;

	@FindBy(id="continue")
	private WebElement continueBtn;


	public CheckOut(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public void setCheckOut(String firstName,String lastName,String zipCode) {


		firstName1.sendKeys(firstName);
		lastName2.sendKeys(lastName);
		zipCode3.sendKeys(zipCode);
		continueBtn.click();


	}










}