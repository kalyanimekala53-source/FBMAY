package stepdefinations;

import java.io.IOException;
import com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter;
import Allpages.loginpageC3;
import Basep3.Baseclass3;
import GenericMethodP3.GenericMethodC4;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class loginC3 extends loginpageC3
{
	@Given("user is login page")
	public static void userisloginpage() throws InterruptedException, IOException
	{
		browserInitalization();
		ExtentCucumberAdapter.addTestStepLog("application is lunched successfully");
		ExtentCucumberAdapter.addTestStepScreenCaptureFromPath(GenericMethodC4.captureScreenShot());
	}
	@When("user enters valid username {string}")
	public static void userentersvalidusername(String emailid) throws IOException
	{
		Enteremail(emailid);
		ExtentCucumberAdapter.addTestStepLog("user is able entered username"+emailid);
		ExtentCucumberAdapter.addTestStepScreenCaptureFromPath(GenericMethodC4.captureScreenShot());
	}	
	@When("^user enters valid usernameM \"([^\"]*)\"$")
	public static void userentersvalidusernameM(String emailid) throws IOException
	{
		Enteremail(emailid);

		ExtentCucumberAdapter.addTestStepLog("user is able entered username"+emailid);
		ExtentCucumberAdapter.addTestStepScreenCaptureFromPath(GenericMethodC4.captureScreenShot());
	}
	@And("^user enters valid passwordM \"([^\"]*)\"$")
	public static void userentersvalidpasswordM(String password) throws IOException
	{
		Enterpassword(password);
		ExtentCucumberAdapter.addTestStepLog("user is able entered password"+password);
		ExtentCucumberAdapter.addTestStepScreenCaptureFromPath(GenericMethodC4.captureScreenShot());
	}
	@And("user enters valid password {string}")
	public static void userentersvalidpassword(String password) throws IOException
	{
		Enterpassword(password);
		ExtentCucumberAdapter.addTestStepLog("user is able entered password"+password);
		ExtentCucumberAdapter.addTestStepScreenCaptureFromPath(GenericMethodC4.captureScreenShot());
	}
	@And("clicks on submit button")
	public static void clicksonsubmitbutton() throws IOException, InterruptedException
	{
		buttonlogin();
		ExtentCucumberAdapter.addTestStepLog("user is able to click on submit button");
		ExtentCucumberAdapter.addTestStepScreenCaptureFromPath(GenericMethodC4.captureScreenShot());
	}
	@Then("user should be able to see the error message")
	public static void usershouldbeabletoseetheerrormessage()
	{
		if(usershouldbeabletoseetheerror().equals("The email address or mobile number you entered isn't connected to an account"))
		{
			System.out.print("pass");
			System.out.print("usershouldbeabletoseetheerror");
		}
		else
		{
			System.out.print("fail");
			System.out.print("usershouldbeabletoseetheerror");
		}	


	}


}

















