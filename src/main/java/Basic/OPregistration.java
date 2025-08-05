//package Basic;
//
//import java.io.InputStream;
//import java.time.Duration;
//import java.util.Set;
//
//import org.apache.poi.ss.usermodel.DataFormatter;
//import org.apache.poi.ss.usermodel.Row;
//import org.apache.poi.ss.usermodel.Sheet;
//import org.apache.poi.ss.usermodel.Workbook;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.Keys;
//import org.openqa.selenium.TimeoutException;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.Select;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import io.github.bonigarcia.wdm.WebDriverManager;
//
//public class OPregistration {
//
//	private WebDriver driver;
//	private WebDriverWait wait;
//	private Workbook workbook;
//
//	public OPregistration(WebDriver driver, WebDriverWait wait, Workbook workbook) {
//		this.driver = driver;
//		this.wait = wait;
//		this.workbook = workbook;
//	}
//
//	// ✅ 1. Open Feature (e.g., OP Registration) from Excel "Feature name" sheet
//	public void openFeatureFromExcel() {
//		try {
//			Sheet featureSheet = workbook.getSheet("Feature name");
//			Row row = featureSheet.getRow(1); // row 2
//			String featureName = new DataFormatter().formatCellValue(row.getCell(0)); // A2
//
//			System.out.println("Feature to open: " + featureName);
//
//			// 1) Open sidebar
//			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@title = 'Open Side bar']"))).click();
//			System.out.println("Sidebar opened.");
//
//			// 2) Click Feature Group List
//			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@title = 'Feature Group List']")))
//					.click();
//			System.out.println("Feature Group List clicked.");
//
//			// 3) Search for feature name from Excel
//			WebElement searchInput = wait
//					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id = 'input_12']")));
//			searchInput.sendKeys(featureName);
//			System.out.println("Searched for feature name.");
//
//			// 4) Click the searched feature
//			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@aria-label= 'OP Registration']")))
//					.click();
//			System.out.println("OP Registration clicked.");
//
//			// 5) Wait for the page to load
//			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[. = 'OP Registration']")));
//			System.out.println("OP Registration page loaded.");
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
//
//	// ✅ 2. Fill Patient Details from Excel "Patient Details" sheet
//	public void fillPatientDetailsFromExcel(int rowIndex) {
//		try {
//			Sheet sheet = workbook.getSheet("Patient Details");
//			Row row = sheet.getRow(rowIndex);
//			DataFormatter df = new DataFormatter();
//
//			String title = df.formatCellValue(row.getCell(0));
//			String fname = df.formatCellValue(row.getCell(1)) + "_" + System.currentTimeMillis(); // unique
//			String mname = df.formatCellValue(row.getCell(2));
//			String lname = df.formatCellValue(row.getCell(3));
//			String ageStr = df.formatCellValue(row.getCell(4));
//
//			System.out.println("👤 Patient: " + title + " " + fname + " " + lname);
//
//			WebElement titleDropdown = wait
//					.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@id='title']")));
//			new Select(titleDropdown).selectByVisibleText(title);
//
//			driver.findElement(By.id("firstName")).sendKeys(fname);
//			driver.findElement(By.id("middleName")).sendKeys(mname);
//			driver.findElement(By.id("lastName")).sendKeys(lname);
//			driver.findElement(By.id("user_age")).sendKeys(ageStr);
//			driver.findElement(By.id("user_age")).sendKeys(Keys.TAB);
//
//			try {
//				WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(2));
//				WebElement dupPopupBtn = shortWait.until(ExpectedConditions.visibilityOfElementLocated(
//						By.xpath("//input[@id='saveDetails' and @value='Continue with New Patient']")));
//				if (dupPopupBtn.isDisplayed()) {
//					System.out.println("⚠️ Duplicate patient popup. Continuing...");
//					dupPopupBtn.click();
//				}
//			} catch (TimeoutException e) {
//				System.out.println("✅ No duplicate popup.");
//			}
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
//
//	// ✅ 3. Fill ContactDetails from Excel "ContactDetails" sheet
//	public void fillContactDetailsFromExcel(int rowIndex) {
//		try {
//			Sheet sheet = workbook.getSheet("Contact Details");
//			Row row = sheet.getRow(rowIndex);
//			if (row == null)
//				return;
//
//			DataFormatter df = new DataFormatter();
//			String baseMobile = df.formatCellValue(row.getCell(0)).trim();
//			String pin = df.formatCellValue(row.getCell(1)).trim();
//			String address = df.formatCellValue(row.getCell(2)).trim();
//
//			if (baseMobile.isEmpty() && pin.isEmpty() && address.isEmpty()) {
//				System.out.println("📭 Contact row empty at index " + rowIndex);
//				return;
//			}
//
//			String mobile = baseMobile + (System.currentTimeMillis() % 10000);
//
//			handleInfoPopup("Please enter Mobile Number");
//			driver.findElement(By.id("mobilePhone")).sendKeys(mobile);
//			driver.findElement(By.id("postalCode")).sendKeys(pin);
//			driver.findElement(By.id("postalCode")).sendKeys(Keys.TAB);
//			driver.findElement(By.id("streetAddress")).sendKeys(address);
//
//			System.out.println("📞 Contact details filled: " + mobile);
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
//
//	// ✅ 4. Fill FamilyDetails from Excel "FamilyDetails" sheet
//	public void fillFamilyDetailsFromExcel(int rowIndex) {
//		try {
//			Sheet sheet = workbook.getSheet("Family Details");
//			Row row = sheet.getRow(rowIndex);
//			if (row == null)
//				return;
//
//			DataFormatter df = new DataFormatter();
//			String name = df.formatCellValue(row.getCell(0));
//			String phone = df.formatCellValue(row.getCell(1));
//			String relation = df.formatCellValue(row.getCell(2));
//
//			if (name.isEmpty() && phone.isEmpty() && relation.isEmpty()) {
//				System.out.println("👪 Family row empty at index " + rowIndex);
//				return;
//			}
//
//			driver.findElement(By.name("kinName")).sendKeys(name);
//			driver.findElement(By.name("kinPhone")).sendKeys(phone);
//
//			WebElement relationDropdown = wait.until(ExpectedConditions.elementToBeClickable(By.name("kinRelation")));
//			new Select(relationDropdown).selectByVisibleText(relation);
//
//			System.out.println("👨‍👩‍👧 Family details filled: " + name);
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
//
//	// ✅ 5. Fill OPVisitDetails from Excel "OPVisitDetails" sheet
//	public void fillOPVisitDetailsFromExcel(int rowIndex) {
//		try {
//			Sheet sheet = workbook.getSheet("OP Visit Details");
//			Row row = sheet.getRow(rowIndex);
//
//			if (row == null) {
//				System.out.println("📄 Row " + rowIndex + " is empty. Stopping.");
//				return;
//			}
//
//			DataFormatter df = new DataFormatter();
//			String specialty = df.formatCellValue(row.getCell(0)).trim();
//			String doctor = df.formatCellValue(row.getCell(1)).trim();
//			String referralType = df.formatCellValue(row.getCell(2)).trim();
//			String referredBy = df.formatCellValue(row.getCell(3)).trim();
//
//			// 🛑 Stop if row is blank
//			if (specialty.isEmpty() && doctor.isEmpty()) {
//				System.out.println("🛑 Reached empty OP Visit row at index: " + rowIndex);
//				return;
//			}
//
//			selectDropdownByText("speciality", specialty);
//			selectDropdownByText("consultingDoctor", doctor);
//
//			// Handle "Doctor not available" popup
//			handleInfoPopup("not available");
//
//			selectDropdownByText("referralTypeIndex", referralType);
//			driver.findElement(By.id("referredBy")).sendKeys(referredBy);
//
//			// Click Check-In
//			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//			WebElement checkInBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("chckInBtn")));
//			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", checkInBtn);
//			Thread.sleep(500);
//			((JavascriptExecutor) driver).executeScript("arguments[0].click();", checkInBtn);
//			System.out.println("🧾 OP Visit details submitted for row " + rowIndex);
//
//			clickCheckInAndClosePopups();
//
//			// Wait for popup & extract UHID
//			WebElement popupMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(
//					By.xpath("//p[contains(@class, 'ng-binding') and contains(text(),'Details of')]")));
//
//			String messageText = popupMessage.getText();
//			String name = "", uhid = "";
//			for (String line : messageText.split("\\r?\\n")) {
//				if (line.startsWith("Details of")) {
//					name = line.replace("Details of", "").replace("has been saved successfully", "").trim();
//				} else if (line.startsWith("UHID:")) {
//					uhid = line.replace("UHID:", "").trim();
//				}
//			}
//
//			if (name.isEmpty() || uhid.isEmpty()) {
//				System.err.println("❗ Could not extract name or UHID for row " + rowIndex);
//				return;
//			}
//
//			System.out.println("✅ Saved: Name = " + name + ", UHID = " + uhid);
//
//			// Optionally save to another sheet or file here
//
//			handleInfoPopup("successfully");
//
//		} catch (Exception e) {
//			System.err.println("❌ Error while processing OP Visit at row " + rowIndex);
//			e.printStackTrace();
//		}
//	}
//
//	private void selectDropdownByText(String id, String visibleText) {
//		WebElement dropdownElement = wait.until(ExpectedConditions.elementToBeClickable(By.id(id)));
//		Select dropdown = new Select(dropdownElement);
//		dropdown.selectByVisibleText(visibleText);
//	}
//
//	// ✅ 5.1 Close the pop up windows after clicking on the check in button
//	public void clickCheckInAndClosePopups() {
//		try {
//			String mainWindow = driver.getWindowHandle(); // store main tab
//			
//			// Wait for new tabs to open
//			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//			wait.until(driver -> driver.getWindowHandles().size() > 1);
//
//			Thread.sleep(3000); // wait for tabs to fully load
//
//			// Close popups except mains
//			Set<String> allWindows = driver.getWindowHandles();
//			for (String handle : allWindows) {
//				if (!handle.equals(mainWindow)) {
//					driver.switchTo().window(handle);
//					System.out.println("Closing tab: " + driver.getTitle());
//					driver.close();
//				}
//			}
//
//			driver.switchTo().window(mainWindow); // switch back to main
//			System.out.println("✅ Returned to main window");
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
//
//	/*
//	 * //✅ 5.1 Excel Saving Utility public void saveToExcel(String patientName,
//	 * String uhid) { try { // Open PatientData sheet Sheet sheet =
//	 * workbook.getSheet("PatientData"); if (sheet == null) { sheet =
//	 * workbook.createSheet("PatientData"); }
//	 * 
//	 * // Find next empty row int lastRow = sheet.getLastRowNum(); int newRowNum =
//	 * (sheet.getRow(lastRow) == null || sheet.getRow(lastRow).getCell(0) == null) ?
//	 * lastRow : lastRow + 1;
//	 * 
//	 * Row row = sheet.createRow(newRowNum);
//	 * row.createCell(0).setCellValue(patientName); // Column A
//	 * row.createCell(1).setCellValue(uhid); // Column B
//	 * 
//	 * // Save the file (update path as needed) FileOutputStream out = new
//	 * FileOutputStream(
//	 * "C:\\Users\\Pavana\\eclipse-workspace\\Medics\\src\\main\\resources\\OP_registration_details.xlsx"
//	 * ); workbook.write(out); out.close();
//	 * 
//	 * System.out.println("✅ Saved to Excel (PatientData): " + patientName + " - " +
//	 * uhid);
//	 * 
//	 * } catch (Exception e) { e.printStackTrace(); } }
//	 */
//
//	// ✅ 7. reusable popup handler method.
//	public void handleInfoPopup(String expectedMessage) {
//		try {
//			WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
//
//			// Wait for popup that contains expected message text anywhere
//			WebElement infoPopup = shortWait.until(ExpectedConditions.visibilityOfElementLocated(
//					By.xpath("//md-dialog[contains(@class,'md-transition-in')]//*[contains(text(),'" + expectedMessage
//							+ "')]")));
//
//			if (infoPopup.isDisplayed()) {
//				System.out.println("ℹ️ Popup appeared: " + expectedMessage);
//
//				// Click OK button inside the dialog
//				WebElement okButton = driver.findElement(By.xpath("//button[contains(text(), 'OK')]"));
//				okButton.click();
//
//				// Wait for popup to disappear
//				shortWait.until(ExpectedConditions
//						.invisibilityOfElementLocated(By.xpath("//md-dialog[contains(@class,'md-transition-in')]")));
//			}
//		} catch (TimeoutException e) {
//			System.out.println("✅ No popup with message: " + expectedMessage);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
//
//	// ✅ Main method to call after login
//	public static void main(String[] args) {
//        WebDriverManager.chromedriver().setup();
//        WebDriver driver = new ChromeDriver();
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//
//        try {
//            // ✅ Perform login
//            Login.performLogin(driver, wait);
//
//            // ✅ Load Excel file
//            InputStream fis = OPregistration.class.getClassLoader().getResourceAsStream("OP_registration_details.xlsx");
//
//            if (fis == null) {
//                System.out.println("❌ Excel file not found!");
//                return;
//            }
//
//            Workbook workbook = new XSSFWorkbook(fis);
//            OPregistration reg = new OPregistration(driver, wait, workbook);
//
//            // ✅ Open the OP Registration feature
//            reg.openFeatureFromExcel();
//
//            // ✅ Get all sheets
//            Sheet patientSheet = workbook.getSheet("Patient Details");
//            /*Sheet contactSheet = workbook.getSheet("Contact Details");
//            Sheet familySheet = workbook.getSheet("Family Details");*/
//
//            DataFormatter df = new DataFormatter();
//            int totalRows = patientSheet.getLastRowNum(); // assumes all sheets are aligned
//
//            for (int rowIndex = 1; rowIndex <= totalRows; rowIndex++) {
//                Row patientRow = patientSheet.getRow(rowIndex);
//                if (patientRow == null) {
//                    System.out.println("🛑 Row " + rowIndex + " in Patient Details is empty. Stopping.");
//                    break;
//                }
//
//                // Check if the patient row has any key fields (e.g., title, first name, etc.)
//                String title = df.formatCellValue(patientRow.getCell(0)).trim();
//                String fname = df.formatCellValue(patientRow.getCell(1)).trim();
//                if (title.isEmpty() && fname.isEmpty()) {
//                    System.out.println("🛑 Patient row " + rowIndex + " is empty. Stopping.");
//                    break;
//                }
//
//                System.out.println("\n➡️ Starting registration for row " + rowIndex);
//
//                // ✅ Each method should accept rowIndex now
//                reg.fillPatientDetailsFromExcel(rowIndex);
//                reg.fillContactDetailsFromExcel(rowIndex);
//                reg.fillFamilyDetailsFromExcel(rowIndex);
//                reg.fillOPVisitDetailsFromExcel(rowIndex);
//
//                System.out.println("✅ Row " + rowIndex + " registration complete.");
//            }
//
//            workbook.close();
//            fis.close();
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        } finally {
//            driver.quit();
//            System.out.println("✅ All registrations complete. Browser closed.");
//        }
//	}
//}
//    
package Basic;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Set;

public class OPregistration {

    private Page page;
    private Workbook workbook;

    public OPregistration(Page page, Workbook workbook) {
        this.page = page;
        this.workbook = workbook;
    }

    public void openFeatureFromExcel() {
        Sheet featureSheet = workbook.getSheet("Feature name");
        String featureName = new DataFormatter().formatCellValue(featureSheet.getRow(1).getCell(0));

        System.out.println("Feature to open: " + featureName);

        page.click("img[title='Open Side bar']");
        page.click("img[title='Feature Group List']");
        page.fill("#input_12", featureName);
        page.click("button[aria-label='OP Registration']");
        page.waitForSelector("div:has-text('OP Registration')", new Page.WaitForSelectorOptions().setTimeout(10000));
        System.out.println("OP Registration page loaded.");
    }

    public void fillPatientDetailsFromExcel(int rowIndex) {
        Sheet sheet = workbook.getSheet("Patient Details");
        Row row = sheet.getRow(rowIndex);
        DataFormatter df = new DataFormatter();

        String title = df.formatCellValue(row.getCell(0));
        String fname = df.formatCellValue(row.getCell(1)) + "_" + System.currentTimeMillis();
        String mname = df.formatCellValue(row.getCell(2));
        String lname = df.formatCellValue(row.getCell(3));
        String ageStr = df.formatCellValue(row.getCell(4));

        System.out.println("👤 Patient: " + title + " " + fname);

        page.selectOption("select#title", new SelectOption().setLabel(title));
        page.fill("#firstName", fname);
        page.fill("#middleName", mname);
        page.fill("#lastName", lname);
        page.fill("#user_age", ageStr);
        page.press("#user_age", "Tab");

        // Handle duplicate popup
        Locator dup = page.locator("input#saveDetails[value='Continue with New Patient']");
        if (dup.isVisible(new Locator.IsVisibleOptions().setTimeout(2000))) {
            System.out.println("⚠️ Duplicate popup - continuing");
            dup.click();
        } else {
            System.out.println("✅ No duplicate popup");
        }
    }

    public void fillContactDetailsFromExcel(int rowIndex) {
        Sheet sheet = workbook.getSheet("Contact Details");
        Row row = sheet.getRow(rowIndex);
        if (row == null) return;

        DataFormatter df = new DataFormatter();
        String baseMobile = df.formatCellValue(row.getCell(0)).trim();
        String pin = df.formatCellValue(row.getCell(1)).trim();
        String address = df.formatCellValue(row.getCell(2)).trim();

        if (baseMobile.isEmpty() && pin.isEmpty() && address.isEmpty()) {
            System.out.println("📭 Empty at " + rowIndex);
            return;
        }

        String mobile = baseMobile + (System.currentTimeMillis() % 10000);
        handleInfoPopup("Please enter Mobile Number");
        page.fill("#mobilePhone", mobile);
        page.fill("#postalCode", pin);
        page.press("#postalCode", "Tab");
        page.fill("#streetAddress", address);

        System.out.println("📞 Contact details: " + mobile);
    }

    public void fillFamilyDetailsFromExcel(int rowIndex) {
        Sheet sheet = workbook.getSheet("Family Details");
        Row row = sheet.getRow(rowIndex);
        if (row == null) return;

        DataFormatter df = new DataFormatter();
        String name = df.formatCellValue(row.getCell(0));
        String phone = df.formatCellValue(row.getCell(1));
        String relation = df.formatCellValue(row.getCell(2));

        if (name.isEmpty() && phone.isEmpty() && relation.isEmpty()) {
            System.out.println("👪 Empty at " + rowIndex);
            return;
        }

        page.fill("input[name=kinName]", name);
        page.fill("input[name=kinPhone]", phone);
        page.selectOption("select[name=kinRelation]", new SelectOption().setLabel(relation));
        System.out.println("👨‍👩‍👧 Family: " + name);
    }

    public void fillOPVisitDetailsFromExcel(int rowIndex) {
        Sheet sheet = workbook.getSheet("OP Visit Details");
        Row row = sheet.getRow(rowIndex);
        if (row == null) {
            System.out.println("📄 Empty at " + rowIndex);
            return;
        }

        DataFormatter df = new DataFormatter();
        String specialty = df.formatCellValue(row.getCell(0)).trim();
        String doctor = df.formatCellValue(row.getCell(1)).trim();
        String referralType = df.formatCellValue(row.getCell(2)).trim();
        String referredBy = df.formatCellValue(row.getCell(3)).trim();

        if (specialty.isEmpty() && doctor.isEmpty()) {
            System.out.println("🛑 Stopping at " + rowIndex);
            return;
        }

        page.selectOption("#speciality", new SelectOption().setLabel(specialty));
        page.selectOption("#consultingDoctor", new SelectOption().setLabel(doctor));
        handleInfoPopup("not available");
        page.selectOption("#referralTypeIndex", new SelectOption().setLabel(referralType));
        page.fill("#referredBy", referredBy);

        page.locator("#chckInBtn").scrollIntoViewIfNeeded();
        page.click("#chckInBtn");

        // Handle new tab popup
        for (Page p : page.context().pages()) {
            if (!p.equals(page)) {
                System.out.println("Closing tab: " + p.title());
                p.close();
            }
        }

        Locator popup = page.locator("p.ng-binding:has-text('Details of')");
        popup.waitFor(new Locator.WaitForOptions().setTimeout(10000));
        String msg = popup.innerText();
        String name = msg.split("\\r?\\n")[0].replace("Details of", "").replace("has been saved successfully", "").trim();
        String uhid = msg.replaceAll("(?s).*UHID:", "").trim();

        System.out.println("✅ Saved: Name = " + name + ", UHID = " + uhid);
        handleInfoPopup("successfully");
    }

    private void handleInfoPopup(String expectedMsg) {
        Locator popup = page.locator("md-dialog.md-transition-in:has-text('" + expectedMsg + "')");
        if (popup.isVisible(new Locator.IsVisibleOptions().setTimeout(5000))) {
            System.out.println("ℹ️ Popup: " + expectedMsg);
            page.click("md-dialog button:has-text('OK')");
            popup.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
        } else {
            System.out.println("✅ No popup: " + expectedMsg);
        }
    }

    public static void main(String[] args) throws Exception {
        try (Playwright pw = Playwright.create()) {
            Browser browser = pw.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
            BrowserContext context = browser.newContext();
            Page page = context.newPage();
            
            // Excel load
            String excelPath = Paths.get("src/main/resources/OP_registration_details.xlsx").toString();
            Workbook workbook = new XSSFWorkbook(new FileInputStream(excelPath));
            
            // Login removed: assume Login.performLogin(page) already handled
            
            OPregistration reg = new OPregistration(page, workbook);
            reg.openFeatureFromExcel();

            Sheet patientSheet = workbook.getSheet("Patient Details");
            DataFormatter df = new DataFormatter();
            int totalRows = patientSheet.getLastRowNum();

            for (int i = 1; i <= totalRows; i++) {
                Row r = patientSheet.getRow(i);
                if (r == null || df.formatCellValue(r.getCell(0)).trim().isEmpty()) break;
                System.out.println("\n➡️ Register row " + i);
                reg.fillPatientDetailsFromExcel(i);
                reg.fillContactDetailsFromExcel(i);
                reg.fillFamilyDetailsFromExcel(i);
                reg.fillOPVisitDetailsFromExcel(i);
            }

            workbook.close();
            browser.close();
        }
    }
}
