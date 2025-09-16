package navigate;

import java.sql.Driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class navigatechrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","C:\\Users\\rajeshbabu\\OneDrive\\Desktop\\Automation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.navigate().to("https://www.google.com/");
		System.out.println("Opened google");

		driver.navigate().to("https://www.wikipedia.org/");
		System.out.println("Navigated to wikipedia");
		
		driver.navigate().back();
		System.out.println("Navigated back to google");
		
		driver.navigate().forward();
		System.out.println("Navigated forward to wikipedia");
		
		driver.navigate().refresh();
		System.out.println("Page is refreshed");
		
	}

}
