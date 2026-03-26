package logicclasses;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeSoftwareTesting {
	
	public static void main(String[] args) {

		// Open Browser
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		// Go to Page
		driver.get("https://with-bugs.practicesoftwaretesting.com/#/");

		// select and Click on sign-in button

		WebElement SignInButton = driver.findElement(By.xpath("//a[text()='Sign in']"));
		SignInButton.click();

		// select and click on "Register your account" button

		WebElement RegisterYourAccount = driver.findElement(By.xpath("//a[text()='Register your account']"));
		RegisterYourAccount.click();
		
		WebElement FirstName = driver.findElement(By.xpath("//input[@id='first_name']"));
		FirstName.sendKeys("Donald");
		
		WebElement LastName = driver.findElement(By.xpath("//input[@id='last_name']"));
		LastName.sendKeys("Trump");
		
		
		
	}
}
