package swag_testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class checkout {
	WebDriver driver;
	public checkout(WebDriver driver)
	{
		this.driver=driver;
	}
	By checkout=By.xpath("//*[@id=\'checkout\']");
	By fname =By.xpath("//*[@id=\'first-name\']");
	By lname=By.xpath("//*[@id=\'last-name\']");
	By zip_code=By.xpath("//*[@id=\'postal-code\']");
	By continues=By.xpath("//*[@id=\'continue\']");
	By finish =By.xpath("//*[@id=\'finish\']");
	public void check(String fn,String ln,String zc) throws InterruptedException
	{
	
		driver.findElement(checkout).click();
		driver.findElement(fname).sendKeys(fn);
		Thread.sleep(1000);
		driver.findElement(lname).sendKeys(ln);
		Thread.sleep(1000);
		driver.findElement(zip_code).sendKeys(zc);
		Thread.sleep(1000);
		driver.findElement(continues).click();
		Thread.sleep(1000);
		driver.findElement(finish).click();
		
	}

}
