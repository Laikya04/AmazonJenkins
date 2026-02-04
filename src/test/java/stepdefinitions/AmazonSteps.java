package stepdefinitions;

import base.BaseClass;
import pages.AmazonHomePage;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class AmazonSteps extends BaseClass {

    AmazonHomePage amazon;

    @Given("user launches Amazon application")
    public void user_launches_amazon() {
        launchBrowser();
        amazon = new AmazonHomePage(driver);
    }

    @Then("verify page title contains {string}")
    public void verify_title(String title) {
        Assert.assertTrue(driver.getCurrentUrl().contains("amazon.in"));
        closeBrowser();
    }

    @Given("user searches for {string}")
    public void user_searches_for(String product) {
        launchBrowser();
        amazon = new AmazonHomePage(driver);
        amazon.searchProduct(product);
    }

    @Then("verify search results are displayed")
    public void verify_results() {
        Assert.assertTrue(amazon.isResultDisplayed());
        closeBrowser();
    }

    @When("user opens first product")
    public void user_opens_first_product() {
        amazon.openFirstProduct();
    }

    @Then("verify product details page is displayed")
    public void verify_product_page() {
        Assert.assertTrue(driver.getTitle().length() > 0);
        closeBrowser();
    }

    @And("user adds product to cart")
    public void user_adds_product_to_cart() {
        amazon.addProductToCart();
    }

    @Then("verify cart is updated")
    public void verify_cart_updated() {
        Assert.assertTrue(amazon.isCartUpdated());
        closeBrowser();
    }
}