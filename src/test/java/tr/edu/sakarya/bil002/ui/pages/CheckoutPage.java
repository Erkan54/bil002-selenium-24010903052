package tr.edu.sakarya.bil002.ui.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
public class CheckoutPage extends BasePage {
    public CheckoutPage(WebDriver driver) { super(driver); }
    public void details(String first, String last, String postal) {
        fill(By.id("first-name"), first); fill(By.id("last-name"), last); fill(By.id("postal-code"), postal);
        click(By.id("continue"));
    }
    public String error() { return visible(By.cssSelector("[data-test='error']")).getText(); }
    public double subtotal() { return money("subtotal-label"); }
    public double tax() { return money("tax-label"); }
    public double total() { return money("total-label"); }
    private double money(String field) {
        return Double.parseDouble(visible(By.cssSelector("[data-test='" + field + "']")).getText().split("\\$")[1]);
    }
    public void finish() { click(By.id("finish")); }
    public void cancel() {
        click(By.id("cancel"));
        wait.until(ExpectedConditions.textToBe(By.cssSelector("[data-test='title']"), "Your Cart"));
    }
    public String confirmation() { return visible(By.cssSelector("[data-test='complete-header']")).getText(); }
}
