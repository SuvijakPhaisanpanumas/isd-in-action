package tacos;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.htmlunit.HtmlUnitDriver;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.web.servlet.client.RestTestClient;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
public class DesignAndOrderTacosBrowserTest {

  private static HtmlUnitDriver browser;

  @LocalServerPort
  private int port;

  @BeforeAll
  public static void setup() {
    browser = new HtmlUnitDriver();
    browser.manage().timeouts()
        .implicitlyWait(Duration.ofSeconds(10));
  }

  @AfterAll
  public static void closeBrowser() {
    browser.quit();
  }

  @Test
  public void testDesignATacoPage_HappyPath() throws Exception {
    browser.get(homePageUrl());
    clickDesignATaco();
<<<<<<< HEAD
    registerAndLogin("testuser1", "password");
=======
    assertLandedOnLoginPage();
    doRegistration("testuser1", "testpassword");
    assertLandedOnLoginPage();
    doLogin("testuser1", "testpassword");

>>>>>>> 94e30ba0403af0ee104f951c7bfd8731a85ee655
    assertDesignPageElements();
    buildAndSubmitATaco("Basic Taco", "FLTO", "GRBF", "CHED", "TMTO", "SLSA");

    // อยู่ที่หน้า /cart -> กดออกแบบทาโก้เพิ่ม
    clickBuildAnotherTaco();
    buildAndSubmitATaco("Another Taco", "COTO", "CARN", "JACK", "LETC", "SRCR");
<<<<<<< HEAD
    proceedToCheckoutFromCart();
    fillInAndSubmitOrderForm();
    assertThat(browser.getCurrentUrl()).isEqualTo(homePageUrl());
    logout();
=======

    // อยู่ที่หน้า /cart -> กดไปหน้าชำระเงิน (/orders/current)
    clickProceedToCheckout();
    fillInAndSubmitOrderForm();
    assertThat(browser.getCurrentUrl()).isEqualTo(homePageUrl());
    doLogout();
>>>>>>> 94e30ba0403af0ee104f951c7bfd8731a85ee655
  }

  @Test
  public void testDesignATacoPage_EmptyOrderInfo() throws Exception {
    browser.get(homePageUrl());
    clickDesignATaco();
<<<<<<< HEAD
    registerAndLogin("testuser2", "password");
=======
    assertLandedOnLoginPage();
    doRegistration("testuser2", "testpassword");
    assertLandedOnLoginPage();
    doLogin("testuser2", "testpassword");

>>>>>>> 94e30ba0403af0ee104f951c7bfd8731a85ee655
    assertDesignPageElements();
    buildAndSubmitATaco("Basic Taco", "FLTO", "GRBF", "CHED", "TMTO", "SLSA");

    clickProceedToCheckout();
    submitEmptyOrderForm();
    fillInAndSubmitOrderForm();
    assertThat(browser.getCurrentUrl()).isEqualTo(homePageUrl());
<<<<<<< HEAD
    logout();
=======
    doLogout();
>>>>>>> 94e30ba0403af0ee104f951c7bfd8731a85ee655
  }

  @Test
  public void testDesignATacoPage_InvalidOrderInfo() throws Exception {
    browser.get(homePageUrl());
    clickDesignATaco();
<<<<<<< HEAD
    registerAndLogin("testuser3", "password");
=======
    assertLandedOnLoginPage();
    doRegistration("testuser3", "testpassword");
    assertLandedOnLoginPage();
    doLogin("testuser3", "testpassword");

>>>>>>> 94e30ba0403af0ee104f951c7bfd8731a85ee655
    assertDesignPageElements();
    buildAndSubmitATaco("Basic Taco", "FLTO", "GRBF", "CHED", "TMTO", "SLSA");

    clickProceedToCheckout();
    submitInvalidOrderForm();
    fillInAndSubmitOrderForm();
    assertThat(browser.getCurrentUrl()).isEqualTo(homePageUrl());
<<<<<<< HEAD
    logout();
=======
    doLogout();
  }

  //
  // Security & Authentication helper methods
  //
  private void assertLandedOnLoginPage() {
    assertThat(browser.getCurrentUrl()).isEqualTo(loginPageUrl());
  }

  private void doRegistration(String username, String password) {
    browser.findElement(By.linkText("here")).click();
    assertThat(browser.getCurrentUrl()).isEqualTo(registrationPageUrl());
    browser.findElement(By.name("username")).sendKeys(username);
    browser.findElement(By.name("password")).sendKeys(password);
    browser.findElement(By.name("confirm")).sendKeys(password);
    browser.findElement(By.name("fullname")).sendKeys("Test McTest");
    browser.findElement(By.name("street")).sendKeys("1234 Test Street");
    browser.findElement(By.name("city")).sendKeys("Testville");
    browser.findElement(By.name("state")).sendKeys("TX");
    browser.findElement(By.name("zip")).sendKeys("12345");
    browser.findElement(By.name("phone")).sendKeys("123-123-1234");
    browser.findElement(By.cssSelector("form#registerForm")).submit();
  }

  private void doLogin(String username, String password) {
    browser.findElement(By.cssSelector("input#username")).sendKeys(username);
    browser.findElement(By.cssSelector("input#password")).sendKeys(password);
    browser.findElement(By.cssSelector("form#loginForm")).submit();
  }

  private void doLogout() {
    List<WebElement> logoutForms = browser.findElements(By.cssSelector("form#logoutForm"));
    if (!logoutForms.isEmpty()) {
      logoutForms.get(0).submit();
    }
>>>>>>> 94e30ba0403af0ee104f951c7bfd8731a85ee655
  }

  //
  // Browser test action methods
  //
  private void registerAndLogin(String username, String password) {
    assertThat(browser.getCurrentUrl()).isEqualTo(loginPageUrl());
    browser.findElement(By.cssSelector("a[href='/register']")).click();
    assertThat(browser.getCurrentUrl()).isEqualTo(registerPageUrl());

    fillField("input[name='username']", username);
    fillField("input[name='password']", password);
    fillField("input[name='confirm']", password);
    fillField("input[name='fullname']", "Test User");
    fillField("input[name='street']", "123 Taco Street");
    fillField("input[name='city']", "Bangkok");
    fillField("input[name='state']", "BK");
    fillField("input[name='zip']", "10110");
    fillField("input[name='phone']", "0812345678");
    browser.findElement(By.cssSelector("form")).submit();

    assertThat(browser.getCurrentUrl()).isEqualTo(loginPageUrl());
    fillField("input[name='username']", username);
    fillField("input[name='password']", password);
    browser.findElement(By.cssSelector("form")).submit();

    assertThat(browser.getCurrentUrl()).isEqualTo(designPageUrl());
  }

  private void logout() {
    browser.findElement(By.cssSelector("form#logoutForm")).submit();
    assertThat(browser.getCurrentUrl()).satisfiesAnyOf(
        url -> assertThat(url).isEqualTo(homePageUrl()),
        url -> assertThat(url).startsWith(loginPageUrl())
    );
  }

  private void buildAndSubmitATaco(String name, String... ingredients) {
    assertDesignPageElements();

    for (String ingredient : ingredients) {
      browser.findElement(By.cssSelector("input[value='" + ingredient + "']")).click();
    }
    browser.findElement(By.cssSelector("input#name")).sendKeys(name);
    browser.findElement(By.cssSelector("form#tacoForm")).submit();
  }

  private void assertDesignPageElements() {
    assertThat(browser.getCurrentUrl()).isEqualTo(designPageUrl());
    List<WebElement> ingredientGroups = browser.findElements(By.className("ingredient-group"));
    assertThat(ingredientGroups.size()).isEqualTo(6);

    WebElement wrapGroup = browser.findElement(By.cssSelector("div.ingredient-group#wraps"));
    List<WebElement> wraps = wrapGroup.findElements(By.tagName("div"));
    assertThat(wraps.size()).isEqualTo(3);
    assertIngredient(wrapGroup, 0, "FLTO", "Flour Tortilla");
    assertIngredient(wrapGroup, 1, "COTO", "Corn Tortilla");
    assertIngredient(wrapGroup, 2, "WWTO", "Whole Wheat Tortilla");

    WebElement proteinGroup = browser.findElement(By.cssSelector("div.ingredient-group#proteins"));
    List<WebElement> proteins = proteinGroup.findElements(By.tagName("div"));
    assertThat(proteins.size()).isEqualTo(2);
    assertIngredient(proteinGroup, 0, "GRBF", "Ground Beef");
    assertIngredient(proteinGroup, 1, "CARN", "Carnitas");

    WebElement cheeseGroup = browser.findElement(By.cssSelector("div.ingredient-group#cheeses"));
    List<WebElement> cheeses = cheeseGroup.findElements(By.tagName("div"));
    assertThat(cheeses.size()).isEqualTo(2);
    assertIngredient(cheeseGroup, 0, "CHED", "Cheddar");
    assertIngredient(cheeseGroup, 1, "JACK", "Monterrey Jack");

    WebElement veggieGroup = browser.findElement(By.cssSelector("div.ingredient-group#veggies"));
    List<WebElement> veggies = veggieGroup.findElements(By.tagName("div"));
    assertThat(veggies.size()).isEqualTo(2);
    assertIngredient(veggieGroup, 0, "TMTO", "Diced Tomatoes");
    assertIngredient(veggieGroup, 1, "LETC", "Lettuce");

    WebElement sauceGroup = browser.findElement(By.cssSelector("div.ingredient-group#sauces"));
    List<WebElement> sauces = sauceGroup.findElements(By.tagName("div"));
    assertThat(sauces.size()).isEqualTo(2);
    assertIngredient(sauceGroup, 0, "SLSA", "Salsa");
    assertIngredient(sauceGroup, 1, "SRCR", "Sour Cream");

    WebElement drinkGroup = browser.findElement(By.cssSelector("div.ingredient-group#drinks"));
    List<WebElement> drinks = drinkGroup.findElements(By.tagName("div"));
    assertThat(drinks.size()).isEqualTo(2);
    assertIngredient(drinkGroup, 0, "COLA", "Coca-Cola");
    assertIngredient(drinkGroup, 1, "WATR", "Mineral Water");
  }

<<<<<<< HEAD
  private void proceedToCheckoutFromCart() {
    assertThat(browser.getCurrentUrl()).isEqualTo(cartPageUrl());
    browser.findElement(By.cssSelector("a[href='/orders/current']")).click();
    assertThat(browser.getCurrentUrl()).isEqualTo(currentOrderDetailsPageUrl());
  }

=======
>>>>>>> 94e30ba0403af0ee104f951c7bfd8731a85ee655
  private void fillInAndSubmitOrderForm() {
    assertThat(browser.getCurrentUrl()).startsWith(orderDetailsPageUrl());
    fillField("input#deliveryName", "Ima Hungry");
    fillField("input#deliveryStreet", "1234 Culinary Blvd.");
    fillField("input#deliveryCity", "Foodsville");
    fillField("input#deliveryState", "CO");
    fillField("input#deliveryZip", "81019");
    fillField("input#ccNumber", "4111111111111111");
    fillField("input#ccExpiration", "10/24");
    fillField("input#ccCVV", "123");
<<<<<<< HEAD
    browser.findElement(By.cssSelector("form:not(#logoutForm)")).submit();
  }

  private void submitEmptyOrderForm() {
    proceedToCheckoutFromCart();
=======
    browser.findElement(By.cssSelector("form#orderForm")).submit();
  }

  private void submitEmptyOrderForm() {
    assertThat(browser.getCurrentUrl()).isEqualTo(currentOrderDetailsPageUrl());
    // เคลียร์ค่าที่ระบบดึงจากโปรไฟล์ User มาเติมให้อัตโนมัติ
>>>>>>> 94e30ba0403af0ee104f951c7bfd8731a85ee655
    fillField("input#deliveryName", "");
    fillField("input#deliveryStreet", "");
    fillField("input#deliveryCity", "");
    fillField("input#deliveryState", "");
    fillField("input#deliveryZip", "");
<<<<<<< HEAD
    browser.findElement(By.cssSelector("form:not(#logoutForm)")).submit();
=======
    browser.findElement(By.cssSelector("form#orderForm")).submit();
>>>>>>> 94e30ba0403af0ee104f951c7bfd8731a85ee655

    assertThat(browser.getCurrentUrl()).isEqualTo(orderDetailsPageUrl());

    List<String> validationErrors = getValidationErrorTexts();
    assertThat(validationErrors.size()).isEqualTo(9);
    assertThat(validationErrors).containsExactlyInAnyOrder(
        "Please correct the problems below and resubmit.",
        "Delivery name is required",
        "Street is required",
        "City is required",
        "State is required",
        "Zip code is required",
        "Not a valid credit card number",
        "Must be formatted MM/YY",
<<<<<<< HEAD
        "Invalid CVV"
    );
=======
        "Invalid CVV");
>>>>>>> 94e30ba0403af0ee104f951c7bfd8731a85ee655
  }

  private List<String> getValidationErrorTexts() {
    List<WebElement> validationErrorElements = browser.findElements(By.className("validationError"));
    return validationErrorElements.stream()
<<<<<<< HEAD
        .map(WebElement::getText)
=======
        .map(el -> el.getText())
>>>>>>> 94e30ba0403af0ee104f951c7bfd8731a85ee655
        .collect(Collectors.toList());
  }

  private void submitInvalidOrderForm() {
    proceedToCheckoutFromCart();
    fillField("input#deliveryName", "I");
    fillField("input#deliveryStreet", "1");
    fillField("input#deliveryCity", "F");
    fillField("input#deliveryState", "C");
    fillField("input#deliveryZip", "8");
    fillField("input#ccNumber", "1234432112344322");
    fillField("input#ccExpiration", "14/91");
    fillField("input#ccCVV", "1234");
<<<<<<< HEAD
    browser.findElement(By.cssSelector("form:not(#logoutForm)")).submit();
=======
    browser.findElement(By.cssSelector("form#orderForm")).submit();
>>>>>>> 94e30ba0403af0ee104f951c7bfd8731a85ee655

    assertThat(browser.getCurrentUrl()).isEqualTo(orderDetailsPageUrl());

    List<String> validationErrors = getValidationErrorTexts();
    assertThat(validationErrors.size()).isEqualTo(4);
    assertThat(validationErrors).containsExactlyInAnyOrder(
        "Please correct the problems below and resubmit.",
        "Not a valid credit card number",
        "Must be formatted MM/YY",
<<<<<<< HEAD
        "Invalid CVV"
    );
=======
        "Invalid CVV");
>>>>>>> 94e30ba0403af0ee104f951c7bfd8731a85ee655
  }

  private void fillField(String fieldName, String value) {
    WebElement field = browser.findElement(By.cssSelector(fieldName));
    field.clear();
    field.sendKeys(value);
  }

  private void assertIngredient(WebElement ingredientGroup,
                                int ingredientIdx, String id, String name) {
    List<WebElement> items = ingredientGroup.findElements(By.tagName("div"));
    WebElement ingredient = items.get(ingredientIdx);
    assertThat(
        ingredient.findElement(By.tagName("input")).getAttribute("value"))
        .isEqualTo(id);
    assertThat(
        ingredient.findElement(By.tagName("span")).getText())
        .isEqualTo(name);
  }

  private void clickDesignATaco() {
    assertThat(browser.getCurrentUrl()).isEqualTo(homePageUrl());
    browser.findElement(By.cssSelector("a[id='design']")).click();
  }

  private void clickBuildAnotherTaco() {
    assertThat(browser.getCurrentUrl()).isEqualTo(cartPageUrl());
<<<<<<< HEAD
    browser.findElement(By.cssSelector("a[href='/design']")).click();
  }

=======
    browser.findElement(By.cssSelector("a[id='another']")).click();
  }

  private void clickProceedToCheckout() {
    assertThat(browser.getCurrentUrl()).isEqualTo(cartPageUrl());
    browser.findElement(By.cssSelector("a[id='checkout']")).click();
  }

>>>>>>> 94e30ba0403af0ee104f951c7bfd8731a85ee655
  //
  // URL helper methods
  //
  private String homePageUrl() {
    return "http://localhost:" + port + "/";
  }

  private String loginPageUrl() {
    return homePageUrl() + "login";
  }

  private String registrationPageUrl() {
    return homePageUrl() + "register";
  }

  private String designPageUrl() {
    return homePageUrl() + "design";
  }

  private String cartPageUrl() {
    return homePageUrl() + "cart";
  }

  private String loginPageUrl() {
    return homePageUrl() + "login";
  }

  private String registerPageUrl() {
    return homePageUrl() + "register";
  }

  private String cartPageUrl() {
    return homePageUrl() + "cart";
  }

  private String orderDetailsPageUrl() {
    return homePageUrl() + "orders";
  }

  private String currentOrderDetailsPageUrl() {
    return homePageUrl() + "orders/current";
  }
<<<<<<< HEAD

=======
>>>>>>> 94e30ba0403af0ee104f951c7bfd8731a85ee655
}