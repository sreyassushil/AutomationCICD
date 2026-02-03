package ECommerce.SreyasProject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage extends AbstractComponent{
	
WebDriver driver;
	
	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	By cartProducts = By.cssSelector(".cartSection h3");
	//By clickOnCheckout = By.cssSelector(".totalRow button");
	
	@FindBy(css=".totalRow button")
	WebElement clickOnCheckout;
	
	@FindBy(xpath="//button[@routerlink='/dashboard/cart']")
	WebElement cartButton;
	
	public void clickOnCartButton() {
		cartButton.click();
	}
	
	public List<WebElement> getItemsInCart() {
		return driver.findElements(cartProducts);
	}
	
	public boolean verifyProductInCart(String productName) {
		return getItemsInCart().stream().anyMatch(cartProduct->cartProduct.getText().equalsIgnoreCase(productName));
	}
	
	public PaymentPage clickOnCheckout() {
		clickOnCheckout.click();
		PaymentPage paymentPage = new PaymentPage(driver);
		return paymentPage;
	}
}
