package tr.edu.sakarya.bil002.ui.stepdefs;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
public class BrowserSession {
    private static final ThreadLocal<WebDriver> DRIVERS = new ThreadLocal<>();
    static WebDriver driver() { return DRIVERS.get(); }
    @Before
    public void start() {
        ChromeOptions options = new ChromeOptions();
        if (Boolean.parseBoolean(System.getProperty("headless", "true"))) options.addArguments("--headless=new");
        options.addArguments("--window-size=1440,1000", "--disable-search-engine-choice-screen", "--no-first-run", "--guest");
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false); prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);
        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().pageLoadTimeout(java.time.Duration.ofSeconds(40));
        DRIVERS.set(driver);
    }
    @After
    public void stop(Scenario scenario) throws Exception {
        WebDriver driver = driver();
        if (driver == null) return;
        try {
            byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(png, "image/png", scenario.getName());
            Path folder = Path.of("target", "screenshots"); Files.createDirectories(folder);
            Files.write(folder.resolve(scenario.getId().replaceAll("[^a-zA-Z0-9-]", "_") + ".png"), png);
        } finally { driver.quit(); DRIVERS.remove(); }
    }
}
