package ECommerce.SreyasProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PaymentPage extends AbstractComponent{

WebDriver driver;
	
	public PaymentPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@placeholder='Select Country']")
	WebElement countryTextField;
	
	@FindBy(css=".ta-item:nth-of-type(2)")
	WebElement clickOnCountry;
	
	@FindBy(css=".action__submit")
	WebElement proceedToCheckoutButton;
	
	
	By paymentPageButton = By.cssSelector(".ta-item");
	
	public void selectCountry(String countryName) {
		Actions a = new Actions(driver);
		a.sendKeys(countryTextField,countryName).build().perform();
		waitUntilElementAppears(paymentPageButton);
		clickOnCountry.click();
	}
	
	public ThankYouPage proceedToCheckout() {
		proceedToCheckoutButton.click();
		ThankYouPage thankyouPage = new ThankYouPage(driver);
		return thankyouPage;
	}
	
	
}
