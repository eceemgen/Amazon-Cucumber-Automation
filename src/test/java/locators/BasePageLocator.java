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
    private By dismissButtonLocator = By.xpath("//input[@data-action-type=\"DISMISS\"]");
    private By signInButtonLocator = By.xpath("//span[text()='Hello, sign in']");
    private By mailFieldLocator = By.xpath("//input[@id=\"ap_email_login\"]");
    private By continueButtonLocator = By.xpath("//input[@type=\"submit\"]");
    private By alertMessageLocator = By.xpath("//div[text()=\"Invalid email address\"]");
    private By alertMessageMobileLocator = By.xpath("//div[text()=\"Invalid mobile number\"]");
    private By alertEmptyFieldLocator = By.xpath("//div[text()=\"Enter your mobile number or email\"]");
    private WebElement continueShoppingButton;
    private WebElement dismissButtonElement;
    private WebElement signInButtonElement;
    private WebElement mailFieldElement;
    private WebElement continueButtonElement;
    private WebElement alertMessageElement;
    private WebElement alertMessageMobileElement;
    private WebElement alertEmptyFieldElement;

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

    public void clickDismissButton(){
        this.dismissButtonElement.click();
    }

    public void findDismissButton(){
        this.dismissButtonElement = findElement(dismissButtonLocator);
    }

    public void clickSigInButton(){
        this.signInButtonElement.click();
    }

    public void findSignInButton(){
        this.signInButtonElement = findElement(signInButtonLocator);
        }

    public void typeEmailToField(){
        this.mailFieldElement.click();
        String mail = driverManager.getEmail();
        this.mailFieldElement.sendKeys(mail);
    }

    public void findEmailField(){
        this.mailFieldElement = findElement(mailFieldLocator);
    }

    public void findContButton(){
        this.continueButtonElement = findElement(continueButtonLocator);
    }

    public void clickContButton(){
        this.continueButtonElement.click();
    }

    public boolean verifyAlertMessageExisted(){
        try{
            return this.alertMessageElement.isDisplayed();
        }
        catch (Exception e){
            System.out.println("Invalid mail message could not be seen");
            return false;
        }

    }
    public void findAlertMessage(){
        this.alertMessageElement = findElement(alertMessageLocator);
    }

    public void findAlertMessageForMobile(){
        this.alertMessageMobileElement = findElement(alertMessageMobileLocator);
    }

    public void typeMobileNumberToField(){
        this.mailFieldElement.click();
        String mobile = driverManager.getMobile();
        this.mailFieldElement.sendKeys(mobile);
    }


    public boolean verifyAlertMessageForMobileExisted() {
        try {
            return this.alertMessageMobileElement.isDisplayed();
        } catch (Exception e) {
            System.out.println("Invalid mobile number message could not be seen");
            return false;
        }
    }

    public void findAlertMessageForEmptyField(){
        this.alertEmptyFieldElement = findElement(alertEmptyFieldLocator);
    }

    public boolean verifyEmptyFieldAlertExisted() {
        try {
            return this.alertEmptyFieldElement.isDisplayed();
        } catch (Exception e) {
            System.out.println("Invalid mobile number message could not be seen");
            return false;
        }
    }

}

