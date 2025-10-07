package com.company.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

public class ProductsPage extends BasePage {

    @FindBy(css = ".inventory_item")
    private List<WebElement> products;

    @FindBy(css = ".shopping_cart_link")
    private WebElement cartIcon;

    @FindBy(css = ".shopping_cart_badge")
    private WebElement cartBadge;

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public void addProductToCart(String productName) {
        WebElement product = driver.findElement(By.xpath(
            "//div[@class='inventory_item_name ' and text()='" + productName + "']" +
            "/ancestor::div[@class='inventory_item']//button[contains(@id,'add-to-cart')]"));
        click(product);
    }

    public void addMultipleProductsToCart(List<String> productNames) {
        for (String productName : productNames) {
            addProductToCart(productName);
        }
    }

    public void clickCartIcon() {
        click(cartIcon);
    }

    public int getCartItemCount() {
        try {
            return Integer.parseInt(getText(cartBadge));
        } catch (Exception e) {
            return 0; // Return 0 if cart is empty
        }
    }

    public boolean isUserLoggedIn() {
        return driver.getCurrentUrl().contains("inventory.html");
    }
}