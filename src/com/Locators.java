package com;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Locators {

	public static void main(String[] args) {
	
	System.setProperty("webdriver.chrome.driver","C:\\Selenium Webdriver\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");
	
	WebDriver driver = new ChromeDriver();
	
	driver.get("https://automationtesting.co.uk/loginPortal.html");
	
	driver.manage().window().maximize();
	
	driver.findElement(By.id("login_text")).sendKeys("test"); // find by id
	
	driver.findElement(By.id("login_password")).sendKeys("test123");// find by id
	
	driver.findElement(By.id("login_btn")).click();
	
	// link text

	
	driver.findElement(By.linkText("webdriveruniversity")).click();// find by linktext
	
	driver.navigate().back();
	
	driver.findElement(By.partialLinkText("futureski")).click(); // find by partial link text

	

	driver.get("https://automationtesting.co.uk/datepicker.html");
	
	driver.findElement(By.cssSelector("input#basicDate")).click(); // find by css selector input tag id=basicDate
	
	driver.findElement(By.cssSelector("#rangeDate")).click(); // css selector only using id 		
	
	driver.findElement(By.cssSelector("input[placeholder=\"Select Date..")).click(); // css selector only using placeholder

	
	//find by xpath -relative 
	//input[@id='basicDate'][@placeholder='Please select Date Time']
	driver.get("https://automationtesting.co.uk/datepicker.html");
	
	driver.findElement(By.xpath("//input[@id='basicDate'][@placeholder='Please select Date Time']"));  ///input[@id='basicDate'][@placeholder='Please select Date Time']"
	
	
	
	// 'and' 'or' operator 
	driver.get("https://automationtesting.co.uk/datepicker.html");
	
     driver.findElement(By.xpath("//input[@id='basicDate' and @placeholder='Please select Date Time']")); // both should be correct
	
	driver.findElement(By.xpath("//input[@id='basicDate' or @placeholder='test']")); // one should be correct
	
	
	
	//capture text value
	driver.get("https://automationtesting.co.uk/contactForm.html");
	
	boolean displaystatus = driver.findElement(By.xpath("//h2[text()='Contact Form Test']")).isDisplayed();
	
	System.out.println(displaystatus);
	
	
    String value = driver.findElement(By.xpath("//h2[text()='Contact Form Test']")).getText();
	
	System.out.println(value);
	
	
	
	// contains 
	driver.get("https://automationtesting.co.uk/datepicker.html");
	
	driver.findElement(By.xpath("//input[contains(@placeholder,'Time')]")).click();
	
	driver.findElement(By.xpath("//input[starts-with(@id,'range')]")).click();
}
	
}
