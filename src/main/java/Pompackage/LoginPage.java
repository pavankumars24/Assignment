package Pompackage;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {



	@FindBy(id="user-name")
	private WebElement uname;

	@FindBy(id="password")
	private WebElement pwd;

	@FindBy(id="login-button")
	private WebElement lgn;


	public LoginPage(WebDriver driver) {

		PageFactory.initElements(driver, this);

	}

	public void setLogin(String un,String pw)
	{
		uname.sendKeys(un);
		pwd.sendKeys(pw);
		lgn.click();
	}
}

