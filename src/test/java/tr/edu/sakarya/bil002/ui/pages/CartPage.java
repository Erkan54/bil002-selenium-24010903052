package tr.edu.sakarya.bil002.ui.pages;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
public class CartPage extends BasePage {
    public CartPage(WebDriver driver) { super(driver); }
    public List<String> products() {
        wait.until(ExpectedConditions.textToBe(By.cssSelector("[data-test='title']"), "Your Cart"));
        return driver.findElements(By.cssSelector("[data-test='inventory-item-name']")).stream().map(e -> e.getText()).toList();
    }
    public void remove(String product) {
        By item = By.xpath("//div[@data-test='inventory-item'][.//div[@data-test='inventory-item-name' and text()='" + product + "']]");
        click(By.xpath("//div[@data-test='inventory-item'][.//div[@data-test='inventory-item-name' and text()='" + product + "']]//button"));
        wait.until(ExpectedConditions.numberOfElementsToBe(item, 0));
    }
    public void checkout() { click(By.id("checkout")); }
}
