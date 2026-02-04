package pages;

import org.openqa.selenium.By;
import java.time.Duration;
import org.openqa.selenium.WebDriver;

public class AmazonHomePage {

    WebDriver driver;

    public AmazonHomePage(WebDriver driver) {
        this.driver = driver;
    }

    By searchBox = By.id("twotabsearchtextbox");
    By searchButton = By.id("nav-search-submit-button");
    By firstProduct = By.xpath("(//div[@data-component-type='s-search-result'])[1]");
    By addToCartButton = By.id("add-to-cart-button");
    By cartCount = By.id("nav-cart-count");

    public void searchProduct(String product) {
        driver.findElement(searchBox).sendKeys(product);
        driver.findElement(searchButton).click();
    }

    public boolean isResultDisplayed() {
        return driver.findElements(firstProduct).size() > 0;
    }

    public void openFirstProduct() {

        String parentWindow = driver.getWindowHandle();

        driver.findElement(firstProduct).click();

        for (String window : driver.getWindowHandles()) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }
    }

    public void addProductToCart() {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.findElement(addToCartButton).click();
    }

    public boolean isCartUpdated() {
        return Integer.parseInt(driver.findElement(cartCount).getText()) > 0;
    }
}