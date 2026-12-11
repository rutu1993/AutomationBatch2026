package testcases;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;


public class testbrowser {

	public static void main(String[] args) throws Exception {
	Playwright playwright = Playwright.create();
	Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
	Page page = browser.newPage();

	page.navigate("https://www.google.com/");

	String searchText = "hello automation";
	page.locator("textarea[name='q']").fill(searchText);

	Files.write(Paths.get("hello-automation.txt"), searchText.getBytes(StandardCharsets.UTF_8));

	System.out.println("Typed and saved: " + searchText);

	browser.close();
	playwright.close();
	}
}