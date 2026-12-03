package pages;

import locators.LoginPageLocator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LoginPage {
    private static final Pattern HTTPS_PATTERN = Pattern.compile("^https://[a-zA-Z0-9.-]+(/.*)?$");

    LoginPageLocator loginPageLocator = new LoginPageLocator();
    public void navigateTo(String url){
        if (url == null) {
            throw new IllegalArgumentException("URL null olamaz");
        }

        Matcher matcher = HTTPS_PATTERN.matcher(url.trim());

        if (!matcher.matches()) {
            url = "https://"+url;
        }
        loginPageLocator.navigateTo(url);
    }

    public void continueShopping() {
        loginPageLocator.findContinueShoppingButton();
        loginPageLocator.openContinueShoppingPage();
    }

    public void dismissPopup(){
        loginPageLocator.findDismissButton();
        loginPageLocator.clickDismissButton();
    }

    public void clickSignInButton(){
        loginPageLocator.findSignInButton();
        loginPageLocator.clickSigInButton();
    }

    public void typeMailToEmailField(){
        loginPageLocator.findEmailField();
        loginPageLocator.typeEmailToField();
    }

    public void clickContinueButton(){
        loginPageLocator.findContButton();
        loginPageLocator.clickContButton();
    }

    public boolean verifyErrormessage(){
        loginPageLocator.findAlertMessage();
        return loginPageLocator.verifyAlertMessageExisted();
    }

    public void typeMobileNumberToField(){
        loginPageLocator.findEmailField();
        loginPageLocator.typeMobileNumberToField();
    }

    public boolean verifyMobileAlertMessage(){
        loginPageLocator.findAlertMessageForMobile();
        return loginPageLocator.verifyAlertMessageForMobileExisted();

    }

    public boolean verifyAlertMessageEmptyField(){
        loginPageLocator.findAlertMessageForEmptyField();
        return loginPageLocator.verifyEmptyFieldAlertExisted();
    }

    }
