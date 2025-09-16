package selenium;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.io.File;

import org.openqa.selenium.chrome.ChromeDriver;

public class html {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","C:\\Users\\rajeshbabu\\OneDrive\\Desktop\\Automation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		// Get path to the local HTML file
		 File file = new File("C:\\Users\\rajeshbabu\\OneDrive\\Desktop\\pgm9.html"); // C:/Users/YourName/Desktop/sample.html
		 String fileUrl = "file:///" + file.getAbsolutePath();
		 driver.get(fileUrl);
		 // Maximize the window and print page title
		 driver.manage().window().maximize();
		 WebElement paragraph=driver.findElement(By.id("para"));
		 System.out.println("Paragraph Text: " + paragraph.getText());

		 System.out.println("Paragraph Text: " + paragraph.getText());
		 // 2. Locate the input field
		 WebElement inputField = driver.findElement(By.id("nameField"));
		 // 3. Retrieve the placeholder text
		 String placeholder = inputField.getAttribute("placeholder");
		 System.out.println("Placeholder: " + placeholder);
		 // 4. Clear existing value and enter a new one
		 inputField.clear();
		 inputField.sendKeys("vismaya");
		 System.out.println("New value entered in input field.");

	}

}
