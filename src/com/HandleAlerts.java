package com;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAlerts {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver","C:\\Selenium Webdriver\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		//get(url) - open the url on the browser
      	driver.get("https://automationtesting.co.uk/popups.html");
		
		//1 - Normal alert with ok button
		driver.findElement(By.xpath("//button[@onclick='popup()']")).click();
		Thread.sleep(5000);
		
		Alert myalert= driver.switchTo().alert();
		System.out.print(myalert.getText());
		myalert.accept();

		

		
		
		//2 - Normal alert with ok button
		driver.findElement(By.xpath("//button[@onclick='alertTrigger()']")).click();
		Thread.sleep(5000);
		
		Alert triggeralert= driver.switchTo().alert();
		System.out.print(triggeralert.getText());
		triggeralert.accept();

		
		Thread.sleep(5000);
		driver.switchTo().alert().accept(); // close alert using ok button
		
		
		
	
		

	}

}
