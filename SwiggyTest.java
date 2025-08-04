package script;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SwiggyTest {

	public static void main(String[] args) throws InterruptedException {
		

		

		
		        ChromeOptions options = new ChromeOptions();
		        options.addArguments("--start-maximized");
		        WebDriver driver = new ChromeDriver(options);

		        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		        try {
		            // Step 1: Open Swiggy
		            driver.get("https://www.swiggy.com");
		            System.out.println("Title: " + driver.getTitle());
		            System.out.println("URL: " + driver.getCurrentUrl());

		            // Step 2: Click Login
		            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='Login']"))).click();

		            // Step 3: Enter Phone Number
		            WebElement phoneInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='mobile']")));
		            phoneInput.sendKeys("ENTER_YOUR_PHONE"); // Replace with your number

		            // Wait for manual OTP entry
		            System.out.println("Waiting 25 seconds for manual OTP input...");
		            Thread.sleep(25000); // Allow time for OTP entry manually

		            // Wait until location input appears
		            WebElement locationInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[contains(@placeholder, 'Enter your delivery location')]")));
		            locationInput.sendKeys("Bengaluru");

		            // Select suggestion
		            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("._3lmRa"))).click();

		            // Step 4: Search for a restaurant
		            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("._2BJMh input"))).sendKeys("Domino's Pizza" + Keys.ENTER);

		            // Wait and click first result
		            WebElement restaurant = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("._1HEuF")));
		            String restaurantName = restaurant.getText();
		            System.out.println("Selected Restaurant: " + restaurantName);
		            restaurant.click();

		            // Step 5: Add second food item
		            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("._2wg_t")));// Wait for menu
		            WebElement secondItem = driver.findElements(By.cssSelector("._2wg_t")).get(1); // Second item
		            String foodItem = secondItem.findElement(By.cssSelector("._2Z-o7")).getText();
		            secondItem.findElement(By.xpath(".//div[text()='ADD']")).click();
		            System.out.println("Food Item Selected: " + foodItem);
		            takeScreenshot(driver, "after_add_item.png");

		            // View Cart
		            wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("._1gPB7"))).click();

		            // Step 6: Increase quantity to 2
		            WebElement plusBtn = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("._1ds9T + div")));
		            plusBtn.click();
		            takeScreenshot(driver, "after_quantity_update.png");

		            // Step 7: Enter delivery address
		            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='Add New Address']"))).click();
		            wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("house"))).sendKeys("123, Flat 4B");
		            driver.findElement(By.name("landmark")).sendKeys("Near Park");
		            driver.findElement(By.xpath("//button[contains(text(),'Home')]")).click();
		            driver.findElement(By.xpath("//div[contains(text(),'Save Address & Proceed')]")).click();
		            takeScreenshot(driver, "after_address.png");

		            // Step 8: Proceed to Pay
		            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'Proceed to Pay')]"))).click();
		            takeScreenshot(driver, "after_payment_page.png");
		            System.out.println("Reached Payment Page Successfully!");

		            // Print Cart Summary
		            String total = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("._3H-Rb span"))).getText();
		            System.out.println("Cart Total: " + total);

		        } catch (Exception e) {
		            e.printStackTrace();
		        } finally {
		            // Do not quit immediately to allow observation
		            System.out.println("Script completed. Please close the browser manually.");
		        }
		    }

		    // Screenshot helper
		    public static void takeScreenshot(WebDriver driver, String filename) {
		        try {
		            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		            File dest = new File(System.getProperty("user.dir") + File.separator + filename);
		            org.openqa.selenium.io.FileHandler.copy(src, dest);
		            System.out.println("Screenshot saved: " + dest.getAbsolutePath());
		        } catch (Exception e) {
		            System.out.println("Screenshot failed: " + e.getMessage());
		        }
		    }
		

	    }
	

	


