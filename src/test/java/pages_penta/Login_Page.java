package pages_penta;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Login_Page {
 WebDriver driver;
 
 By em = By.id("input-email");
 By pss =By.id("input-password");
 By lbtn =By.xpath("//input[@value='Login']");
 
 public Login_Page(WebDriver driver)
 {
	 this.driver = driver;
 }
 
 public void email()
 {
	 driver.findElement(em).sendKeys("Prashanth36@gmail.com");
 }
 
 public void password()
 {
	 driver.findElement(pss).sendKeys("Pras123456");
 }
 
 public void login()
 {
	 driver.findElement(lbtn).click();
 }
}
