package com.assignment.Demo;




import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import  Pompackage.CartPage;
import Pompackage.CheckOut;
import  Pompackage.HomePage;
import Pompackage.OrderconfirmationPage;
import Pompackage.OrderdeatilsPage;

public class Testscript extends Base {
	@Test
	public void e2eScenario() throws InterruptedException, EncryptedDocumentException, IOException
	{

		Excellib file=new Excellib();
		String homeUrl = file.excelData("Datainfo", 10, 0);

		String currentUrl = driver.getCurrentUrl();

		if(homeUrl.equals(currentUrl))
		{
			Reporter.log(" Login Successfull", true);
			Reporter.log("Home page is successfully validated", true);
		}
		else
		{
			Reporter.log("Home page is not Validated", true);
			Assert.fail();
		}


		HomePage hp=new HomePage(driver);

		hp.setCart();

		CartPage cart=new CartPage(driver);

		List<WebElement> products = cart.getCartProducts();
	
		boolean cartValidate=true;
		String product1 = file.excelData("Datainfo", 13, 0);
		String product2 = file.excelData("Datainfo", 13, 1);


		//Validating the cart only with products.
		
						for(WebElement item:products)
						{
							
							String prodName =item.getText();
							
//							
							if(!(prodName.equals(product1) || prodName.equals(product2))) {
								cartValidate=false;
								Reporter.log("Cart products Mismatch", true);
								Assert.fail();
							}
						}
						if(cartValidate)
						{
							Reporter.log("Cart is successfully validated", true);
						}



		
		cart.getCheckoutBtn().click();

		CheckOut checkOut=new CheckOut(driver);

		String firstName = file.excelData("Datainfo", 7, 0);
		String lastName = file.excelData("Datainfo", 7, 1);
		String zipCode = file.excelData("Datainfo", 7, 2);

		

		checkOut.setCheckOut(firstName, lastName, zipCode);

		OrderdeatilsPage orderPage=new OrderdeatilsPage(driver);

		

		List<WebElement> actualOrdProd = orderPage.getFinalProducts();
		
		
		String prod1 = actualOrdProd.get(0).getText();
		String prod2 = actualOrdProd.get(1).getText();		
		
		//Order Summary Page Validation.
		if(prod1.equals(product1) && prod2.equals(product2))
		{
			Reporter.log("Order Summary Successfull", true);;
		}
		else
		{
			Reporter.log("Order Summary Mismatch", true);
			Assert.fail();
		}

		orderPage.getFinishBtn().click();

		OrderdeatilsPage confirm=new OrderdeatilsPage(driver);
        OrderconfirmationPage p=new OrderconfirmationPage(driver);
		String confirmMsg = p.getVerifyMsg().getText();

		Reporter.log(confirmMsg, true);

	}


}
