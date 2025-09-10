import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;
import org.testng.annotations.*;

import java.time.Duration;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;


public class InputsPageTests {
    WebDriver driver;
    WebDriverWait wait;
    Actions actions;

    @BeforeClass
    public void SetupClass() {
    }

    @BeforeTest
    public void Setup() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        actions = new Actions(driver).pause(Duration.ofSeconds(3));
        driver.get("https://the-internet.herokuapp.com/");
    }


    @AfterTest
    public void close() {
        actions.perform();
        if (driver != null)
            driver.quit();
    }

    @BeforeMethod
    public void GoToPage() {
        driver.findElement(By.linkText("Inputs")).click();
    }

    //it runs all the tests from all classes -> fix: IntelliJ → Settings → Build, Execution, Deployment → Build Tools → Maven → Runner
    //Check “Skip tests"
    @Test
    public void ValidateInputWithPositiveValue() {
        //driver.findElement(By.linkText("Inputs")).click();
        WebElement inputElement = driver.findElement(By.cssSelector("#content > div > div > div > input[type=number]"));
        inputElement.click();
        clearText(inputElement);
        inputElement.sendKeys("42");
        wait.until(ExpectedConditions.attributeToBe(inputElement, "value", "42"));
        Reporter.log("Input value is now: " + inputElement.getAttribute("value"), true);
        assertEquals(inputElement.getAttribute("value"), "42", "Value should be 42.");
    }


    @Test
    public void ValidateInputWithNegativeValue() {
        WebElement inputElement = driver.findElement(By.cssSelector("#content > div > div > div > input[type=number]"));
        inputElement.click();
        clearText(inputElement);
        inputElement.sendKeys("-29");
        Reporter.log("Input value is now: " + inputElement.getAttribute("value"), true);
        assertEquals(inputElement.getAttribute("value"), "-29", "Value should be -29.");
    }


    @Test
    public void ValidateInputWithDecimalValue() {
        WebElement inputElement = driver.findElement(By.cssSelector("#content > div > div > div > input[type=number]"));
        inputElement.click();
        clearText(inputElement);
        inputElement.sendKeys("22.45");
        Reporter.log("Input value is now: " + inputElement.getAttribute("value"), true);
        assertEquals(inputElement.getAttribute("value"), "22.45", "Value should be 22.45.");
    }

    @Test
    public void validateIncrementDecrement() {
        WebElement inputElement = driver.findElement(By.cssSelector("#content > div > div > div > input[type=number]"));
        inputElement.click();
        clearText(inputElement);
        inputElement.sendKeys(Keys.ARROW_UP);
        assertEquals(inputElement.getAttribute("value"), "1", "Arrow up increase default value of zero by 1");

        inputElement.sendKeys(Keys.ARROW_DOWN);
        assertEquals(inputElement.getAttribute("value"), "0", "Arrow down decrease default value by 1");

        inputElement.sendKeys(Keys.ARROW_DOWN);
        assertEquals(inputElement.getAttribute("value"), "-1", "Arrow down decrease default value by 1");
    }

    @Test
    public void validateLetters() {
        WebElement inputElement = driver.findElement(By.cssSelector("#content > div > div > div > input[type=number]"));
        inputElement.click();
        clearText(inputElement);
        inputElement.sendKeys("letter");
        assertTrue(inputElement.getAttribute("value").isEmpty(), "Letters should not populate the number field");
    }

    @Test
    public void clickUpDownArrows() {
        WebElement inputElement = driver.findElement(By.cssSelector("#content > div > div > div > input[type=number]"));
        inputElement.click();
        clearText(inputElement);
        inputElement.sendKeys("24");

        JavascriptExecutor jsExecuter = (JavascriptExecutor) driver;
        jsExecuter.executeScript("arguments[0].stepUp();", inputElement);
        assertEquals(inputElement.getAttribute("value"), "25");
        Reporter.log("Input value is now:" + inputElement.getAttribute("value"), true);

        jsExecuter.executeScript("arguments[0].stepDown();", inputElement);
        assertEquals(inputElement.getAttribute("value"), "24");
        Reporter.log("Input value is now:" + inputElement.getAttribute("value"), true);
    }

    //test non-number values
    //test very big numbers
    //test two points for decimal numbers
    //test -/+ for inserted number more than one time: 2345-234333333333333+4412.6523
    //test
//<input type="number"> automaticall does not except letters and have these arrows

    //Here::::::::::::::::::::::::: add testing these small arrows and how to upload todays work to repository?💋💋💋


    private void clearText(WebElement element) {
        Keys mykey = System.getProperty("os.name").toLowerCase().contains("mac") ? Keys.COMMAND : Keys.CONTROL;
        element.sendKeys(Keys.chord(mykey, "a"));
        element.sendKeys(Keys.DELETE);
    }
}
