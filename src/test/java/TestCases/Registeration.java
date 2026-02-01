package TestCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Registeration {
	
	public static void main(String args[]) throws InterruptedException {
		
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.ca/");
		
		//Explicit Wait created
		WebDriverWait exwait = new WebDriverWait(driver, Duration.ofSeconds(20));
		
		//HomePage
		By signin = By.id("nav-link-accountList-nav-line-1");
		By login = By.xpath("//div[@id='nav-flyout-ya-signin']//a[normalize-space()='Sign in']");
		By registration = By.xpath("//div[@id='nav-flyout-ya-newCust']//a[@aria-label='New to Amazon? Start here to create an account' and normalize-space()='Start here.']");
		
		WebElement signIn = exwait.until(ExpectedConditions.visibilityOfElementLocated(signin));
		Actions action = new Actions(driver);
		action.moveToElement(signIn).perform();
		
		WebElement startRegister = exwait.until(ExpectedConditions.elementToBeClickable(registration));
		startRegister.click();
		
		//Registration
		WebElement name = driver.findElement(By.id("ap_customer_name"));
		name.sendKeys("asa");
				
		WebElement phoneOrEmail = driver.findElement(By.id("ap_email"));
		phoneOrEmail.sendKeys("asc");
		
		
		WebElement password = driver.findElement(By.id("ap_password"));
		password.sendKeys("sasa");
		WebElement confirmPassword = driver.findElement(By.id("ap_password_check"));
		confirmPassword.sendKeys("sasa");
		
		driver.findElement(By.id("continue")).click();
		
		Thread.sleep(2000);
		System.out.println("Passed");
		driver.close();
		
	}
	
}
