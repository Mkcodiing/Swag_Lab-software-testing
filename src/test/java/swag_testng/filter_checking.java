package swag_testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class filter_checking {

	WebDriver driver;
	public filter_checking(WebDriver driver)
	{
		this.driver=driver;
	}
	By filter=By.xpath("//*[@id=\'header_container\']/div[2]/div/span/select");
	By Z_A=By.xpath("//*[@id=\'header_container\']/div[2]/div/span/select/option[2]");
	By L_H=By.xpath("//*[@id=\'header_container\']/div[2]/div/span/select/option[3]");
	By H_L=By.xpath("//*[@id=\'header_container\']/div[2]/div/span/select/option[4]");
	public void filter() throws InterruptedException
			{
			
				driver.findElement(filter).click();
				Thread.sleep(2000);
				driver.findElement(Z_A).click();
				Thread.sleep(2000);
				driver.findElement(L_H).click();
				Thread.sleep(2000);
				driver.findElement(H_L).click();
				
			}

	
}
