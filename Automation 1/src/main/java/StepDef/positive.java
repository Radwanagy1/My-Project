package StepDef;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import pages.Assits;

public class positive extends Assits {
    @Given("user on login page")
    public static void openbrowser() {
        Assits.openbrowser();
    }

    @When("user logs in with valid Username {string} and Password {string}")
    public static void login(String user, String pass) {
        browser.findElement(By.id("user-name")).sendKeys(user);
        browser.findElement(By.id("password")).sendKeys(pass);
        browser.findElement(By.id("login-button")).click();
    }

    @Then("User add first product to cart")
    public static void productone() {
        browser.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        browser.findElement(By.id("shopping_cart_container")).click();
        browser.findElement(By.id("continue-shopping")).click();
    }

    @And("add second product to cart")
    public static void producttwo() {
        browser.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
        browser.findElement(By.id("shopping_cart_container")).click();
        browser.findElement(By.id("checkout")).click();
    }

    @And("proceed to checkout")
    // =========================================================
    public static void checkout() {
        browser.findElement(By.id("first-name")).sendKeys("Radwa");
        browser.findElement(By.id("last-name")).sendKeys("nagy");
        browser.findElement(By.id("postal-code")).sendKeys("910");
        browser.findElement(By.id("continue")).click();
        browser.findElement(By.id("finish")).click();
    }

    @And("User logout")
    public static void productpage() throws InterruptedException {
        browser.findElement(By.id("back-to-products")).click();
        browser.findElement(By.id("react-burger-menu-btn")).click();


        Thread.sleep(200);
        browser.findElement(By.id("logout_sidebar_link")).click();

    }

    @And("close browser")
    public static void closebrowser() throws InterruptedException {
        Assits.closebrowser();
    }
}

