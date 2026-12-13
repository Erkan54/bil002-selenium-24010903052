package tr.edu.sakarya.bil002.ui.pages;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
public class InventoryPage extends BasePage {
    public InventoryPage(WebDriver driver) { super(driver); }
    public void add(String product) {
        click(By.xpath("//div[@data-test='inventory-item'][.//div[@data-test='inventory-item-name' and text()='" + product + "']]//button"));
    }
    public void cart() {
        click(By.cssSelector("[data-test='shopping-cart-link']"));
        wait.until(ExpectedConditions.urlContains("cart.html"));
        wait.until(ExpectedConditions.textToBe(By.cssSelector("[data-test='title']"), "Your Cart"));
    }
    public int badge() { return Integer.parseInt(visible(By.cssSelector("[data-test='shopping-cart-badge']")).getText()); }
    public void sortLowToHigh() {
        new Select(visible(By.cssSelector("[data-test='product-sort-container']"))).selectByValue("lohi");
        wait.until(d -> new Select(d.findElement(By.cssSelector("[data-test='product-sort-container']"))).getFirstSelectedOption().getAttribute("value").equals("lohi"));
    }
    public List<Double> prices() {
        visible(By.cssSelector("[data-test='inventory-item-price']"));
        return driver.findElements(By.cssSelector("[data-test='inventory-item-price']")).stream()
            .map(e -> Double.valueOf(e.getText().replace("$", ""))).toList();
    }
    public void logout() {
        click(By.id("react-burger-menu-btn")); click(By.id("logout_sidebar_link"));
    }
}
