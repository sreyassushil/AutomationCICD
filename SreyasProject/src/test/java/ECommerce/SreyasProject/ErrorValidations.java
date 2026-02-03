package ECommerce.SreyasProject;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import ECommerce.SreyasProject.TestComponents.BaseTestClass;
import ECommerce.SreyasProject.TestComponents.Retry;

public class ErrorValidations extends BaseTestClass{
	
	@Test(groups = {"ErrorHandling"}, retryAnalyzer = Retry.class)
	public void errorValidation() throws IOException {
	LoginPage loginPage = launchApp();
	ProductCatalogue productCatalogue = loginPage.loginAction("sreyas.sushil@gmail.com", "Hitech@1723");
	Assert.assertEquals("Incorrect email or password.", loginPage.errorMessage());
	}

}
