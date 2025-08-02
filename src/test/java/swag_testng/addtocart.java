package swag_testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class addtocart {
    WebDriver driver;
	public addtocart(WebDriver driver)
	{
		this.driver=driver;
	}
	By jacket=By.xpath("//*[@id=\'item_5_title_link\']/div");
	By jacket_add=By.xpath("//*[@id=\'add-to-cart\']");
	By back=By.xpath("//*[@id=\'back-to-products\']");
	By bagpack_add=By.xpath("//*[@id=\'add-to-cart-sauce-labs-backpack\']");
	By add_card=By.xpath("//*[@id=\'shopping_cart_container\']/a");
		public void addcart() throws InterruptedException
		{
			driver.findElement(jacket).click();
			Thread.sleep(1000);
			driver.findElement(jacket_add).click();
			Thread.sleep(1000);
			driver.findElement(back).click();
			Thread.sleep(1000);
			driver.findElement(bagpack_add).click();
			Thread.sleep(1000);
			driver.findElement(add_card).click();
		}
}
