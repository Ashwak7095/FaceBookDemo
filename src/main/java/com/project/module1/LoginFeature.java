package com.project.module1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginFeature {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();

        driver.get("https://www.facebook.com/");

        WebElement email = driver.findElement(By.id("email"));
        email.sendKeys("abc@123");

        WebElement password = driver.findElement(By.id("pass"));
        password.sendKeys("123456");

        WebElement loginBtn = driver.findElement(By.name("login"));
        loginBtn.click();

        Thread.sleep(5000);
  
        driver.quit();
		
		
	}
	
	
	

}
