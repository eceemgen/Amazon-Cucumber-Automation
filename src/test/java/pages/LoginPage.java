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
}
