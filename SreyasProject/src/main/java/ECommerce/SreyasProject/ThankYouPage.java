package ECommerce.SreyasProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ThankYouPage extends AbstractComponent{
	
	WebDriver driver;
	
	public ThankYouPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		// TODO Auto-generated constructor stub
	}

	@FindBy(css=".hero-primary")
	WebElement textField;
	
	public String verifyText() {
		waitUntilElementAppears(By.cssSelector(".hero-primary"));
		return textField.getText();
	}

}
