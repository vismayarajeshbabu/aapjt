package edage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class edge2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("wedriver.edge.driver","C:\\Users\\rajeshbabu\\OneDrive\\Desktop\\Automation\\edgedriver_win64\\msedgedriver.exe");
		WebDriver driver=new EdgeDriver();
		driver.get("https://www.google.com/");
		System.out.println("Page Title: " + driver.getTitle());
		System.out.println("Current URL: " + driver.getCurrentUrl());

	}

}
