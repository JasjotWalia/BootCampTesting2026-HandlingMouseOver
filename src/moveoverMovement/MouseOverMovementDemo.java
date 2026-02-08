package moveoverMovement;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import library.Reusability;

public class MouseOverMovementDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.get("https://www.easemytrip.com/");
		driver.manage().window().maximize();

		Reusability.capturedScreenShot(driver, "1. Launch Application");

		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//span[normalize-space()='Login or Signup']"))).build()
				.perform();

		driver.findElement(By.xpath("//span[normalize-space()='Customer Login']")).click();
		Reusability.capturedScreenShot(driver, "1. Launch Application");
		driver.quit();

	}

}
