package pages_penta;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Search_Page {

	WebDriver driver; 
	
	 By sbar=By.xpath("//input[@placeholder='Search']");
	 By icon=By.xpath("//button[@class='btn btn-default btn-lg']");
	 
	public Search_Page(WebDriver driver)
	{
		this.driver = driver;
	}
		
	public void searchbar()
	{
		driver.findElement(sbar).sendKeys("mac book pro");
	}
	
	public void search_icon()
	{
		driver.findElement(icon).click();
	}
}
