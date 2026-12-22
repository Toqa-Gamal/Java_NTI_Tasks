package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.By;

import java.util.ArrayList;
import java.util.List;

public class ProductsPage extends BasePage {

    public ProductsPage(WebDriver driver) {
        super(driver);

    }

    @FindBy(css = "h2.title.text-center")
    private WebElement pageHeader;

    @FindBy(css = "div.features_items div.product-image-wrapper")
    private List<WebElement> productCards;

    @FindBy(css = "div.features_items .productinfo p")
    private List<WebElement> productNames;

    @FindBy(xpath = "(//a[contains(.,'View Product')])[1]")
    private WebElement firstViewProductLink;

    @FindBy(id = "search_product")
    private WebElement searchInput;

    @FindBy(id = "submit_search")
    private WebElement searchButton;

    @FindBy(css = "div.features_items .productinfo h2")
    private List<WebElement> productPrices;

    public String getPageHeader() {
        return getText(pageHeader);
    }

    public boolean isProductsListVisible() {
        wait.until(ExpectedConditions.visibilityOfAllElements(productCards));
        return !productCards.isEmpty();
    }

    public void clickFirstViewProduct() {
        scrollToElement(firstViewProductLink);
        myClick(firstViewProductLink);
    }

    public void searchProduct(String productName) {
        type(searchInput, productName);
        myClick(searchButton);
    }

    public List<String> getProductNames() {
        wait.until(ExpectedConditions.visibilityOfAllElements(productNames));
        List<String> names = new ArrayList<>();
        for (WebElement product : productNames) {
            names.add(product.getText());
        }
        return names;
    }
    public String getProductNameAt(int index) {
        wait.until(ExpectedConditions.visibilityOfAllElements(productNames));
        return productNames.get(index).getText();
    }

    public String getProductPriceAt(int index) {
        wait.until(ExpectedConditions.visibilityOfAllElements(productPrices));
        return productPrices.get(index).getText();
    }

    // Hovers over the product card and clicks 'Add to cart' from the overlay
    public void addProductToCart(int index) {
        WebElement card = productCards.get(index);
        scrollToElement(card);
        action.moveToElement(card).perform();
        WebElement addButton = card.findElement(By.cssSelector(".product-overlay a.add-to-cart"));
        wait.until(ExpectedConditions.elementToBeClickable(addButton)).click();
    }
}