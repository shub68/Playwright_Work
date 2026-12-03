package playwright_java_OCT.playwright_java_OCT;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.devtools.v129.browser.Browser;

import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Locator.ClickOptions;
import com.microsoft.playwright.Locator.FilterOptions;
import com.microsoft.playwright.Locator.WaitForOptions;
import com.microsoft.playwright.Page.GetByRoleOptions;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;
import com.microsoft.playwright.*;
import com.microsoft.playwright.Browser.NewContextOptions;

public class Test1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String> arr = new ArrayList<String>();
		arr.add("--start-maximized");
		Playwright ply = Playwright.create();
		com.microsoft.playwright.Browser browser = ply.chromium()
				.launch(new BrowserType.LaunchOptions().setHeadless(false).setArgs(arr));
		BrowserContext context = browser.newContext(new NewContextOptions().setViewportSize(null));
		Page page = context.newPage();
		page.navigate("https://aos-dev.operativeone.com/");
		page.getByPlaceholder("User Name").fill("supportops@aosonair.com");
		page.getByPlaceholder("Password").fill("Oper@t1ve");
		page.getByRole(AriaRole.BUTTON, new GetByRoleOptions().setName("LOG IN")).click();
		Locator loc = page.locator("//li//a").filter(new FilterOptions().setHasText(" Insights "));
		loc.click(new ClickOptions().setTimeout(45000));
		loc.filter(new Locator.FilterOptions().setHasText(" Insights "))
				.waitFor(new WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(3000));
	}

}
