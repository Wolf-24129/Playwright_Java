package tests.Login.Module;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Page;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class GoogleDotComTest {

    private Playwright playwright;
    private Browser browser;

    @BeforeClass
    public void setUp() {
        playwright = Playwright.create();

        String browserProp = System.getProperty("browser", "chromium");
        BrowserType browserType = playwright.chromium();

        if (browserProp.equalsIgnoreCase("firefox")) {
            browserType = playwright.firefox();
        } else if (browserProp.equalsIgnoreCase("webkit")) {
            browserType = playwright.webkit();
        }

        // Use headful (UI) mode by default.
        browser = browserType.launch(new BrowserType.LaunchOptions().setHeadless(false));
    }

    @Test(description = "Open www.google.com from Login module")
    public void openGoogleCom() {
        Page page = browser.newPage();
        page.navigate("https://www.google.com");

        // Basic sanity check that page has loaded some expected content.
        String title = page.title();
        assertTrue(title != null && !title.isBlank(), "Page title should not be blank");
    }

    @AfterClass
    public void tearDown() {
        if (browser != null) {
            browser.close();
        }
        if (playwright != null) {
            playwright.close();
        }
    }
}

