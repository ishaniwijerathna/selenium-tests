package com;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Table {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver","C:\\Selenium Webdriver\\ChromeDriver\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://automationtesting.co.uk/tables.html");
		driver.manage().window().maximize();
		
		//count number of rows
		int rows = driver.findElements(By.xpath("//table[@class='sortable']//tr")).size();
		System.out.println("Number of rows :"+rows);
		
		//count number of columns
		int columns = driver.findElements(By.xpath("//table[@class='sortable']//th")).size();
		System.out.println("Number of rows :"+columns);
		
		String name = driver.findElement(By.xpath("//table[@class='sortable']//tr[3]//td[2]")).getText();
		System.out.println(name);
		}

}
