package ECommerce.SreyasProject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductCatalogue extends AbstractComponent {
	
	WebDriver driver;
	
	public ProductCatalogue(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//List<WebElement> options = driver.findElements(By.cssSelector(".mb-3"));
	
	@FindBy(css=".mb-3")
	List<WebElement> options;
	
	By productBy = By.cssSelector(".mb-3");
	By addToCartButton = By.cssSelector(".btn.w-10.rounded");
	By toastMessage = By.id("toast-container");
	By loadingScreen = By.cssSelector(".ng-animating");
	
	public List<WebElement> listOfProducts() {
		waitUntilElementAppears(productBy);
		return options;
	}
	
	public WebElement getProduct(String productName) {
		return listOfProducts().stream().filter(option->option.findElement(By.tagName("b")).getText().equals(productName)).findFirst().orElse(null);
	}
	
	public CartPage addProductToCart(String productName) {
		getProduct(productName).findElement(addToCartButton).click();
		waitUntilElementAppears(toastMessage);
		waitUntilElementDisappears(loadingScreen);
		CartPage cartPage = new CartPage(driver);
		return cartPage;
	}
}
