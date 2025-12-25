package stepDefinitions;

import PageObjects.LoginPage;
import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginSteps {

    WebDriver driver;
    LoginPage loginPage;

    @Given("User launch browser")
    public void user_launch_browser() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @When("User opens url {string}")
    public void user_opens_url(String url) {
        driver.get(url);
        loginPage = new LoginPage(driver);
    }

    @When("User enters email as {string} and Password as {string}")
    public void user_enters_email_and_password(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }

    @When("Click on Login")
    public void click_on_login() {
        loginPage.clickLogin();
    }

    @Then("Page should be Dashboard")
    public void page_should_be_dashboard() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("dashboard"));
        Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
    }

    @When("user click on logout link")
    public void user_click_on_logout_link() {
        loginPage.logout();
    }

    @Then("close the browser")
    public void close_the_browser() {
        driver.quit();
    }
}
