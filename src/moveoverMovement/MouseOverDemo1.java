/*Use testNG framework 
user can choose any browser based on his interest
url should be https://www.spicejet.com/
move hand over adding "add-on's"
print content present in add-on
click on student discount
observe windows handle concept
click on terms and conditions
read the data
take screenshot wherever required
push using git bash
run and validate through continuous integration continuous deployment through jenkins*/

package moveoverMovement;

import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import library.Reusability;
import utility.Helper;

public class MouseOverDemo1 {
	WebDriver driver;

	@Test
	public void spiceJet() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your prefered browser 'chrome/edge/firefox': ");
		String browser = sc.next();
		driver = Helper.startBrowser(browser);
		sc.close();
		driver.get("https://www.spicejet.com/");
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();

		//Reusability.capturedScreenShot(driver, "1. Launch Application");

		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//div[contains(text(),'Add-ons')]"))).build().perform();

		List<WebElement> links = driver.findElements(By.tagName("a"));

		System.out.println("----- Visible Links after Add-ons hover -----");
		for (WebElement link : links) {
			if (link.isDisplayed()) {
				String text = link.getText().trim();
				if (!text.isEmpty()) {
					System.out.println(text);
				}
			}
		}
		System.out.println("--------------------------------------------");
	}

}

