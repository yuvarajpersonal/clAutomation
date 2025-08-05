package commonpackage;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.github.dockerjava.api.model.Driver;

import eximtestcasescript.environmentlogin;
import io.github.bonigarcia.wdm.WebDriverManager;

public class RouteMaster {
	protected WebDriver driver;
    WebDriverWait wait;

    public RouteMaster() {
        WebDriverManager.chromedriver().setup();  // ✅ Automatically downloads & sets path
        driver = new ChromeDriver();
        //this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.wait = new WebDriverWait(driver, 10);
    }
    


    public static String addButton = "//span[text()='Add' or text()='ADD']";
    public static String xpath = "xpath";
    public static String username_key = "//input[@placeholder='Enter Email address']";
    public static String password_key = "//input[@placeholder='Enter Password']";
    public static String login = "//span[text()='Log In']";
    public static String routeName = "//input[@placeholder='Enter Route Name']";
    public static String routeRefID = "//input[@placeholder='Enter Route Ref ID']";
    public static String shift = "//input[@placeholder='Select Route Shift']";
    public static String shift_DSD_AM = "//span[text()='DSD_AM']";
    public static String shift_DSD_AM1 = "//span[text()='DSD_AM1']";
    public static String schedule = "//input[contains(@class,'is-mini')]";
    public static String schedule_Monday = "//span[text()='Monday']";
    public static String schedule_Tuesday = "//span[text()='Tuesday']";
    public static String successMessage = "//p[@class='el-message__content']";
    public static String url = "https://eximauto.pandostaging.in/";
    public static String addLeg = "//div[text()='Add Leg' and contains(@class,'add-block-box')]";
    public static String legID = "//input[@placeholder='Enter Leg ID']";
    public static String mode = "//input[@placeholder='Select Mode']";
    public static String editlogo = "//div[text()='Add Leg' and contains(@class,'add-block-box')]/../div[4]/div/div[5]/img";
    public static String mode_Road = "//span[text()='Road']";
    public static String vendorname = "//li/span[text()='yuvaraj_off_8']";
    public static String mode_Ocean = "//span[text()='Ocean']";
    public static String mode_Air = "//span[text()='Air']";
    public static String searchRoute = "//span[text()='Search Route']";
    public static String searchbutton = "//span[text()='Search']";
    public static String searchrefid = "//input[@placeholder='Enter Route Ref ID']";
    public static String vendor = "//input[@placeholder='Select Vendor']";
    public static String equipmentType = "//input[@placeholder='Select Equipment Type']";
    public static String serviceLevel = "//input[@placeholder='Select Service Level']";
    public static String serviceLevel_OneWay = "(//span[text()='ONEWAY'])[last()]";
    public static String loadType = "//input[@placeholder='Select Load Type']";
    public static String loadType_LTL = "//span[text()='LTL']";
    public static String source = "//input[@placeholder='Search for Source']";
    public static String destination = "//input[@placeholder='Search for Destination']";
    public static String select_radioButton = "//input[@class='pointer']";
    public static String window_start = "(//input[@placeholder='Start time (Enter start time in HH:MM)'])[last()]";
    public static String addDropIcon = "//div[text()='Add Drop' and contains(@class,'add-block z')]";
    public static String stopNumber = "(//input[@placeholder='Stop Number'])[last()]";
    public static String create = "//button//span[text()='Create' or normalize-space()='Create' or normalize-space()='CREATE' or text()='create']";
    public static String update = "//button//span[text()='UPDATE']";
    public static String save = "//span[text()='SAVE']";
    public static String consigneeTab = "//ul//li[text()='Consignee']";
    public static String dropTableRows = "//table[@class='el-table__body']//tbody//tr";
    public static String updateButton = "//button//span[text()='UPDATE']";
    public static String editLegIcon = "(//span[contains(@class,'text-brand') and text()='legNum']//following::div[contains(@class,'guttered pointer')]//img)[1]";
    public static String upload = "//button[text()='Upload ']";
    public static String bulkupload = "//span[text()='Bulk Upload']";
    
    
    public void addRoute(String name, String refID) {
        try {
            driver.get(url + "cm/routes");
            driver.findElement(By.xpath(addButton)).click();
            driver.findElement(By.xpath(routeName)).sendKeys(name);
            driver.findElement(By.xpath(routeRefID)).sendKeys(refID);
            driver.findElement(By.xpath(shift)).click();
            driver.findElement(By.xpath(shift_DSD_AM)).click();
            driver.findElement(By.xpath(schedule)).click();
            driver.findElement(By.xpath(schedule_Monday)).click();
            System.out.println("Route added successfully");
        } catch (Exception e) {
            System.out.println("Add Route Failed: " + e.getMessage());
        }
    }
    
    public void uploadroute() {
    	driver.findElement(By.xpath(upload)).click();
//    	driver.findElement(By.xpath(bulkupload)).click(); 
    	WebElement fileInput = driver.findElement(By.id("file"));
    	fileInput.sendKeys(System.getProperty("user.dir") + "/RouteUpload.xlsx");


    	
    }
    
    public void editRoute(String routerefid, String routeId) {
    	try {
    	    
    	
    		
    		wait.until(ExpectedConditions.elementToBeClickable(By.xpath(searchRoute))).click();
    		driver.findElement(By.xpath(searchrefid)).sendKeys(routerefid);
    		driver.findElement(By.xpath(searchbutton)).click();
    		WebElement resultRow = wait.until(ExpectedConditions.visibilityOfElementLocated(
    		        By.xpath("//span[contains(text(),'" + routeId + "')]")));
    		Thread.sleep(300);  
    		((JavascriptExecutor) driver).executeScript("arguments[0].click();", resultRow);

//    		resultRow.click();
    		Thread.sleep(2000);
    		driver.findElement(By.xpath(editlogo)).click();

    		WebElement element = driver.findElement(By.xpath("//span[text()='SAVE']"));

    		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);

    		driver.findElement(By.xpath(addDropIcon)).click();
 
    		driver.findElement(By.xpath(save)).click();
    
    		driver.findElement(By.xpath(update)).click();
    		
    	} catch  (Exception e) {
    		System.out.println("Search Route failed: " + e.getMessage());
    	}
    }
    
    public void navigateToRouteMasterPage(String username, String password) {
        driver.get("https://cl153.pandostaging.in/cm/routes"); 
        driver.manage().window().maximize();
       // Wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(), 'Add Route')]")));
    driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
    driver.findElement(By.xpath(username_key)).sendKeys(username);
    driver.findElement(By.xpath(password_key)).sendKeys(password);
    driver.findElement(By.xpath(login)).click();
    
    }


    public void updateRoute(String name) {
        try {
            driver.findElement(By.xpath(updateButton)).isDisplayed();
            WebElement nameField = driver.findElement(By.xpath(routeName));
            nameField.clear();
            nameField.sendKeys(name);
            driver.findElement(By.xpath(shift)).click();
            driver.findElement(By.xpath(shift_DSD_AM1)).click();
            driver.findElement(By.xpath(schedule)).click();
            driver.findElement(By.xpath(schedule_Tuesday)).click();
            driver.findElement(By.xpath(updateButton)).click();
            System.out.println("Route updated successfully");
        } catch (Exception e) {
            System.out.println("Update Route Failed: " + e.getMessage());
        }
    }

    public void addLeg(String modeType, String equipment, String sourceName, String destinationName, String legId) {
        try {
            driver.findElement(By.xpath(addLeg)).click();
            driver.findElement(By.xpath(legID)).sendKeys(legId);
            driver.findElement(By.xpath(mode)).click();
            driver.findElement(By.xpath("//span[text()='" + modeType + "']")).click();
            driver.findElement(By.xpath(vendor)).click();
            driver.findElement(By.xpath(vendor)).sendKeys("yuvaraj_off");
            driver.findElement(By.xpath(vendorname)).click();
            driver.findElement(By.xpath(equipmentType)).click();
            driver.findElement(By.xpath(equipmentType)).sendKeys(equipment);
            driver.findElement(By.xpath("//span[text()='" + equipment + "']")).click();
            driver.findElement(By.xpath(serviceLevel)).click();
            driver.findElement(By.xpath(serviceLevel_OneWay)).click();
            driver.findElement(By.xpath(loadType)).click();
            driver.findElement(By.xpath(loadType_LTL)).click();
            driver.findElement(By.xpath(source)).click();
            driver.findElement(By.xpath(source)).sendKeys(sourceName);
            driver.findElement(By.xpath(select_radioButton)).click();
            driver.findElement(By.xpath(window_start)).click();
            //addDrop(destinationName, stopNum);
            //driver.findElement(By.xpath(save)).click();
            System.out.println("Leg added successfully");
        } catch (Exception e) {
            System.out.println("Add Leg Failed: " + e.getMessage());
        }
    }

    public void addDrop1(String destinationName, String stopNum) {
        try {
        	WebElement element = driver.findElement(By.xpath("//span[text()='SAVE']"));
        	((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);

            driver.findElement(By.xpath(addDropIcon)).click();
            driver.findElement(By.xpath(destination)).click();
            driver.findElement(By.xpath(destination)).sendKeys(destinationName);
            driver.findElement(By.xpath(select_radioButton)).click();
            driver.findElement(By.xpath(window_start)).click();
            driver.findElement(By.xpath(stopNumber)).click();
            driver.findElement(By.xpath(stopNumber)).sendKeys(stopNum);
            
        } catch (Exception e) {
            System.out.println("Add Drop Failed: " + e.getMessage());
        }
    }
    
    public void addDrop2(String destinationName, String stopNum) {
        try {
        	WebElement element = driver.findElement(By.xpath("//span[text()='SAVE']"));
        	((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);

            driver.findElement(By.xpath(addDropIcon)).click();
            driver.findElement(By.xpath(save)).click();
            driver.findElement(By.xpath(create)).click();
//            driver.findElement(By.xpath(destination)).click();
//            driver.findElement(By.xpath(destination)).sendKeys(destinationName);
//            driver.findElement(By.xpath(select_radioButton)).click();
//            driver.findElement(By.xpath(window_start)).click();
//            driver.findElement(By.xpath(stopNumber)).click();
//            driver.findElement(By.xpath(stopNumber)).sendKeys(stopNum);
            System.out.println("Drop added successfully");
        } catch (Exception e) {
            System.out.println("Add Drop Failed: " + e.getMessage());
        }
    }

    public void editLeg(String legID) {
        try {
            String xpath = editLegIcon.replace("legNum", legID);
            driver.findElement(By.xpath(xpath)).click();
            System.out.println("Leg edited successfully");
        } catch (Exception e) {
            System.out.println("Edit Leg Failed: " + e.getMessage());
        }
    }
    
    

    public void saveRoute() {
        try {
            driver.findElement(By.xpath(create)).click();
            driver.findElement(By.xpath(successMessage)).isDisplayed();
            System.out.println("Route saved successfully");
        } catch (Exception e) {
            System.out.println("Save Route Failed: " + e.getMessage());
        }
    }

    public void validateFieldWithErrorCheck(String expectedMessage) {
        try {
            driver.findElement(By.xpath(create)).click();
            String actualMessage = driver.findElement(By.xpath(successMessage)).getText();
            if (!actualMessage.contains(expectedMessage)) {
                System.out.println("Unexpected message: " + actualMessage);
            } else {
                System.out.println("Validation message matched: " + actualMessage);
            }
        } catch (Exception e) {
            System.out.println("Validation Failed: " + e.getMessage());
        }
    }
    
    public void closeEnvironment() {
    	try {
    		driver.quit();
    		
    	} catch (Exception e) {
    		System.out.println("closing failed: " + e.getMessage());
    	}
    }
}
