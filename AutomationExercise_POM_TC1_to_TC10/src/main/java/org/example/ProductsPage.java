package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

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
}