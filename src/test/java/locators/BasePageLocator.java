package locators;

import driver.ChromiumDriver;
import driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePageLocator {
    DriverManager driverManager;
    private By continueShoppingButtonLocator = By.xpath("//button[@type='submit']");
    private WebElement continueShoppingButton;

    static DriverManager chromeDriver = new ChromiumDriver();

    public BasePageLocator(){
        chromeDriver.setup();
        chromeDriver.loadProps();
    }

    public WebElement findElement(By locator) {
        WebDriverWait webDriverWait = new WebDriverWait(driverManager.getDriver(), Duration.ofSeconds(10));
        webDriverWait.until(ExpectedConditions.elementToBeClickable(locator));
        return driverManager.getDriver().findElement(locator);

    }

    public void setContinueShoppingButton(WebElement continueShoppingButton) {
        this.continueShoppingButton = continueShoppingButton;
    }

    public void navigateTo(String url){
        chromeDriver.navigateTo(url);
    }

    public void openContinueShoppingPage() {
        this.continueShoppingButton.click();
    }

    public void findContinueShoppingButton() {
        this.continueShoppingButton = findElement(continueShoppingButtonLocator);
    }
}
