import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SauceDemoTest {
    @Test
    public void purchaseCheapestItem() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(
                            Boolean.parseBoolean(System.getProperty("headless", "false"))));
            try {
                Page page = browser.newPage();
                page.navigate("https://www.saucedemo.com/");

                page.locator("[data-test='username']").fill("standard_user");
                page.locator("[data-test='password']").fill("secret_sauce");
                page.locator("[data-test='login-button']").click();

                page.locator("[data-test='product-sort-container']").selectOption("lohi");
                page.locator(".inventory_item").first()
                        .locator("button[data-test^='add-to-cart-']").click();
                page.locator("[data-test='shopping-cart-link']").click();
                page.locator("[data-test='checkout']").click();

                page.locator("[data-test='firstName']").fill("Test");
                page.locator("[data-test='lastName']").fill("User");
                page.locator("[data-test='postalCode']").fill("12345");
                page.locator("[data-test='continue']").click();
                page.locator("[data-test='finish']").click();

                Assert.assertEquals(
                        page.locator("[data-test='complete-header']").textContent(),
                        "Thank you for your order!");
            } finally {
                browser.close();
            }
        }
    }

    @Test
    public void lockedOutUserCannotLogIn() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(
                            Boolean.parseBoolean(System.getProperty("headless", "false"))));
            try {
                Page page = browser.newPage();
                page.navigate("https://www.saucedemo.com/");

                page.locator("[data-test='username']").fill("locked_out_user");
                page.locator("[data-test='password']").fill("secret_sauce");
                page.locator("[data-test='login-button']").click();

                Assert.assertEquals(
                        page.locator("[data-test='error']").textContent(),
                        "Epic sadface: Sorry, this user has been locked out.");
            } finally {
                browser.close();
            }
        }
    }
}
