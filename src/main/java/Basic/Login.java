//package Basic;
//
//import java.io.FileInputStream;
//import java.nio.file.Paths;
//
//import org.apache.poi.ss.usermodel.DataFormatter;
//import org.apache.poi.ss.usermodel.Row;
//import org.apache.poi.ss.usermodel.Sheet;
//import org.apache.poi.ss.usermodel.Workbook;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//public class Login {
//
//    // ✅ Reusable method to perform login
//    public static void performLogin(WebDriver driver, WebDriverWait wait) throws Exception {
//        driver.get("https://validation.rc.medicsprime.com/");
//        driver.manage().window().maximize();
//
//        // 1. Click login button
//        WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[. = 'Login']")));
//        loginButton.click();
//
//        // 2. Read credentials from Excel
//        String excelPath = Paths.get("Excel", "testdata.xlsx").toString();
//        FileInputStream fis = new FileInputStream(excelPath);
//        Workbook workbook = new XSSFWorkbook(fis);
//        Sheet sheet = workbook.getSheetAt(0);
//
//        DataFormatter df = new DataFormatter();
//        Row row = sheet.getRow(1);  // Row 2
//
//        String customerId = df.formatCellValue(row.getCell(0));
//        String username = df.formatCellValue(row.getCell(1));
//        String password = df.formatCellValue(row.getCell(2));
//
//        workbook.close();
//        fis.close();
//
//        // 3. Fill login form
//        WebElement customerIdField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("input_1")));
//        customerIdField.sendKeys(customerId);
//
//        WebElement usernameField = driver.findElement(By.id("input_2"));
//        usernameField.sendKeys(username);
//
//        WebElement passwordField = driver.findElement(By.id("userPassword"));
//        passwordField.sendKeys(password);
//
//        // 4. Click Sign In
//        WebElement signInButton = driver.findElement(By.xpath("//button[. = 'Log In']"));
//        signInButton.click();
//
//        // 5. Wait for page to load and verify login
//        WebElement dashboardHeading = wait.until(
//                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//span[contains(. , 'BRINDAVAN HOSPITAL')]")
//                )
//        );
//
//        String actualText = dashboardHeading.getText().trim();
//        String expectedText = "BRINDAVAN HOSPITAL";
//
//        if (actualText.contains(expectedText)) {
//            System.out.println("✅ Login successful and correct entity verified.");
//        } else {
//            System.out.println("❌ Login failed or incorrect entity. Actual text: " + actualText);
//        }
//    }
//}

package Basic;

import java.io.FileInputStream;
import java.nio.file.Paths;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;

import org.apache.poi.ss.usermodel.*;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Login {

    public static void performLogin(Playwright playwright) throws Exception {
        // 1. Launch browser
//        //Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
//    	BrowserType.LaunchOptions options = new BrowserType.LaunchOptions()
//    		    .setChannel("chrome") // this explicitly launches Google Chrome
//    		    .setHeadless(false);
//
//    		Browser browser = pw.chromium().launch(options);
//
//        BrowserContext context = browser.newContext();
//        Page page = context.newPage();
    	
    	try (Playwright pw = Playwright.create()) {
    	    Browser browser = pw.chromium().launch(new BrowserType.LaunchOptions()
    	        .setChannel("chrome")  // ✅ launches actual Chrome
    	        .setHeadless(false));  // set true if you want headless

    	    BrowserContext context = browser.newContext();
    	    Page page = context.newPage();

        // 2. Navigate
        page.navigate("https://validation.rc.medicsprime.com/");
        page.waitForLoadState();

        // 3. Click login button
        page.locator("button:has-text('Login')").click();

        // 4. Read credentials from Excel
        String excelPath = Paths.get("Excel", "testdata.xlsx").toString();
        FileInputStream fis = new FileInputStream(excelPath);
        Workbook workbook = new XSSFWorkbook(fis);
        Sheet sheet = workbook.getSheetAt(0);

        DataFormatter df = new DataFormatter();
        Row row = sheet.getRow(1);
        String customerId = df.formatCellValue(row.getCell(0));
        String username = df.formatCellValue(row.getCell(1));
        String password = df.formatCellValue(row.getCell(2));
        workbook.close();
        fis.close();

        // 5. Fill in login form
        page.locator("#input_1").fill(customerId);
        page.locator("#input_2").fill(username);
        page.locator("#userPassword").fill(password);

        // 6. Click "Log In"
        page.locator("button:has-text('Log In')").click();

        // 7. Verify login by checking heading text
        Locator heading = page.locator("span:has-text('BRINDAVAN HOSPITAL')");
        heading.waitFor(new Locator.WaitForOptions().setTimeout(10000));
        String actualText = heading.innerText().trim();

        if (actualText.contains("BRINDAVAN HOSPITAL")) {
            System.out.println("✅ Login successful and correct entity verified.");
        } else {
            System.out.println("❌ Login failed or incorrect entity. Actual text: " + actualText);
        }

        browser.close();
    	}
    }
}

