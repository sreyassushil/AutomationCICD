package ECommerce.SreyasProject;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class StandAloneSeleniumClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String productName = "ADIDAS ORIGINAL";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/client/");
		driver.findElement(By.id("userEmail")).sendKeys("sreyas.sushil@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Hitech@1713");
		driver.findElement(By.id("login")).click();
		LoginPage loginPage = new LoginPage(driver);
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
		List<WebElement> options = driver.findElements(By.cssSelector(".mb-3"));
	//	List<WebElement> options = driver.findElements(By.xpath("//div/h5/b"));
	/*	options.stream().filter(s->s.getText().equals("ADIDAS ORIGINAL")).map(s->selectOption(s)).forEach(s->s.click());
		//product.click();
		
		
	}
	
	public static WebElement selectOption(WebElement s) {
		
		return s.findElement(By.xpath("//div/h5/b/parent::h5/following-sibling::button[2]"));
	} */
	
		WebElement product = options.stream().filter(option->option.findElement(By.tagName("b")).getText().equals(productName)).findFirst().orElse(null);
		product.findElement(By.cssSelector(".btn.w-10.rounded")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("toast-container")));
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		driver.findElement(By.xpath("//button[@routerlink='/dashboard/cart']")).click();
		List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
		boolean match = cartProducts.stream().anyMatch(cartProduct->cartProduct.getText().equalsIgnoreCase(productName));
		Assert.assertTrue(match);
		driver.findElement(By.cssSelector(".totalRow button")).click();
	//	driver.findElement(By.xpath("//input[@placeholder='Select Country']")).sendKeys("India");
		Actions a = new Actions(driver); 
		a.sendKeys(driver.findElement(By.xpath("//input[@placeholder='Select Country']")),"India").build().perform();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-item")));
		driver.findElement(By.cssSelector(".ta-item:nth-of-type(2)")).click();
		driver.findElement(By.cssSelector(".action__submit")).click();
		String text = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(text.equalsIgnoreCase("Thankyou for the order."));
		
	
	}	

}
