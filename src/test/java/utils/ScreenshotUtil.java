package utils;

import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.microsoft.playwright.Page;

public class ScreenshotUtil {

	public static String takeScreenshot(Page page, String testName) {

		String timeStamp = new SimpleDateFormat("yyyMMdd_HHmmss").format(new Date());
		String path = "test-output/screenshots/" + testName + "_" + timeStamp + ".png";

		page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(path)).setFullPage(false));

		return path;
	}

}
