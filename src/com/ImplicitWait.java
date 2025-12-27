package com;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class ImplicitWait {

	public static void main(String[] args) {
	
	System.setProperty("webdriver.chrome.driver","C:\\Selenium Webdriver\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");
	
	WebDriver driver = new ChromeDriver();
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
	
	driver.get("https://automationtesting.co.uk/contactForm.html");
	
	driver.manage().window().maximize();
	
	driver.findElement(By.name("first_name")).sendKeys("Test1");
	
	driver.findElement(By.name("message")).sendKeys("Test1234");
	
}
}