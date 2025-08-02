package swag_testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class finish_without_items {

	WebDriver driver;
	public finish_without_items(WebDriver driver)
	{
		this.driver = driver;
	}
	By finish1 =By.xpath("//*[@id=\'finish\']");
	By back_home=By.xpath("//*[@id=\'back-to-products\']");
	public void finish() throws InterruptedException {
		 driver.findElement(finish1).click();
		 Thread.sleep(1000);
		 driver.findElement(back_home).click();
		 Thread.sleep(1000);
		
	}

}
