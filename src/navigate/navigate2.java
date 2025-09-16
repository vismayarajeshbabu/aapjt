package navigate;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class navigate2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","C:\\Users\\rajeshbabu\\OneDrive\\Desktop\\Automation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		System.out.println("Opened google");
		
		String currentWindow=driver.getWindowHandle();
		System.out.println("Current window handle:"+currentWindow);
		
		Set<String>allwindows=driver.getWindowHandles();
		System.out.println("All windows handles");
		for(String window:allwindows) {
			System.out.println(window);		}
		
		

	}

}
