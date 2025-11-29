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
import pages_penta.Search_Page;

public class TC_SC_003 {
	public static WebDriver driver;
	Login_Page lg;
	Search_Page sp;
	Registration_Page rp;
	
	@Given("User has logged in")
	public void user_has_logged_in() throws InterruptedException {
		
		driver = new ChromeDriver();
		Hooks.driver = driver;
		
	    driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
	    driver.manage().window().maximize();
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    Thread.sleep(5000);
	    
	    lg = new Login_Page(driver);
	    sp = new Search_Page(driver);
	    rp = new Registration_Page(driver);
	}

	@When("user logsin")
	public void user_logsin() {
	    rp.email();
	    rp.password();
	    lg.login();
	}

	@And("User enters a valid product name in the search box")
	public void user_enters_a_valid_product_name_in_the_search_box() {
	    sp.searchbar();
	}

	@And("User clicks on search button")
	public void user_clicks_on_search_button() {
	   sp.search_icon();
	}

	@Then("User should see the searched product displayed")
	public void user_should_see_the_searched_product_displayed() throws InterruptedException {
	    Assert.assertEquals(driver.getTitle(),"Search - mac book pro");
	    Thread.sleep(5000);
	    
	    driver.quit();
	}
}
