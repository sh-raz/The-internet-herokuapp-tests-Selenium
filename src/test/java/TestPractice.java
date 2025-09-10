import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

import static org.testng.Assert.*;


//I had to do this => IntelliJ → Settings → Build, Execution, Deployment → Build Tools → Maven → Runner → ✔️Delegate IDE build/run actions to Maven
// I had "String" error
// I had java: package org.testng.annotations does not exit
public class TestPractice {
    WebDriver driver;
    WebDriverWait wait;
    Actions actions;


    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        actions = new Actions(driver).pause(Duration.ofSeconds(2));
        driver.get("https://the-internet.herokuapp.com/");
    }

    @AfterMethod
    public void close() {
        actions.perform();
        if (driver != null)
            driver.quit();
    }


    @Test
    public void test1FormAuthentication() {
        WebElement FormAuthenticationLink = driver.findElement(By.linkText("Form Authentication"));
        FormAuthenticationLink.click();

        WebElement usernameTextbox = driver.findElement(By.id("username"));
        usernameTextbox.sendKeys("tomsmith");

        WebElement passwordTextbox = driver.findElement(By.id("password"));
        passwordTextbox.sendKeys("SuperSecretPassword!");

        WebElement loginButton = driver.findElement(By.className("radius"));
        loginButton.click();
    }

    @Test
    public void test2Checkboxes() {
        driver.findElement(By.linkText("Checkboxes")).click();

        WebElement checkbox1 = driver.findElement(By.cssSelector("#checkboxes > input[type=checkbox]:nth-child(1)"));
        WebElement checkbox2 = driver.findElement(By.cssSelector("#checkboxes > input[type=checkbox]:nth-child(3)"));

        setCheckbox(checkbox1, true);
        setCheckbox(checkbox2, false);

        Reporter.log("Box1 selected = " + checkbox1.isSelected(), true);
        Reporter.log("Box2 selected = " + checkbox2.isSelected(), true);

        assertTrue(checkbox1.isSelected(), "Box 1 should be checked");
        assertFalse(checkbox2.isSelected(), "Box 2 should be unchecked");
    }

    @Test
    public void test3Dropdown() {
        driver.findElement(By.linkText("Dropdown")).click();
        Select dropdown = new Select(driver.findElement(By.id("dropdown")));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Actions actions = new Actions(driver);

        dropdown.selectByVisibleText("Option 1");
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.cssSelector("#dropdown option:checked"), "Option 1")); //Inside a <select>, the chosen <option> has the :checked pseudo-class
        Reporter.log("Selected: " + dropdown.getFirstSelectedOption().getText(), true);
        assertEquals(dropdown.getFirstSelectedOption().getText(), "Option 1", "Option 1 should be selected");
        actions.pause(Duration.ofSeconds(2)).perform();

        dropdown.selectByValue("2");
        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.cssSelector("#dropdown option:checked"), "Option 2"));
        Reporter.log("Selected: " + dropdown.getFirstSelectedOption().getText(), true);
        assertEquals(dropdown.getFirstSelectedOption().getText(), "Option 2", "Option 2 should be selected");
        actions.pause(Duration.ofSeconds(2)).perform();

        dropdown.selectByIndex(1); // index 0 = 'Please select'
        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                By.cssSelector("#dropdown option:checked"), "Option 1"));
        Reporter.log("Selected: " + dropdown.getFirstSelectedOption().getText(), true);
        assertEquals(dropdown.getFirstSelectedOption().getText(), "Option 1", "Option 1 should be selected again");
    }


    private void setCheckbox(WebElement checkbox, Boolean selected) {
        if (checkbox.isSelected() != selected) {
            checkbox.click();
        }
    }
}

