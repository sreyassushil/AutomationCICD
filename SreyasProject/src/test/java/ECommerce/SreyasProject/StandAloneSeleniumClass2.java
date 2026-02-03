package ECommerce.SreyasProject;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chromium.AddHasLaunchApp;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import ECommerce.SreyasProject.TestComponents.BaseTestClass;

public class StandAloneSeleniumClass2 extends BaseTestClass{
	
	String productName = "ADIDAS ORIGINAL";
	
	@Test(dataProvider = "getData", groups = "PurchaseOrder")
	public void submitOrder(HashMap<String,String> input) throws IOException {
		// TODO Auto-generated method stub
		
		
		String countryName = "India";
		
		ProductCatalogue productCatalogue = loginPage.loginAction(input.get("email"), input.get("password"));
		productCatalogue.listOfProducts();
		productCatalogue.getProduct(input.get("productName"));
		CartPage cartPage = productCatalogue.addProductToCart(productName);		
		cartPage.clickOnCartButton();
		cartPage.getItemsInCart();
		boolean match = cartPage.verifyProductInCart(productName);
		Assert.assertTrue(match);
		PaymentPage paymentPage = cartPage.clickOnCheckout();
		paymentPage.selectCountry(countryName);
		ThankYouPage thankyouPage = paymentPage.proceedToCheckout();
		String text = thankyouPage.verifyText();
		//Assert.assertTrue(text.equalsIgnoreCase("Thankyou for the order."));
	}	
	
	@Test(dependsOnMethods = "submitOrder")
	public void orderVerification() {
		
		ProductCatalogue productCatalogue = loginPage.loginAction("sreyas.sushil@gmail.com", "Hitech@1713");
		OrderHistoryPage orderPage = productCatalogue.clickOnOrdersButton();
		boolean match = orderPage.verifyOrdersInPage(productName);
		Assert.assertTrue(match);
	}
	
	
	@DataProvider
	public Object[][] getData() throws IOException {
		
		
		List<HashMap<String,String>> data = getJsonDataRequired(System.getProperty("user.dir")+"//src//test//java//TestData//DataProviderJson.json");
		
		return new Object[][] {{data.get(0)}, {data.get(1)}};
	}
	
//	@DataProvider
//	public Object[][] getData() {
//		return new Object[][] {{"sreyas.sushil@gmail.com", "Hitech@1713","ADIDAS ORIGINAL"}, {"aparnachandran886@gmail.com","Apcu@1713","ZARA COAT 3"}};
//	
	/*HashMap<String,String> map = new HashMap<String,String>();
	map.put("email", "sreyas.sushil@gmail.com");
	map.put("password", "Hitech@1713");
	map.put("productName", "ADIDAS ORIGINAL");
	
	HashMap<String,String> map1 = new HashMap<String,String>();
	map1.put("email", "aparnachandran886@gmail.com");
	map1.put("password", "Apcu@1713");
	map1.put("productName", "ZARA COAT 3"); */
}


