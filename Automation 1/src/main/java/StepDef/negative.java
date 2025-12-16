package StepDef;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import pages.Assits;

public class negative extends Assits {
    @Given("user on open login page")
    public static void openbrowser() {
        Assits.openbrowser();
    }

    @When("user logs in with Username {string} and Password {string}")
    public static void invalidUser(String user, String pass) {
        browser.findElement(By.id("user-name")).sendKeys(user);
        browser.findElement(By.id("password")).sendKeys(pass);
        browser.findElement(By.id("login-button")).click();
    }

    @Then("leave a checkout field blank and click continue")
    public static void Checkout() {

        browser.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        browser.findElement(By.id("shopping_cart_container")).click();
        browser.findElement(By.id("checkout")).click();
        browser.findElement(By.id("continue")).click();
    }

    @Then("add a product and open cart and click remove")
    public static void Remove() {
        browser.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
        browser.findElement(By.id("shopping_cart_container")).click();
        browser.findElement(By.id("remove-sauce-labs-bike-light")).click();
    }

    @And("close the browser")
    public static void closechrome() throws InterruptedException {

        Assits.closebrowser();
    }

}

