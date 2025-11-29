package pages_penta;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Registration_Page {
 
	WebDriver driver;
	
	
	public Registration_Page(WebDriver driver)
	{
	  this.driver = driver;
	}
	
	By fn =By.id("input-firstname");
	By ln=By.id("input-lastname");
	By em=By.id("input-email");
	By tel=By.id("input-telephone");
	By pass=By.id("input-password");
	By cpass=By.id("input-confirm");
	By radio=By.xpath("//label[normalize-space()='Yes']");
	By check=By.xpath("//input[@name='agree']");
	By button=By.xpath("//input[@value='Continue']");
	
	By login=By.xpath("//input[@type='submit']");
	
	public void firstname()
	{
		driver.findElement(fn).sendKeys("Prashanth");
	}
	
	public void lastname()
	{
		driver.findElement(ln).sendKeys(".V");
	}
	
	public void email()
	{
		driver.findElement(em).sendKeys("Prashanth36@gmail.com");
	}
	
	public void telephone()
	{
		driver.findElement(tel).sendKeys("9980478239");
	}
	
	public void password()
	{
		driver.findElement(pass).sendKeys("Pras123456");
	}
	
	public void conformpassword()
	{
		driver.findElement(cpass).sendKeys("Pras123456");
	}
	
	public void radiobutton()
	{
		driver.findElement(radio).click();
	}
	
	public void checkbox()
	{
		driver.findElement(check).click();
	}
	
	public void continuebutton()
	{
		driver.findElement(button).click();
	}
	
}
