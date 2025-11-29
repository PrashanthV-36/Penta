package step_defination_penta;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages_penta.Login_Page;
import pages_penta.Registration_Page;

public class TC_LG_002 {
	
	public static WebDriver driver;
	Registration_Page rp;	
	Login_Page lg;
	
	@Given("user had opened the browser and launched the application and login")
	public void user_had_opened_the_browser_and_launched_the_application_and_login() throws InterruptedException {
		driver = new ChromeDriver();
		Hooks.driver = driver;
		
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    Thread.sleep(5000);
	    
	    rp = new Registration_Page(driver);
	    lg = new Login_Page(driver);
	}

	@When("user entered the valid email")
	public void user_entered_the_valid_email() {
	   rp.email();
	}

	@And("user entered the valid password")
	public void user_entered_the_valid_password() {
	    rp.password();
	}

	@And("user clicked the login button")
	public void user_clicked_the_login_button() {
	    lg.login();
	}

	@Then("user should be in loggedin page")
	public void user_should_be_in_loggedin_page() throws InterruptedException {
		Assert.assertEquals(driver.getTitle(), "My Account");
	    Thread.sleep(5000);
	    
	    driver.quit();
	}
}
