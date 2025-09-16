package chrome;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class chrome1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","C:\\Users\\rajeshbabu\\OneDrive\\Desktop\\Automation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.tutorialspoint.com/selenium/practice/register.php");
		driver.manage().window().maximize();
		/*WebElement firstname=driver.findElement(By.xpath("//*[@id=\"firstname\"]"));
		firstname.sendKeys("Vismaya");*/
		WebElement first=driver.findElement(By.id("firstname"));
        first.sendKeys("Anu");
        WebElement lastname=driver.findElement(By.xpath("//*[@id=\"lastname\"]"));
        lastname.sendKeys("k R");
        WebElement username=driver.findElement(By.xpath("//*[@id=\"username\"]"));
        username.sendKeys("vismaya k r");
        WebElement password=driver.findElement(By.xpath("//*[@id=\"password\"]"));
        password.sendKeys("123456");
       
	}

}
