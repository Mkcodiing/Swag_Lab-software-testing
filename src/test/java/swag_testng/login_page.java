package swag_testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class login_page {
	WebDriver driver;
	public login_page(WebDriver driver)
	{
		this.driver=driver;
	}
	By username= By.xpath("//*[@id=\'user-name\']");
	By password=By.xpath("//*[@id=\'password\']");
	By login =By.xpath("//*[@id=\'login-button\']");
	
	public void login(String uname,String pass)
	{
		driver.findElement(username).sendKeys(uname);
		driver.findElement(password).sendKeys(pass);
		driver.findElement(login).click();
	}

}
