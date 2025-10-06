package Swaglap;

import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class soulofassigment {
	
	
	WebDriver driver = new EdgeDriver();
	
	String theURL = "https://www.saucedemo.com/"; 
	
	Random rand = new Random();

	
	@BeforeTest
	public void mySetup() {
		
		driver.get(theURL);
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
	}
	
	@Test(priority = 1)
	public void LoginWithNoramlUser()   {
		String theUserName = "standard_user";
		String thePassword = "secret_sauce";
		

		// elements

		WebElement UserNameInput = driver.findElement(By.xpath("//input[@data-test='username']"));

		WebElement PasswordInput = driver.findElement(By.xpath("//input[@data-test='password']"));

		WebElement LoginButton = driver.findElement(By.id("login-button"));

		// actions
		UserNameInput.sendKeys(theUserName);

		PasswordInput.sendKeys(thePassword);

		LoginButton.click();

		

	}
	
	@Test(priority = 2,enabled = false)
	public void AddRandomItem() {
		;
		int randomItem = rand.nextInt(6);
		int randomItem2 ; 
		
		if(randomItem==5) {
			 randomItem2 = randomItem-5 ; 

		} else {
			 randomItem2 = randomItem+1 ; 
		}
		
		List <WebElement> AddtoCartButtons = driver.findElements(By.className("btn_primary"));
		
		List<WebElement> ItemsNames = driver.findElements(By.className("inventory_item_name"));
		
		AddtoCartButtons.get(randomItem).click();
		AddtoCartButtons.get(randomItem2).click();

		
		System.out.println(ItemsNames.get(randomItem).getText()+" has been added"+ " and the index for it is "+randomItem);
		
		System.out.println(randomItem);
		System.out.println(randomItem2);
	}
	
	@Test(priority = 3)
	public void AddThreeRandomItem() {
		
		int randomItem1 = rand.nextInt(2) ; // 0 or 1 
		int randomItem2 = rand.nextInt(2,4) ; // 2 or 3 
		int randomItem3 = rand.nextInt(4,6) ; // 4 or 5 
		
		System.out.println(randomItem1);
		System.out.println(randomItem2);
		System.out.println(randomItem3);

		
		List <WebElement> AddtoCartButtons = driver.findElements(By.className("btn_primary"));

		AddtoCartButtons.get(randomItem1).click();
		AddtoCartButtons.get(randomItem2).click();
		AddtoCartButtons.get(randomItem3).click();


		
		
	}
	
	

}