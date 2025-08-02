package swag_testng;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class demo {
	WebDriver driver;
	 @BeforeClass

	public void demo1() {
	
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.saucedemo.com/");
		}
	@Test(priority=2)
	public void login1() {
		driver.navigate().refresh(); 
		login_page login =new login_page(driver);
		login.login("standard_user", "secret_sauce");
		boolean isopen=driver.getPageSource().contains("Swag Labs");
		Assert.assertTrue(isopen, "valid username and password but not opening");
	}
	@Test(priority=1)
	public void login2() {
		driver.navigate().refresh(); 
		login_page login =new login_page(driver);
		login.login("mahek", "1236");
		boolean isnotopen=driver.getPageSource().contains("Epic sadface: Username and password do not match any user in this service");
		Assert.assertTrue(isnotopen, "invalid username and password but still opening");
	}
	@Test(priority=3)
	public void filter() throws InterruptedException
	{
		filter_checking filter=new filter_checking(driver);
		filter.filter();
	}
	@Test(priority=4)
	public void addcart() throws InterruptedException {
		addtocart addcart=new addtocart(driver);
		addcart.addcart();
		boolean addcartitem1=driver.getPageSource().contains("Sauce Labs Backpack");
		Assert.assertTrue(addcartitem1, "backpack not added to cart");
		boolean addcartitem2=driver.getPageSource().contains("Sauce Labs Fleece Jacket");
		Assert.assertTrue(addcartitem2, "added to cart");
	}
	@Test(priority=5)
	public void checkout() throws InterruptedException
	{
		checkout check=new checkout(driver);
		check.check("Mahek", "Korabu", "123456");
	}
	@Test(priority=6)
	public void check_without_items() throws InterruptedException {
	    checkout_without_items checkwo = new checkout_without_items(driver);
	    checkwo.checkwo("Mahek", "Korabu", "123456");

	    boolean isZeroTotal = driver.getPageSource().contains("Total: $0.00");
	    Assert.assertFalse(isZeroTotal, "Defect: Total is $0.00 on checkout-step-two.html with empty cart");
	    
	 }
	@Test(priority=7)
	public void finish_without_items() throws InterruptedException {
	    finish_without_items finish = new finish_without_items(driver);
	    finish.finish();
	 }
	@Test(priority=8)
	public void menu() throws InterruptedException{
	    menu menu= new menu(driver);
	    menu.menu();
	 }
	@Test(priority=9)
	public void logout() throws InterruptedException
	{
		logout logout1=new logout(driver);
		logout1.logout1();
	}


}