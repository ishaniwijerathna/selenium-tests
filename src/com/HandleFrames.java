package com;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleFrames {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver","C:\\Selenium Webdriver\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		//get(url) - open the url on the browser
      	driver.get("https://automationtesting.co.uk/iframes.html");
      	driver.manage().window().maximize();
      	
      	
		WebElement frame1 = driver.findElement(By.xpath("//iframe[src='index.html']"));
		driver.switchTo().frame(frame1);
      	
      	
      	//1 - Normal alert with ok button
		driver.findElement(By.xpath("//iframe[@src='index.html']")).click();

	}

}
