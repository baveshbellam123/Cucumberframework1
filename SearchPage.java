package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By searchResults =
            By.cssSelector("div[data-id]");

    public SearchPage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(15));
    }

    public boolean isSearchResultDisplayed() {

        wait.until(
                ExpectedConditions
                        .presenceOfElementLocated(searchResults));

        return driver.findElements(searchResults)
                .size() > 0;
    }
}