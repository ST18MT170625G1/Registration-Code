package org.example;

import io.qameta.allure.Allure;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.FileNotFoundException;
import java.time.Duration;


public class LoginPage {

    public WebDriver driver;
    public UtilityClass util;
    public WebDriverWait wait;


    public LoginPage(WebDriver driver, UtilityClass util) {
        this.driver = driver;
        this.util = util;
        wait = new WebDriverWait(driver, Duration.ofSeconds(60));
    }

    public void screenlogin() throws InterruptedException, FileNotFoundException {

        WebElement user = driver.findElement(By.xpath("//input[@placeholder='First Name']"));
        wait.until(ExpectedConditions.elementToBeClickable(user)).sendKeys(util.username);

        WebElement pass = driver.findElement(By.xpath("//input[@placeholder='Last Name']"));
        wait.until(ExpectedConditions.elementToBeClickable(pass)).sendKeys(util.lastname);

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//textarea[@ng-model='Adress']")))
                .sendKeys(util.address);

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@ng-model='EmailAdress']")))
                .sendKeys(util.email);

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@ng-model='Phone']")))
                .sendKeys(util.phone);

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//input[@type='radio'])[1]"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div/input[@id='checkbox1']"))).click();

        // FIX: Select dropdowns AFTER driver is initialized
        Select language = new Select(driver.findElement(By.id("Skills")));
        language.selectByValue("Java");

        driver.findElement(By.xpath("//span[@tabindex='-1']")).click();


        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span/input[@type='search']")))
                .sendKeys("India" + Keys.ENTER);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div/select[@id=\"yearbox\"]")))
                .sendKeys("2000" +Keys.ENTER);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div/select[@placeholder=\"Month\"]")))
                .sendKeys("August" +Keys.ENTER);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div/select[@id=\"daybox\"]")))
                .sendKeys("19" +Keys.ENTER);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div/input[@id=\"firstpassword\"]")))
                .sendKeys(util.password);
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div/input[@id=\"secondpassword\"]")))
                .sendKeys(util.confirm_password);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 500);");
        Thread.sleep(6000);
        Allure.addAttachment("Test case Execution",util.getscreenshot());
        //util.getscreenshot();

    }
}
