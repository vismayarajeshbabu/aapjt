package edage;

import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class edgeeg {

	public static void main(String[] args) {
		// TODO Auto-generated method stubS
		System.setProperty("webdriver.edge.driver","C:\\Users\\rajeshbabu\\OneDrive\\Desktop\\Automation\\edgedriver_win64\\msedgedriver.exe");
		WebDriver driver=new EdgeDriver();
		// Get path to the local HTML file
		 File file = new File("C:\\Users\\rajeshbabu\\OneDrive\\Desktop\\sample.html"); // C:/Users/YourName/Desktop/sample.html
		 String fileUrl = "file:///" + file.getAbsolutePath();
		 driver.get(fileUrl);
		 // Maximize the window and print page title
		 driver.manage().window().maximize();
		 System.out.println("Page Title: " + driver.getTitle());

	}

}
