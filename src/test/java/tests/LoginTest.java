package tests;

import com.microsoft.playwright.junit.UsePlaywright;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.*;

import base.BaseTest;

import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.*;


public class LoginTest extends BaseTest{
  @Test
  void test() {
    page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).click();
    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Username")).fill("Admin");
    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).click();
    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).fill("admin123");
    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login")).click();
    page.getByText("My Actions").click();
    page.getByText("My Actions").click();
    assertThat(page.locator("#app")).containsText("My Actions");
    assertThat(page.getByRole(AriaRole.BUTTON).nth(4)).isVisible();
  }
}