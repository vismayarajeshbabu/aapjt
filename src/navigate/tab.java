package navigate;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class tab {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","C:\\Users\\rajeshbabu\\OneDrive\\Desktop\\Automation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoqa.com/browser-windows");
		driver.manage().window().maximize();
		System.out.println("Opened:"+driver.getTitle());
		
		String originalWindow=driver.getWindowHandle();
		driver.findElement(By.id("tabbutton")).click();
		
		Set<String>allwindows=driver.getWindowHandles();
		
		for(String window : allwindows)
		{
			if(window.equals(originalWindow));{
				driver.switchTo().window(window);
				break;
				}
			
		}

	}

}
