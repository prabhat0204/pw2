import com.microsoft.playwright.*;

public class SamplePlaywrightTest {
    public static void main(String[] args) {
        // Create Playwright instance
        try (Playwright playwright = Playwright.create()) {
            // Launch Chromium browser (headless = false means you can see it)
            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(false)
            );

            // Open a new browser page
            Page page = browser.newPage();

            // Navigate to example site
            page.navigate("https://example.com");

            // Print page title
            System.out.println("Page title: " + page.title());

            // Click a link (for example, the "More information" link on example.com)
            page.click("a");

            // Wait for navigation to complete
            page.waitForLoadState();

            // Print new page title
            System.out.println("New Page title: " + page.title());

            // Close browser
            browser.close();
        }
    }
}
