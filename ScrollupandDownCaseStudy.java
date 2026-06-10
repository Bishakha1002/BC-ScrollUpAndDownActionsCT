package com.WebDriverActions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ScrollupandDownCaseStudy {
	WebDriver driver;
	
	
	String URL = "https://www.nopcommerce.com/en";
	String URL1 = "https://www.abhibus.com/";
	String URL2 = "https://www.amazon.in/";
	String URL3 = "https://www.policybazaar.com/";
	String URL4 = "https://www.goindigo.in/";

	@Test(priority = 0)
	public void WebSite1Test() throws Exception {

		driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.navigate().to(URL);

		((JavascriptExecutor) driver).executeScript("scroll(0,6000)");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//a[normalize-space()='License']")).click();
		Thread.sleep(10000);
		((JavascriptExecutor) driver).executeScript("scroll(0,-6000)"," ");
	}

	@Test(priority = 1)

	public void WebSite2Test() throws Exception {

		driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.navigate().to(URL1);

		((JavascriptExecutor) driver).executeScript("scroll(0,6000)");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//a[normalize-space()='Delhi to Gorakhpur Bus']")).click();
		Thread.sleep(10000);
		((JavascriptExecutor) driver).executeScript("scroll(0,-6000)"," ");
	}

	@Test(priority = 2)

	public void WebSite3Test() throws Exception {

		driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.navigate().to(URL2);

		((JavascriptExecutor) driver).executeScript("scroll(0,6000)");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//a[normalize-space()='Amazon Pay on Merchants']")).click();
		Thread.sleep(10000);
		((JavascriptExecutor) driver).executeScript("scroll(0,-6000)"," ");
	}

	@Test(priority = 3)

	public void WebSite4Test() throws Exception {

		driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.navigate().to(URL3);

		((JavascriptExecutor) driver).executeScript("scroll(0,6000)");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//ul[@class='MainMenu']//a[contains(text(),'Bike Insurance Calculator')]")).click();
		Thread.sleep(10000);
		((JavascriptExecutor) driver).executeScript("scroll(0,-6000)"," ");
	}

	@Test(priority = 4)

	public void WebSite5Test() throws Exception {

		driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.navigate().to(URL4);

		((JavascriptExecutor) driver).executeScript("scroll(0,6000)");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//a[@title='Passenger Charter CTA Title']")).click();
		Thread.sleep(10000);
		((JavascriptExecutor) driver).executeScript("scroll(0,-6000)"," ");
	}

}