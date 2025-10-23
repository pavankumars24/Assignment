
package Pompackage;



import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrderdeatilsPage {

	@FindBy(className = "inventory_item_name")
	private List<WebElement> finalProductslist;

	



	@FindBy(id="finish")
	private WebElement finishBtn;


	public OrderdeatilsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);		
	}



	public List<WebElement> getFinalProducts() {
		return finalProductslist;
	}






	public WebElement getFinishBtn() {
		return finishBtn;
	}



	}

