package tr.edu.sakarya.bil002.ui.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class LoginPage extends BasePage {
    public LoginPage(WebDriver driver) { super(driver); }
    public void open() {
        driver.get(System.getProperty("baseUrl", "https://www.saucedemo.com"));
        visible(By.id("login-button"));
    }
    public void login(String user, String password) {
        fill(By.id("user-name"), user); fill(By.id("password"), password);
        click(By.id("login-button"));
    }
    public String error() { return visible(By.cssSelector("[data-test='error']")).getText(); }
    public boolean isOpen() { return visible(By.id("login-button")).isDisplayed(); }
}
