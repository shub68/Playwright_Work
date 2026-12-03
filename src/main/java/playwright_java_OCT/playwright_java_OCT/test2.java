package playwright_java_OCT.playwright_java_OCT;

import java.util.ArrayList;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Browser.NewContextOptions;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class test2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<String> arr=new ArrayList<String>();
		arr.add("--start-maximized");
		
		Playwright ply=Playwright.create();
		Browser browser=ply.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(2000).setArgs(arr));
		BrowserContext context1=browser.newContext(new NewContextOptions().setViewportSize(null));
		
		BrowserContext context2=browser.newContext();

		BrowserContext context3=browser.newContext();
		
		Page page1=context1.newPage();
		
		Page page2=context2.newPage();
		
		page1.navigate("https://www.facebook.com");
		
		page2.navigate("https://jqueryui.com/selectmenu/");
	}

}
