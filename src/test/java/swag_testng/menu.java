package swag_testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class menu {
	WebDriver driver;
	public menu(WebDriver driver)
	{
		this.driver=driver;
	}
	By jacket=By.xpath("//*[@id=\'item_5_title_link\']/div");
	By menu=By.xpath("//*[@id=\'react-burger-menu-btn\']");
	By all_items=By.xpath("//*[@id=\'inventory_sidebar_link\']");
	By bk=By.xpath("//*[@id=\'add-to-cart-sauce-labs-backpack\']");
	By bl=By.xpath("//*[@id=\'add-to-cart-sauce-labs-bike-light\']");
	By ts=By.xpath("//*[@id=\'add-to-cart-sauce-labs-bolt-t-shirt\']");
	By fj=By.xpath("//*[@id=\'add-to-cart-sauce-labs-fleece-jacket\']");
	By reset=By.xpath("//*[@id=\'reset_sidebar_link\']");
	By cancel=By.xpath("//*[@id=\'react-burger-cross-btn\']");

		public void menu() throws InterruptedException
		{
			driver.findElement(jacket).click();
			Thread.sleep(1000);
			driver.findElement(menu).click();
			Thread.sleep(2000);
			driver.findElement(all_items).click();
			Thread.sleep(2000);
			driver.findElement(bk).click();
			Thread.sleep(1000);
			driver.findElement(bl).click();
			Thread.sleep(1000);
			driver.findElement(fj).click();
			Thread.sleep(1000);
			driver.findElement(ts).click();
			Thread.sleep(1000);
			driver.findElement(menu).click();
			Thread.sleep(1000);
			driver.findElement(reset).click();
			Thread.sleep(2000);
			driver.findElement(cancel).click();
			Thread.sleep(1000);
			driver.findElement(menu).click();
			Thread.sleep(1000);
			
			
		}

		
		
}



