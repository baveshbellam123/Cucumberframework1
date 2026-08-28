package Stepdefinitions;

import Driverfractory.DriverFactory;
import Pages.HomePage;
import Pages.SearchPage;
import Utils.ConfigReader;
import dev.failsafe.internal.util.Assert;




public class FlipkartSteps {

	    private HomePage homePage;
	    private SearchPage searchPage;


	    @Given("user is on Flipkart home page")
	    public void user_is_on_flipkart_home_page() {

	        DriverFactory.getDriver()
	                .get(ConfigReader.getProperty("url"));

	        homePage =
	                new HomePage(
	                        DriverFactory.getDriver());

	        searchPage =
	                new SearchPage(
	                        DriverFactory.getDriver());
	    }


	    @When("user searches for {string}")
	    public void user_searches_for(String product) {

	        homePage.searchProduct(product);
	    }


	    @Then("search results should be displayed")
	    public void search_results_should_be_displayed() {

	        boolean result =
	                searchPage.isSearchResultDisplayed();

	    }
	}


