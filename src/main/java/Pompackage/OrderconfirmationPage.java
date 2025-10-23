package Pompackage;




import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrderconfirmationPage {


	@FindBy(xpath = "//h2[text()='Thank you for your order!']")
	private WebElement verifytheMsg;



	public OrderconfirmationPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}

	public WebElement getVerifyMsg() {
		return verifytheMsg;
	}


}