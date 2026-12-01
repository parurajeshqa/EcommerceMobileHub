package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import pageObjects.CartPage;
import pageObjects.HomePage;
import pageObjects.ProductPage;

import testBase.BaseClass;

public class TermsAndConditions extends BaseClass {
	@Test
	public void TermsAndConditionsTest() throws InterruptedException {
		HomePage hp = new HomePage(driver);
		hp.enterName();
		hp.clickLetsShop();
		ProductPage pp = new ProductPage(driver);

		// Scroll to Air Jordan 9 Retro
		pp.scrollToText("Air Jordan 9 Retro");
		pp.clickAddToCart();
		pp.clickViewCart();

		CartPage cp = new CartPage(driver);
		cp.clickTCCheckBox();

		// Read terms and condition -longClickGesture
		cp.longClickTermsButton();

		String title = cp.getAlertTitle();
		System.out.println(title);
		Assert.assertEquals(title, "Terms Of Conditions");
	}

}
