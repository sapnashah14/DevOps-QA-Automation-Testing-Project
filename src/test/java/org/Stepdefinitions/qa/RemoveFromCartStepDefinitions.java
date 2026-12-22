package org.Stepdefinitions.qa;

import java.io.IOException;
import java.time.Duration;

import org.Hooks.qa.Hooks;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.pages.qa.CartPage;
import org.pages.qa.ProductsDetailPage;
import org.pages.qa.ProductsPage;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RemoveFromCartStepDefinitions {

	static WebDriver driver;
	ProductsPage pp;
	ProductsDetailPage pdp;
	CartPage cp;

	@When("I add Blue Top to the cart")
	public void i_add_blue_top_to_the_cart() throws IOException {
		driver = Hooks.driver;

		pdp = new ProductsDetailPage(driver);
		pp = new ProductsPage(driver);
		cp = new CartPage(driver);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		pp.blueTopDetailsClick();
		pdp.addToCartBtn();
	}

	@When("I remove Blue Top from the cart")
	public void i_remove_blue_top_from_the_cart() {

		// pp.navContinueShoppingClick();
		pp.viewCartClick();
		cp.cartDeleteBtn();

	}

	@Then("the cart should be empty")
	public void the_cart_should_be_empty() {

		Assert.assertTrue(cp.getEmptyCartMessage().contains("Cart is empty!"));

	}

}
