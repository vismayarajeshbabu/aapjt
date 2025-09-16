package apache;

import org.apache.poi.ss.usermodel.*;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.chrome.ChromeDriver;
import java.io.File;

import java.io.FileInputStream;

import java.io.IOException;



public class apache1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String excelFilePath = ".\\datafiles\\sample.xlsx";

		// Read credentials from the Excel file

		String[] credentials = readExcelData(excelFilePath);

		if (credentials == null) {

		System.out.println("Failed to read credentials!");

		return;

		}

		String username = credentials[0];

		String password = credentials[1];

		// Set the path to the WebDriver executable (e.g., chromeDriver)

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\rajeshbabu\\OneDrive\\Desktop\\Automation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		// Initialize WebDriver

		WebDriver driver = new ChromeDriver();

		try {

		// Open FaceBook login page

		driver.get("https://www.facebook.com/");

		// Locate and input userName

		WebElement usernameField = driver.findElement(By.id("email"));

		usernameField.sendKeys(username);

		// Locate and input password

		WebElement passwordField = driver.findElement(By.id("pass"));

		passwordField.sendKeys(password);

		// Click on the Login button

		WebElement loginButton = driver.findElement(By.name("login"));

		loginButton.click();

		// Add a wait or assertion here to verify login success (optional)

		} catch (Exception e) {

		e.printStackTrace();

		} finally {

		// Close the browser

		//driver.quit();

		}

		}

		// Method to read data from an Excel file

		public static String[] readExcelData(String filePath) {

		String[] credentials = new String[2]; // Array to hold userName and password

		try (FileInputStream fis = new FileInputStream(new File(filePath));

		Workbook workbook = new XSSFWorkbook(fis)) {

		Sheet sheet = workbook.getSheetAt(0); // Get the first sheet

		Row row = sheet.getRow(1); // Get the second row (index starts at 0)

		// Read userName and password from the second row

		credentials[0] = row.getCell(0).getStringCellValue(); // UserName

		credentials[1] = row.getCell(1).getStringCellValue(); // Password

		} catch (IOException e) {

		e.printStackTrace();

		}

		return credentials;

		}

		}

