package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.*;

public class AddToCartTest extends BaseTest {

	@Test
	public void flipkartAutomation(){

	    HomePage home = new HomePage(driver);
	    ProductPage product = new ProductPage(driver);
	    CartPage cart = new CartPage(driver);

	    System.out.println("Login manually with phone number and OTP");

	    home.waitForSearchBox();

	    home.searchProduct("Samsung Galaxy S24");

	    product.selectProduct(3);

	    product.clickAddToCart();

	    cart.proceedToCheckout();
	}
}