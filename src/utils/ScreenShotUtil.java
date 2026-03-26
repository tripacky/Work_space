package utils;

import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.microsoft.playwright.Page;

public class ScreenShotUtil {
	
	public static String takeScreenShot(Page page, String testName) {
		
		String timestamp = new SimpleDateFormat("yyyMMdd_HHmmss").format(new Date());
     	String path = "test-output/screenshots/" + testName +"_"+timestamp+".jpg";
     	page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(path)).setFullPage(false));
     	return path;
	}

}
