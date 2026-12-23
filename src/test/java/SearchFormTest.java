import Module.SearchPage;
import java.nio.file.Paths;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchFormTest {
    @Test public void submitsTheExactQuery() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new", "--disable-dev-shm-usage");
        WebDriver browser = new ChromeDriver(options);
        try {
            browser.get(Paths.get("src/test/resources/search.html").toUri().toString());
            SearchPage page = new SearchPage(browser);
            String query = "Laptop Bag & Case";
            page.ClikOnsearhTextBox(query);
            Assert.assertEquals(browser.findElement(By.id("result")).getText(), "");
            page.ClikOnSearhBar();
            Assert.assertEquals(browser.findElement(By.id("result")).getText(), query);
        } finally {
            browser.quit();
        }
    }
}
