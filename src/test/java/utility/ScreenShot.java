package utility;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenShot {
  
	
	WebDriver driver;
	
	public ScreenShot(WebDriver driver){
		
		this.driver = driver;
		
	}
	
	public void screenshot() throws IOException {
	// Step 1: Capture screenshot
	TakesScreenshot ts = (TakesScreenshot) driver;

	File src = ts.getScreenshotAs(OutputType.FILE);

	// Step 2: Generate unique filename
	String timestamp = String.valueOf(System.currentTimeMillis());

	// Step 3: Specify screenshot folder path
	String folderPath = System.getProperty("user.dir")
	        + "/Selenium_HybridFramework/src/test/resources/Screenshots";

	// Step 4: Create folder if it doesn't exist
	File folder = new File(folderPath);
	folder.mkdirs();

	// Step 5: Define target file with unique name
	File targetfile = new File(folder, "Screenshot_" + timestamp + ".png");

	// Step 6: Save screenshot
	Files.copy(src.toPath(), targetfile.toPath());

	System.out.println("Screenshot saved: " + targetfile.getAbsolutePath());
   }
}

