package Tests;

import Base.BaseTests;
import Model.Timeout;
import Module.HomePage;
import Module.SearchPage;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchTest extends BaseTests {
    @Test
    public void searchBar() {
        SearchPage searchPager = new SearchPage(driver);
        HomePage homebutton = new HomePage(driver);
        Timeout.timeout();
        searchPager.ClikOnsearchTextBox("Laptop Bag");
        searchPager.ClikOnSearhBar();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("/search?term="));
        String heading = wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h1"))).getText();
        Assert.assertEquals(heading, "Laptop Bags", "Search should show the laptop bag results heading");
        homebutton.ClickOnHome();
        Timeout.timeout();
    }
}
