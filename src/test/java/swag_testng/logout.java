package swag_testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class logout {
	WebDriver driver;
	public logout(WebDriver driver)
	{
		this.driver=driver;
	}
	By logout=By.xpath("//*[@id=\'logout_sidebar_link\']");
	public void logout1() throws InterruptedException
	{
		Thread.sleep(3000);
		driver.findElement(logout).click();
	}

}
