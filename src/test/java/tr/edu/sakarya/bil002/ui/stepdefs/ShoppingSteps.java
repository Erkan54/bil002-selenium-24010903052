package tr.edu.sakarya.bil002.ui.stepdefs;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import tr.edu.sakarya.bil002.ui.pages.*;
public class ShoppingSteps {
    private LoginPage login() { return new LoginPage(BrowserSession.driver()); }
    private InventoryPage inventory() { return new InventoryPage(BrowserSession.driver()); }
    private CartPage cart() { return new CartPage(BrowserSession.driver()); }
    private CheckoutPage checkout() { return new CheckoutPage(BrowserSession.driver()); }
    @Given("the demo login page is open")
    public void open() { login().open(); }
    @When("I log in as {string} with password {string}")
    public void credentials(String user, String pass) { login().login(user, pass); }
    @Then("the product catalogue is displayed")
    public void catalogue() { assertEquals("Products", inventory().title()); }
    @Then("the login error contains {string}")
    public void loginError(String message) { assertTrue(login().error().contains(message)); }
    @Given("I am shopping as a standard demo user")
    public void shopper() { open(); credentials("standard_user", "secret_sauce"); catalogue(); }
    @When("I add {string} to my basket")
    public void add(String product) { inventory().add(product); }
    @When("I open my basket")
    public void openCart() { inventory().cart(); }
    @Then("the basket contains exactly {string}")
    public void contains(String product) { assertEquals(List.of(product), cart().products()); }
    @Then("the basket badge shows {int} products")
    public void badge(int expected) { assertEquals(expected, inventory().badge()); }
    @When("I remove {string} from my basket")
    public void remove(String product) { cart().remove(product); }
    @Then("my basket is empty")
    public void empty() { assertTrue(cart().products().isEmpty()); }
    @When("I sort products by increasing price")
    public void sort() { inventory().sortLowToHigh(); }
    @Then("all product prices are in increasing order")
    public void sorted() {
        List<Double> prices = inventory().prices(); assertTrue(prices.size() >= 2);
        List<Double> expected = new ArrayList<>(prices); Collections.sort(expected); assertEquals(expected, prices);
    }
    @When("I log out")
    public void logout() { inventory().logout(); }
    @Then("the login page is displayed")
    public void loggedOut() { assertTrue(login().isOpen()); }
    @Given("my basket contains a backpack and a bike light")
    public void twoProducts() { shopper(); add("Sauce Labs Backpack"); add("Sauce Labs Bike Light"); openCart(); }
    @When("I begin checkout")
    public void begin() { cart().checkout(); }
    @When("I provide delivery details {string}, {string}, {string}")
    public void delivery(String first, String last, String postal) { checkout().details(first, last, postal); }
    @Then("the checkout error contains {string}")
    public void checkoutError(String message) { assertTrue(checkout().error().contains(message)); }
    @Then("the order subtotal is {double} and total includes the displayed tax")
    public void totals(double expected) {
        assertEquals(expected, checkout().subtotal(), 0.001);
        assertEquals(checkout().subtotal() + checkout().tax(), checkout().total(), 0.001);
    }
    @When("I confirm my order")
    public void confirm() { checkout().finish(); }
    @Then("I see the order confirmation")
    public void confirmation() { assertEquals("Thank you for your order!", checkout().confirmation()); }
    @When("I cancel checkout")
    public void cancel() { checkout().cancel(); }
    @Then("both selected products remain in my basket")
    public void retained() {
        assertEquals(List.of("Sauce Labs Backpack", "Sauce Labs Bike Light"), cart().products());
    }
}
