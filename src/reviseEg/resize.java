package reviseEg;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class resize {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","C:\\Users\\rajeshbabu\\OneDrive\\Desktop\\Automation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://jqueryui.com/resizable/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		WebElement element=driver.findElement(By.xpath("//*[@id=\"content\"]/iframe"));
		driver.switchTo().frame(element);
		
		WebElement from=driver.findElement(By.xpath("//*[@id=\"resizable\"]/div[3]"));
		Point point=from.getLocation();

		int x= point.getX();
		int y =point.getY();
		
		System.out.println(x);
		System.out.println(y);
		
		Actions action=new Actions(driver);
		action.dragAndDropBy(from, 150, 100).perform();		
		
		

	}

}
