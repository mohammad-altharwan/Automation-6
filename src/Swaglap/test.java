package Swaglap;

import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class test {
	WebDriver driver = new EdgeDriver();

	String theURL = "https://www.saucedemo.com/";

	@BeforeTest
	public void mySetup() {

		driver.get(theURL);
		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
	}

	@Test(priority = 1)
	public void LoginWithNoramlUser() {
		String theUserName = "standard_user";
		String thePassword = "secret_sauce";

		// elements

		WebElement UserNameInput = driver.findElement(By.id("user-name"));

		WebElement PasswordInput = driver.findElement(By.id("password"));

		WebElement LoginButton = driver.findElement(By.id("login-button"));

		// actions
		UserNameInput.sendKeys(theUserName);

		PasswordInput.sendKeys(thePassword);

		LoginButton.click();

	}

	@Test(priority = 2)
	public void AddRandomItem() {
		Random rand = new Random();
		;
		int randomItem = rand.nextInt(0, 5);
		int randomItem2;
		int randomitem3;

		if (randomItem == 5) {
			randomItem2 = randomItem - 1;
			randomitem3 = randomItem - 2;

		} else if (randomItem == 4) {

			randomItem2 = randomItem + 1;
			randomitem3 = randomItem - 1;
		}

		else {
			randomItem2 = randomItem + 1;
			randomitem3 = randomItem + 2;

		}

		List<WebElement> AddtoCartButtons = driver.findElements(By.className("btn"));

		List<WebElement> ItemsNames = driver.findElements(By.className("inventory_item_name"));

		AddtoCartButtons.get(randomItem).click();
		AddtoCartButtons.get(randomItem2).click();
		AddtoCartButtons.get(randomitem3).click();

		System.out.println(
				ItemsNames.get(randomItem).getText() + " has been added" + " and the index for it is " + randomItem);

		System.out.println(randomItem);
		System.out.println(randomItem2);
		System.out.println(randomitem3);

	}

}
