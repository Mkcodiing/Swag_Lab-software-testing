package swag_testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class checkout_without_items {
	
	    WebDriver driver;

	    public checkout_without_items(WebDriver driver) {
	        this.driver = driver;
	    }
	    By addcart_wo_items=By.xpath("//*[@id=\'shopping_cart_container\']/a");
	    By checkout1=By.xpath("//*[@id=\'checkout\']");
		By fname1 =By.xpath("//*[@id=\'first-name\']");
		By lname1=By.xpath("//*[@id=\'last-name\']");
		By zip_code1=By.xpath("//*[@id=\'postal-code\']");
		By continues1=By.xpath("//*[@id=\'continue\']");
		By finish1 =By.xpath("//*[@id=\'finish\']");
		public void checkwo(String fn1,String ln1,String zc1) throws InterruptedException
		{
			driver.findElement(addcart_wo_items).click();
			Thread.sleep(1000);
			driver.findElement(checkout1).click();
			Thread.sleep(1000);
			driver.findElement(fname1).sendKeys(fn1);
			Thread.sleep(1000);
			driver.findElement(lname1).sendKeys(ln1);
			Thread.sleep(1000);
			driver.findElement(zip_code1).sendKeys(zc1);
			Thread.sleep(1000);
			driver.findElement(continues1).click();
			Thread.sleep(1000);
			
			
		}
	


	
}
