package Pompackage;


import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {


	@FindBy(xpath = "//div[@class='inventory_item_name']")
	private List<WebElement> cartProducts;

	@FindBy(id="checkout")
	private WebElement checkoutBtn;
	
	
	

	public CartPage(WebDriver driver) 
	{
		PageFactory.initElements(driver,this);

	}

	public List<WebElement> getCartProducts() {
		return cartProducts;
	}
	

	public WebElement getCheckoutBtn() {
		return checkoutBtn;
	}
}