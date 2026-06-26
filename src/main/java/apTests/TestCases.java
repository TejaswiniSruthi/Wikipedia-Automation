
package apTests;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
//Selenium Imports
import java.util.logging.Level;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.remote.BrowserType;
///
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public class TestCases {
    RemoteWebDriver driver;

    public TestCases() throws MalformedURLException {
        System.out.println("Constructor: TestCases");

        final DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setBrowserName(BrowserType.CHROME);
        driver = new RemoteWebDriver(new URL("http://localhost:8082/wd/hub"), capabilities);


        // Set browser to maximize and wait
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();

    }

    public void testCase01() throws InterruptedException {
        System.out.println("Start Test case: testCase01");
        driver.get("https://www.wikipedia.org");
        Thread.sleep(6000);
        String url = driver.getCurrentUrl();
        String title = driver.getTitle();
        System.out.println("The current URL is: " + url);
        System.out.println("The current Title is: " + title);
        System.out.println("end Test case: testCase01");
        System.out.println();
    }

    public void testCase02() throws InterruptedException {
        System.out.println("Start Test case: testCase02");
        driver.get("https://www.wikipedia.org");
        WebElement Header = driver.findElement(By.tagName("h1"));
        System.out.println("Header: " + Header.getText());
        Thread.sleep(1000);
        WebElement body = driver.findElement(By.tagName("body"));
        body.sendKeys(Keys.PAGE_DOWN); 
        Thread.sleep(4000);
        WebElement footer = driver.findElement(By.className("site-license"));

        List<WebElement> links = footer.findElements(By.tagName("a"));
        for (WebElement link : links) {
            String text = link.getText();
            if (text.contains("Terms of Use")) {
                System.out.println("'Terms of Use' is present!");
            } else if (text.contains("Privacy Policy")) {
                System.out.println("'Privacy Policy' is present!");
            }
        }
        System.out.println("end Test case: testCase02");
        System.out.println();
    }

    public void testCase03() throws InterruptedException {
        System.out.println("Start Test case: testCase03");
        driver.get("https://www.wikipedia.org");
        WebElement search = driver.findElement(By.id("searchInput"));
        search.sendKeys("apple");
        Thread.sleep(1000);
        List<WebElement> links = driver.findElements(By.className("suggestion-link"));
        for(WebElement link:links){
            String linkTxt = link.getAttribute("href");
            // System.out.println(linkTxt);
            if(linkTxt.contains("Apple_Inc.")){
                System.out.println("Opening Apple_Inc search results!");
                link.click();
                break;
            }
        }
        Thread.sleep(2000);
        List<WebElement> founders = driver.findElements(By.xpath("//th[@class = 'infobox-label' and text() = 'Founders']/../td/div/ul/li/a"));
        for(WebElement founder:founders){
            if(founder.getText().contains("Steve Jobs")){
                System.out.println("Steve Jobs is one of the founder of Apple.Inc");
            }
        }
        System.out.println("end Test case: testCase03");
        System.out.println();
    }

    public void testCase04() throws InterruptedException {
        System.out.println("Start Test case: testCase04");
        driver.get("https://www.wikipedia.org");
        WebElement search = driver.findElement(By.id("searchInput"));
        search.sendKeys("microsoft");
        Thread.sleep(1000);
        List<WebElement> links = driver.findElements(By.className("suggestion-link"));
        for(WebElement link:links){
            String linkTxt = link.getAttribute("href");
            // System.out.println(linkTxt);
            if(linkTxt.contains("Microsoft")){
                System.out.println("Opening Microsoft search results!");
                link.click();
                break;
            }
        }
        Thread.sleep(2000);
        List<WebElement> founders = driver.findElements(By.xpath("//th[@class = 'infobox-label' and text() = 'Founders']/../td/div/ul/li/a"));
        for(WebElement founder:founders){
            if(founder.getText().contains("Bill Gates")){
                System.out.println("Bill Gates is one of the founder of Microsoft");
                founder.click();
                Thread.sleep(2000);
                break;
            }
        }
        String url = driver.getCurrentUrl();
        System.out.println("Current URL: " + url);
        if(url.contains("Bill_Gates")){
            System.out.println("Bill Gates Page");
        }
        System.out.println("end Test case: testCase04");
        System.out.println();
    }

    public void testCase05() throws InterruptedException {
        System.out.println("Start Test case: testCase05");
        driver.get("https://en.wikipedia.org/");
        WebElement menu = driver.findElement(By.id("vector-main-menu-dropdown-checkbox"));
        menu.click();
        WebElement about = driver.findElement(By.id("n-aboutsite"));
        about.click();
        String curl = driver.getCurrentUrl();
        if(curl.contains("About")){
            System.out.println("User is in ABOUT page");
        }
        System.out.println("end Test case: testCase05");
        System.out.println();
    }
}

