package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.AccountRegistrationPage;
import pageObjects.HamePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass{
	
	
	@Test(groups={"Regression","Master"})
	public void verify_account_registration()
	{
		logger.info("**** Starting TC001_AccountRegistrationTest ****");
		
		try
		{
		HamePage hp = new HamePage(driver);
		hp.clickMyAccount();
		logger.info("Clicked on MyAccount Link ");
		hp.clickRegister();
		logger.info("Clicked on Register Link ");

		AccountRegistrationPage regpage = new AccountRegistrationPage(driver);

		logger.info("Providing Customer Info..");
		regpage.setFirstName(randomeString().toUpperCase());
		regpage.setLastName(randomeString().toUpperCase());
		regpage.setEmail(randomeString() + "@gmail.com"); // randomly generated the email
		regpage.setTelephone(randomeNumber());

		String password=randomeAlphaNumeric();

		regpage.setPassword(password);
		regpage.setConfirmPassword(password);

		regpage.setPrivacyPolicy();
		regpage.clickContinue();
		
		logger.info("Validating Expected Message.. ");
		String confmsg=regpage.getConfirmationMsg();
		if(confmsg.equals("Your Account Has Been Created!"))
		{
			Assert.assertTrue(true);
		}
		else
		{
			logger.info(" Test Failed ");
			logger.debug("Debug logs.. ");
			Assert.assertTrue(false);
		}
		
		
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		
		}

	
}
