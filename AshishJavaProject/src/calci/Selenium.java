package logicclasses;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MyFirstSeleniumClass {

	public static void main(String[] args) {

		// Open Browser
		WebDriver driver = new ChromeDriver();

		// Go to Page
		driver.get("https://the-internet.herokuapp.com/");

		// Find Element and save it in a variable
		WebElement formAutheniticationEle = driver.findElement(By.xpath("//a[text()=\"Form Authentication\"]"));
		
		//Click on the Element
		formAutheniticationEle.click();
		
		WebElement UserNameTextEle = driver.findElement(By.xpath("//input[@name='username']"));
		UserNameTextEle.sendKeys("tomsmith");
		
		WebElement UserPasswordTextEle = driver.findElement(By.xpath("//input[@name='password']"));
		UserPasswordTextEle.sendKeys("SuperSecretPassword!");
		
		WebElement LoginButtonEle = driver.findElement(By.xpath("//i[text()=\" Login\"]"));
		LoginButtonEle.click();
				
	}

}
