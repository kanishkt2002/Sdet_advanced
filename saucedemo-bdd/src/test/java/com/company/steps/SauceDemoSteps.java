package com.company.steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import org.testng.Assert;
import com.company.pages.*;
import com.company.utils.DriverManager;

import java.util.List;
import java.util.Map;

public class SauceDemoSteps {
    
    private LoginPage loginPage;
    private ProductsPage productsPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;
    private CheckoutCompletePage checkoutCompletePage;

    @Given("I navigate to SauceDemo website")
    public void i_navigate_to_sauce_demo_website() {
        System.out.println("Navigating to SauceDemo website...");
        // URL is already navigated in Hooks @Before method
        loginPage = new LoginPage(DriverManager.getDriver());
        System.out.println("LoginPage initialized");
    }

    @Then("I should see the page title as {string}")
    public void i_should_see_the_page_title_as(String expectedTitle) {
        System.out.println("Verifying page title...");
        String actualTitle = loginPage.getPageTitle();
        System.out.println("Expected: " + expectedTitle + ", Actual: " + actualTitle);
        Assert.assertEquals(actualTitle, expectedTitle, 
            "Page title doesn't match. Expected: " + expectedTitle + ", Actual: " + actualTitle);
    }

    @When("I login with username {string} and password {string}")
    public void i_login_with_username_and_password(String username, String password) {
        System.out.println("Logging in with username: " + username);
        loginPage.login(username, password);
        productsPage = new ProductsPage(DriverManager.getDriver());
        System.out.println("Login completed");
    }

    @Then("I should be logged in successfully")
    public void i_should_be_logged_in_successfully() {
        System.out.println("Verifying successful login...");
        Assert.assertTrue(productsPage.isUserLoggedIn(), "User is not logged in successfully");
        System.out.println("Login verification passed");
    }

    @When("I add multiple items to cart")
    public void i_add_multiple_items_to_cart(DataTable dataTable) {
        System.out.println("Adding multiple items to cart...");
        List<String> products = dataTable.asList();
        System.out.println("Products to add: " + products);
        productsPage.addMultipleProductsToCart(products);
        System.out.println("Items added to cart");
    }

    @When("I proceed to checkout")
    public void i_proceed_to_checkout() {
        System.out.println("Proceeding to checkout...");
        productsPage.clickCartIcon();
        cartPage = new CartPage(DriverManager.getDriver());
        cartPage.clickCheckout();
        checkoutPage = new CheckoutPage(DriverManager.getDriver());
        System.out.println("Checkout page loaded");
    }

    @When("I provide checkout information")
    public void i_provide_checkout_information(DataTable dataTable) {
        System.out.println("Providing checkout information...");
        List<Map<String, String>> checkoutInfo = dataTable.asMaps(String.class, String.class);
        Map<String, String> info = checkoutInfo.get(0);
        
        System.out.println("Checkout info: " + info);
        checkoutPage.enterCheckoutInformation(
            info.get("firstName"), 
            info.get("lastName"), 
            info.get("zipCode")
        );
        checkoutPage.clickContinue();
        System.out.println("Checkout information provided");
    }

    @When("I click on finish")
    public void i_click_on_finish() {
        System.out.println("Clicking finish...");
        checkoutPage.clickFinish();
        checkoutCompletePage = new CheckoutCompletePage(DriverManager.getDriver());
        System.out.println("Order completed");
    }

    @Then("I should see the confirmation message {string}")
    public void i_should_see_the_confirmation_message(String expectedMessage) {
        System.out.println("Verifying confirmation message...");
        String actualMessage = checkoutCompletePage.getConfirmationMessage();
        System.out.println("Expected: " + expectedMessage + ", Actual: " + actualMessage);
        Assert.assertTrue(actualMessage.toUpperCase().contains(expectedMessage.toUpperCase()), 
            "Confirmation message doesn't match. Expected: " + expectedMessage + ", Actual: " + actualMessage);
        System.out.println("Confirmation message verified");
    }
}