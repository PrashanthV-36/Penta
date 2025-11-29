package step_defination_penta;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages_penta.Registration_Page;

public class TC_RF_001 {
    
	public static WebDriver driver;
	Registration_Page rp;
	
	@Given("user had opened the browser and launched the application")
	public void user_had_opened_the_browser_and_launched_the_application() throws InterruptedException {
	    driver = new ChromeDriver();
	    Hooks.driver = driver;
	    
	    driver.get("https://tutorialsninja.com/demo/index.php?route=account/register");
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    Thread.sleep(5000);
	    
	    rp = new Registration_Page(driver);
	}

	@When("user enters vaild firstname")
	public void user_enters_vaild_firstname() {
		 rp.firstname();
	}

	@And("user enters valid lastname")
	public void user_enters_valid_lastname() {
		rp.lastname();	
	}

	@And("user enters valid email")
	public void user_enters_valid_email() {
	   rp.email(); 
	}

	@And("user enters valid telephonenumber")
	public void user_enters_valid_telephonenumber() {
	 rp.telephone();  
	}

	@And("user enters valid password")
	public void user_enters_valid_password() {
	    rp.password();
	}

	@And("user enters confirm password")
	public void user_enters_confirm_password() {
	    rp.conformpassword();
	}

	@And("user clicks on radiobutton")
	public void user_clicks_on_radiobutton() {
	  rp.radiobutton();
	}

	@And("user clicks on private policy checkbox")
	public void user_clicks_on_private_policy_checkbox() {
	   rp.checkbox();
	}

	@And("user clicks on conformation button")
	public void user_clicks_on_conformation_button() {
	    rp.continuebutton();
	}

	@Then("user should be registred")
	public void user_should_be_registred() throws InterruptedException {
	    Assert.assertEquals(driver.getTitle(), "Your Account Has Been Created!");
	    Thread.sleep(5000);
	    
	    driver.quit();
	}
	
}
