package selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class selenium1 {
	//set the path of the ChromeDriver executable

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\rajeshbabu\\OneDrive\\Desktop\\Automation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		//create an instance of the WebDriver
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.instagram.com/");

	}

}
