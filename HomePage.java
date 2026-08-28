package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;


public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By searchBox =
            By.name("q");

    private By searchButton =
            By.cssSelector("button[type='submit']");

    public HomePage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10));
    }

    public void searchProduct(String product) {

        driver.findElement(searchBox).clear();

        driver.findElement(searchBox)
                .sendKeys(product);

        driver.findElement(searchButton)
                .click();
    }
}
