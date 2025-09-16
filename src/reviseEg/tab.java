package reviseEg;

import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class tab {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","C:\\Users\\rajeshbabu\\OneDrive\\Desktop\\Automation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.google.co.in/");
		driver.manage().window().maximize();
		
		String originaltab=driver.getWindowHandle();
		((JavascriptExecutor) driver).executeScript("window.open('https://www.facebook.com/', '_blank');");
		
		Set<String> alltabs= driver.getWindowHandles();
		ArrayList<String> tablist=new ArrayList<>(alltabs);
		
		driver.switchTo().window(tablist.get(1));
		System.out.println("switched to a new tab, title " + driver.getTitle());
		
	driver.switchTo().window(originaltab);
		
		System.out.println("Switched back to a original tab, title: " + driver.getTitle());

	}

}
